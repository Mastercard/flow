package com.mastercard.test.flow.report;

import static java.nio.charset.StandardCharsets.UTF_8;
import static java.nio.file.StandardCopyOption.ATOMIC_MOVE;
import static java.nio.file.StandardCopyOption.REPLACE_EXISTING;
import static java.util.Objects.requireNonNull;
import static java.util.stream.Collectors.toMap;
import static java.util.stream.Collectors.toSet;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.file.Files;
import java.nio.file.NoSuchFileException;
import java.nio.file.Path;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.TreeSet;
import java.util.function.Consumer;
import java.util.stream.Stream;

import com.mastercard.test.flow.Context;
import com.mastercard.test.flow.Flow;
import com.mastercard.test.flow.Interaction;
import com.mastercard.test.flow.Metadata;
import com.mastercard.test.flow.report.data.DependencyData;
import com.mastercard.test.flow.report.data.Entry;
import com.mastercard.test.flow.report.data.FlowData;
import com.mastercard.test.flow.report.data.Index;
import com.mastercard.test.flow.report.data.InteractionData;
import com.mastercard.test.flow.report.data.Meta;
import com.mastercard.test.flow.report.data.ResidueData;
import com.mastercard.test.flow.util.Bytes;

/**
 * For writing a new report
 */
public class Writer {
	private static final String HTML_FILE_SUFFIX = ".html";

	/** Controls when the complete report index is published. */
	public enum Indexing {
		/** Publish the complete index after every successful detail update. */
		IMMEDIATE,
		/**
		 * Publish the first complete update automatically and later updates explicitly.
		 */
		FIRST_THEN_EXPLICIT
	}

	/**
	 * The file name under which the report index is saved
	 */
	public static final String INDEX_FILE_NAME = "index" + HTML_FILE_SUFFIX;
	/**
	 * The directory in which {@link Flow} detail data is stored
	 */
	public static final String DETAIL_DIR_NAME = "detail";
	/**
	 * Added to {@link Flow}s and {@link Interaction}s that pass assertions
	 */
	public static final String PASS_TAG = "PASS";
	/**
	 * Added to {@link Flow}s and {@link Interaction}s that fail assertions
	 */
	public static final String FAIL_TAG = "FAIL";
	/**
	 * Added to {@link Flow}s and {@link Interaction}s that are not exercised in the
	 * test
	 */
	public static final String SKIP_TAG = "SKIP";
	/**
	 * Added to {@link Flow}s that suffer some non-assertion error
	 */
	public static final String ERROR_TAG = "ERROR";

	/**
	 * The set of tag values used to record assertion outcome. We want a
	 * {@link Flow} to have a consistent detail path in all reports regardless of
	 * their outcome in a given test instance, so we have to disregard these result
	 * tags when computing the file name
	 */
	public static final Set<String> RESULT_TAGS = Collections.unmodifiableSet(
			Stream.of( PASS_TAG, FAIL_TAG, ERROR_TAG, SKIP_TAG ).collect( toSet() ) );

	private final String modelTitle;
	private final String testTitle;
	private final Path root;
	private final Map<Flow, Entry> data = new LinkedHashMap<>();
	private final JsApp app;
	private final Indexing indexing;
	private boolean indexDirty;
	private boolean indexPublished;
	private Throwable invalidatingFailure;

	private final Map<Flow, List<Flow>> missingBases = new HashMap<>();

	/**
	 * @param modelTitle A human-readable title for the model that supplied the test
	 *                   data
	 * @param testTitle  A human-readable title for the test that exercised the data
	 * @param root       Where to write the report to
	 */
	public Writer( String modelTitle, String testTitle, Path root ) {
		this( modelTitle, testTitle, root, Indexing.IMMEDIATE );
	}

	/**
	 * @param modelTitle A human-readable title for the model that supplied the test
	 *                   data
	 * @param testTitle  A human-readable title for the test that exercised the data
	 * @param root       Where to write the report to
	 * @param indexing   When to publish the complete report index
	 * @throws NullPointerException If {@code indexing} is {@code null}
	 */
	public Writer( String modelTitle, String testTitle, Path root, Indexing indexing ) {
		this( modelTitle, testTitle, root, requireNonNull( indexing, "indexing" ),
				initialise( root ) );
	}

	/**
	 * Test seam for observing application writes without exposing Writer state.
	 *
	 * @param modelTitle A human-readable title for the model that supplied the test
	 *                   data
	 * @param testTitle  A human-readable title for the test that exercised the data
	 * @param root       Where to write the report to
	 * @param indexing   When to publish the complete report index
	 * @param app        The report application writer
	 * @throws NullPointerException If {@code indexing} is {@code null}
	 */
	Writer( String modelTitle, String testTitle, Path root, Indexing indexing, JsApp app ) {
		this.modelTitle = modelTitle;
		this.testTitle = testTitle;
		this.root = root;
		this.indexing = requireNonNull( indexing, "indexing" );
		this.app = app;
	}

	private static JsApp initialise( Path root ) {
		// delete whatever might be there already
		QuietFiles.recursiveDelete( root );
		// write static content
		return new JsApp( "/com/mastercard/test/flow/report", root.resolve( "res" ) );
	}

	/**
	 * Writes the duct index file
	 *
	 * @param dir The directory to write to
	 */
	public static void writeDuctIndex( Path dir ) {
		new JsApp( "/com/mastercard/test/flow/report", dir.resolve( "res" ) )
				.write(
						Collections.singletonMap( "type", "duct" ),
						dir.resolve( INDEX_FILE_NAME ) );
	}

	/**
	 * Adds or updates a {@link Flow} in the report.
	 * <p>
	 * Detail payloads are persisted immediately and not retained in memory; callers
	 * should not hold onto the {@link FlowData} passed to {@code extra} after this
	 * call returns. Subsequent updates for the same flow reload the persisted
	 * detail from disk, so {@link FlowData#context} entries and
	 * {@link ResidueData#raw} values are observed as deserialized JSON structures.
	 *
	 * @param flow  The {@link Flow}
	 * @param extra Extra data, above and beyond what the flow holds
	 * @return <code>this</code>
	 * @implNote Callback and I/O {@link Error}s invalidate deferred publication
	 *           just like runtime failures, then propagate unchanged.
	 */
	@SafeVarargs
	@SuppressWarnings("java:S1181")
	public final synchronized Writer with( Flow flow, Consumer<FlowData>... extra ) {
		try {
			Entry oldEntry = data.get( flow );
			FlowData detail;
			List<Flow> desiredBases = Collections.emptyList();
			if( oldEntry == null ) {
				desiredBases = new ArrayList<>();
				detail = buildDetail( flow, findClosestBasis( flow, desiredBases ) );
			}
			else {
				detail = reattachPeers( readDetail( oldEntry ), flow );
			}

			for( Consumer<FlowData> e : extra ) {
				e.accept( detail );
			}

			Entry newEntry = new Entry( detail.description, detail.tags, detailFilename( detail ) );

			writeDetail( newEntry, detail );

			data.put( flow, newEntry );
			if( !desiredBases.isEmpty() ) {
				// keep track of the missing ones. If those get added to the report later we'll
				// want to update this flow to point at them
				missingBases.put( flow, desiredBases );
			}

			deleteSupersededDetail( oldEntry, newEntry );

			if( indexing == Indexing.IMMEDIATE ) {
				// preserve the established index-before-basis-repair ordering
				app.write( index(), root.resolve( INDEX_FILE_NAME ) );
			}

			repairMissingBases( flow );

			if( indexing == Indexing.FIRST_THEN_EXPLICIT ) {
				indexDirty = true;
				if( !indexPublished && invalidatingFailure == null ) {
					publishIndex();
				}
			}

			return this;
		}
		catch( RuntimeException | Error failure ) {
			invalidate( failure );
			throw failure;
		}
	}

	/**
	 * Publishes accumulated index state when it differs from the visible snapshot.
	 * Before the first successful update, or when the visible snapshot is current,
	 * this is a no-op. A deferred update or publication failure permanently makes
	 * the accumulated state unpublishable; subsequent calls expose that original
	 * failure as their cause rather than presenting a misleading complete index.
	 * Fatal publication errors are also preserved and invalidate the snapshot.
	 */
	@SuppressWarnings("java:S1181")
	public synchronized void publishIndex() {
		if( invalidatingFailure != null ) {
			throw new IllegalStateException( "Report index publication was invalidated",
					invalidatingFailure );
		}
		if( !indexDirty ) {
			return;
		}

		try {
			publishDeferredIndex();
			indexDirty = false;
			indexPublished = true;
		}
		catch( RuntimeException | Error failure ) {
			invalidate( failure );
			throw failure;
		}
	}

	private Index index() {
		return new Index(
				new Meta( modelTitle, testTitle, System.currentTimeMillis() ),
				new ArrayList<>( data.values() ) );
	}

	/**
	 * Deferred cleanup preserves runtime and fatal publication-failure identity.
	 */
	@SuppressWarnings("java:S1181")
	private void publishDeferredIndex() {
		Path temporary = null;
		try {
			QuietFiles.createDirectories( root );
			temporary = Files.createTempFile( root, ".index-", HTML_FILE_SUFFIX );
			app.write( index(), temporary );
			Files.move( temporary, root.resolve( INDEX_FILE_NAME ), ATOMIC_MOVE, REPLACE_EXISTING );
		}
		catch( IOException ioe ) {
			UncheckedIOException failure = new UncheckedIOException( "Failed to publish report index",
					ioe );
			cleanTemporary( temporary, failure );
			throw failure;
		}
		catch( RuntimeException | Error failure ) {
			cleanTemporary( temporary, failure );
			throw failure;
		}
	}

	private static void cleanTemporary( Path temporary, Throwable publicationFailure ) {
		if( temporary != null ) {
			try {
				Files.deleteIfExists( temporary );
			}
			catch( IOException cleanupFailure ) {
				publicationFailure.addSuppressed( cleanupFailure );
			}
		}
	}

	private void invalidate( Throwable failure ) {
		if( indexing == Indexing.FIRST_THEN_EXPLICIT && invalidatingFailure == null ) {
			invalidatingFailure = failure;
		}
	}

	/**
	 * Gets the directory where the report is being written
	 *
	 * @return The path to the report directory
	 */
	public Path path() {
		return root;
	}

	/**
	 * Attempts to open a browser to view the report. Failure is silent.
	 */
	public void browse() {
		LocalBrowse.WITH_AWT.to( root.resolve( INDEX_FILE_NAME ).toUri() );
	}

	/**
	 * @return A map from {@link Flow}s that are missing their ideal bases to list
	 *         of those bases in preference order
	 */
	public Map<Flow, List<Flow>> missingBases() {
		return missingBases;
	}

	private Flow findClosestBasis( Flow flow, List<Flow> desiredBases ) {
		// walk up the basis chain until we find one that exists in the report
		Flow closestBasis = flow.basis();
		while( closestBasis != null && !data.containsKey( closestBasis ) ) {
			desiredBases.add( closestBasis );
			closestBasis = closestBasis.basis();
		}
		return closestBasis;
	}

	private void deleteSupersededDetail( Entry oldEntry, Entry newEntry ) {
		if( indexing == Indexing.IMMEDIATE
				&& oldEntry != null
				&& !newEntry.detail.equals( oldEntry.detail )
				&& !isDetailReferenced( oldEntry.detail ) ) {
			QuietFiles.recursiveDelete( detailPath( oldEntry ) );
		}
	}

	private void repairMissingBases( Flow flow ) {
		// refresh the details of those who were waiting for that flow as a better basis
		// candidate
		missingBases.forEach( ( unhappy, preferred ) -> {
			int match = indexOfReference( preferred, flow );
			if( match != -1 ) {
				Entry toUpdate = data.get( unhappy );
				FlowData updated = readDetail( toUpdate ).withBasis( detailFilename( flow ) );
				writeDetail( toUpdate, updated );
				preferred.subList( match, preferred.size() ).clear();
			}
		} );
		missingBases.values().removeIf( List::isEmpty );
	}

	private static FlowData buildDetail( Flow flow, Flow closestBasis ) {
		return new FlowData(
				flow.meta().description(),
				new TreeSet<>( flow.meta().tags() ),
				flow.meta().motivation(),
				flow.meta().trace(),
				Optional.ofNullable( closestBasis )
						.map( Writer::detailFilename )
						.orElse( null ),
				flow.dependencies()
						.map( d -> d.source().flow() )
						.filter( d -> d != flow )
						.collect( toMap(
								Writer::detailFilename,
								v -> new DependencyData(
										v.meta().description(),
										v.meta().tags() ),
								( a, b ) -> b ) ),
				new InteractionData( flow.root() ),
				flow.context()
						.collect( toMap( Context::name, v -> v ) ),
				flow.residue()
						.map( r -> new ResidueData( r.name(), r, null, null ) )
						.toList(),
				new TreeSet<>(),
				new ArrayList<>() );
	}

	private Path detailPath( Entry entry ) {
		return root
				.resolve( DETAIL_DIR_NAME )
				.resolve( entry.detail + HTML_FILE_SUFFIX );
	}

	private void writeDetail( Entry entry, FlowData detail ) {
		app.write( detail, detailPath( entry ) );
	}

	private FlowData readDetail( Entry entry ) {
		Path file = detailPath( entry );
		try {
			return Template.extractExact( Files.readString( file, UTF_8 ), FlowData.class );
		}
		catch( NoSuchFileException nsfe ) {
			throw new IllegalStateException(
					"Report detail for '" + entry.description + "' is missing from " + file, nsfe );
		}
		catch( IOException | UncheckedIOException e ) {
			throw new IllegalStateException(
					"Failed to read report detail for '" + entry.description + "' from " + file, e );
		}
		catch( @SuppressWarnings("java:S1166") IllegalArgumentException iae ) {
			// the cause's message echoes the entire detail file
			throw new IllegalStateException(
					"Report detail for '" + entry.description + "' in " + file + " is malformed" );
		}
	}

	private static FlowData reattachPeers( FlowData persisted, Flow flow ) {
		InteractionData linked;
		try {
			linked = persisted.root.withPeer( flow.root() );
		}
		catch( IllegalStateException ise ) {
			throw new IllegalStateException(
					"Persisted interaction tree for '" + persisted.description
							+ "' no longer matches model",
					ise );
		}
		return new FlowData(
				persisted.description,
				persisted.tags,
				persisted.motivation,
				persisted.trace,
				persisted.basis,
				persisted.dependencies,
				linked,
				persisted.context,
				persisted.residue,
				persisted.exercised,
				persisted.logs );
	}

	private boolean isDetailReferenced( String detailName ) {
		return data.values().stream().anyMatch( e -> e.detail.equals( detailName ) );
	}

	private static int indexOfReference( List<Flow> flows, Flow target ) {
		for( int i = 0; i < flows.size(); i++ ) {
			if( flows.get( i ) == target ) {
				return i;
			}
		}
		return -1;
	}

	/**
	 * Computes the filename for a flow identity
	 *
	 * @param flow The {@link Flow}
	 * @return The file name under which the flow's details should be saved
	 */
	public static String detailFilename( Flow flow ) {
		return detailFilename( flow.meta().description(), flow.meta().tags() );
	}

	/**
	 * Computes the filename for a flow identity
	 *
	 * @param flow The {@link Flow}
	 * @return The file name under which the flow's details should be saved
	 */
	public static String detailFilename( FlowData flow ) {
		return detailFilename( flow.description, flow.tags );
	}

	/**
	 * Computes the filename for a flow identity
	 *
	 * @param description {@link Metadata#description()}
	 * @param tags        {@link Metadata#tags()}
	 * @return The file name under which the flow's details should be saved
	 */
	private static String detailFilename( String description, Set<String> tags ) {
		try {
			Set<String> toHash = new TreeSet<>( tags );
			toHash.removeAll( RESULT_TAGS );

			MessageDigest md5 = MessageDigest.getInstance( "MD5" );
			return Bytes.toHex( md5.digest( (description + toHash).getBytes( UTF_8 ) ) );
		}
		catch( NoSuchAlgorithmException nsae ) {
			throw new IllegalStateException( "MD5 not found", nsae );
		}
	}
}
