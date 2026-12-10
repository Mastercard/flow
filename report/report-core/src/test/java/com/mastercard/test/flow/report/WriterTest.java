package com.mastercard.test.flow.report;

import static java.nio.charset.StandardCharsets.UTF_8;
import static java.util.Comparator.comparing;
import static java.util.stream.Collectors.groupingBy;
import static java.util.stream.Collectors.joining;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.ref.WeakReference;
import java.math.BigDecimal;
import java.nio.file.Files;
import java.nio.file.NoSuchFileException;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.Instant;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Assumptions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.mastercard.test.flow.Actor;
import com.mastercard.test.flow.Context;
import com.mastercard.test.flow.Dependency;
import com.mastercard.test.flow.Flow;
import com.mastercard.test.flow.Interaction;
import com.mastercard.test.flow.Metadata;
import com.mastercard.test.flow.Residue;
import com.mastercard.test.flow.builder.Creator;
import com.mastercard.test.flow.builder.Deriver;
import com.mastercard.test.flow.msg.txt.Text;
import com.mastercard.test.flow.report.Mdl.Actrs;
import com.mastercard.test.flow.report.data.FlowData;
import com.mastercard.test.flow.report.data.InteractionData;
import com.mastercard.test.flow.report.data.LogEvent;
import com.mastercard.test.flow.util.Tags;

/**
 * Exercises {@link Writer}
 */
@SuppressWarnings("static-method")
class WriterTest {

	/**
	 * @param dir The dir to create a report in
	 * @return The writer
	 */
	static Writer writeReport( Path dir ) {
		return new Writer( "model title", "test title", dir )
				.with( Mdl.BASIS, f -> f.tags.add( "PASS" ) )
				.with( Mdl.CHILD, f -> f.tags.add( "FAIL" ) )
				.with( Mdl.DEPENDENCY, f -> f.tags.add( "SKIP" ) )
				.with( Mdl.DEPENDENT, f -> f.tags.add( "ERROR" ) )

				// update flow that we've already written
				.with( Mdl.CHILD, f -> f.tags.add( "extra!" ) );
	}

	/**
	 * Creates a report and then illustrates the file structure
	 *
	 * @throws Exception IO failure
	 */
	@Test
	void write() throws Exception {
		Assumptions.assumeFalse( "none".equals( System.getProperty( "node" ) ),
				"The report webapp hasn't been compiled (due to system property node=none)" );

		Path dir = Paths.get( "target", "WriterTest", "write" );

		Files.createDirectories( dir );
		QuietFiles.write( dir.resolve( "pre-existing-file.txt" ),
				"This will be deleted".getBytes( UTF_8 ) );

		try {
			Writer w = writeReport( dir );
			assertEquals( "target/WriterTest/write", w.path().toString().replace( '\\', '/' ) );
		}
		catch( IllegalStateException ise ) {
			if( !"Failed to find /com/mastercard/test/flow/report/manifest.txt"
					.equals( ise.getMessage() ) ) {
				throw ise;
			}
			Assertions.fail( "This failure is characteristic of bad IDE classpath configuration.\n"
					+ "Try adding target/classes as a source directory of the report-ng project." );
		}

		// check file listing of report
		Assertions.assertEquals( Copy.pasta(
				"  1 x detail/08535047C5991FED96BECB327EAFF8E7.html",
				"  1 x detail/0D943F64D05D282F91C856027DF72923.html",
				"  1 x detail/4C5FFE22176C7ABC272D95A0E5D62262.html",
				"  1 x detail/823B8031950E57346DCE6FFD4BE56F54.html",
				"  1 x index.html",
				"  1 x res/3rdpartylicenses.txt",
				" 35 x res/chunk-<hash>.js",
				"  1 x res/entry.js",
				"  1 x res/favicon.ico",
				"  1 x res/main-<hash>.js",
				"  1 x res/polyfills-<hash>.js",
				"  1 x res/styles-<hash>.css",
				"  1 x res/system.min.js" ),
				summariseReportFiles( dir ) );

		String detail = new String( Files.readAllBytes( dir.resolve(
				"detail/4C5FFE22176C7ABC272D95A0E5D62262.html" ) ), UTF_8 );
		Assertions.assertEquals( ""
				+ "// START_JSON_DATA\n"
				+ "{\n"
				+ "  \"description\" : \"dependent\",\n"
				+ "  \"tags\" : [ \"ERROR\", \"mno\", \"pqr\", \"stu\" ],\n"
				+ "  \"motivation\" : \"\",\n"
				+ "  \"trace\" : \"com.mastercard.test.flow.report.Mdl.<clinit>(Mdl.java:##)\",\n"
				+ "  \"basis\" : null,\n"
				+ "  \"dependencies\" : {\n"
				+ "    \"08535047C5991FED96BECB327EAFF8E7\" : {\n"
				+ "      \"description\" : \"dependency\",\n"
				+ "      \"tags\" : [ \"abc\", \"ghi\", \"jkl\", \"mno\" ]\n"
				+ "    }\n"
				+ "  },\n"
				+ "  \"root\" : {\n"
				+ "    \"requester\" : \"AVA\",\n"
				+ "    \"responder\" : \"BEN\",\n"
				+ "    \"tags\" : [ ],\n"
				+ "    \"request\" : {\n"
				+ "      \"full\" : {\n"
				+ "        \"expect\" : \"Hello!\",\n"
				+ "        \"expectBytes\" : \"SGVsbG8h\",\n"
				+ "        \"actual\" : null,\n"
				+ "        \"actualBytes\" : null\n"
				+ "      },\n"
				+ "      \"asserted\" : {\n"
				+ "        \"expect\" : null,\n"
				+ "        \"actual\" : null\n"
				+ "      }\n"
				+ "    },\n"
				+ "    \"response\" : {\n"
				+ "      \"full\" : {\n"
				+ "        \"expect\" : \"!olleH\",\n"
				+ "        \"expectBytes\" : \"IW9sbGVI\",\n"
				+ "        \"actual\" : null,\n"
				+ "        \"actualBytes\" : null\n"
				+ "      },\n"
				+ "      \"asserted\" : {\n"
				+ "        \"expect\" : null,\n"
				+ "        \"actual\" : null\n"
				+ "      }\n"
				+ "    },\n"
				+ "    \"children\" : [ ]\n"
				+ "  },\n"
				+ "  \"context\" : {\n"
				+ "    \"Ctx\" : {\n"
				+ "      \"field\" : \"context value\"\n"
				+ "    }\n"
				+ "  },\n"
				+ "  \"residue\" : [ {\n"
				+ "    \"name\" : \"Rsd\",\n"
				+ "    \"raw\" : {\n"
				+ "      \"field\" : \"residue value\"\n"
				+ "    },\n"
				+ "    \"full\" : null,\n"
				+ "    \"masked\" : null\n"
				+ "  } ],\n"
				+ "  \"exercised\" : [ ],\n"
				+ "  \"logs\" : [ ]\n"
				+ "}\n"
				+ "      // END_JSON_DATA",
				detail.substring(
						detail.indexOf( "// START_JSON_DATA" ),
						detail.indexOf( "// END_JSON_DATA" ) + "// END_JSON_DATA".length() )
						.replaceAll( ":\\d+", ":##" ) );
	}

	/**
	 * Concurrent updates are isolated for their complete callback and publication
	 * sequence.
	 *
	 * @throws Exception on failure
	 */
	@Test
	void concurrentUpdates() throws Exception {
		Path dir = Paths.get( "target", "WriterTest", "concurrentUpdates" );
		Writer writer = new Writer( "model", "test", dir );
		CountDownLatch firstEntered = new CountDownLatch( 1 );
		CountDownLatch secondSubmitted = new CountDownLatch( 1 );
		CountDownLatch releaseFirst = new CountDownLatch( 1 );
		List<String> callbackEvents = new CopyOnWriteArrayList<>();
		ExecutorService updates = Executors.newFixedThreadPool( 2 );

		try {
			Future<?> first = updates.submit( () -> writer.with( Mdl.CHILD, data -> {
				callbackEvents.add( "child entered" );
				firstEntered.countDown();
				await( secondSubmitted );
				assertEquals( List.of( "child entered" ), callbackEvents,
						"the competing callback must not enter during the first update" );
				await( releaseFirst );
				data.tags.add( Writer.FAIL_TAG );
				callbackEvents.add( "child completed" );
			} ) );

			await( firstEntered );
			Future<?> second = updates.submit( () -> {
				secondSubmitted.countDown();
				writer.with( Mdl.BASIS, data -> {
					data.tags.add( Writer.PASS_TAG );
					callbackEvents.add( "basis entered" );
				} );
			} );

			releaseFirst.countDown();
			first.get( 10, TimeUnit.SECONDS );
			second.get( 10, TimeUnit.SECONDS );
		}
		finally {
			updates.shutdownNow();
		}

		assertEquals( List.of( "child entered", "child completed", "basis entered" ),
				callbackEvents, "callback order" );

		Reader reader = new Reader( dir );
		Map<String, com.mastercard.test.flow.report.data.Entry> entries = reader.read().entries.stream()
				.collect( Collectors.toMap( e -> e.description, e -> e ) );
		assertEquals( 2, entries.size(), "each flow appears exactly once" );
		assertEquals( 2, reader.read().entries.size(), "index entry count" );

		FlowData child = reader.detail( entries.get( "child" ) );
		FlowData basis = reader.detail( entries.get( "basis" ) );
		Assertions.assertNotNull( child, "child detail" );
		Assertions.assertNotNull( basis, "basis detail" );
		Assertions.assertTrue( child.tags.contains( Writer.FAIL_TAG ), "child update data" );
		Assertions.assertTrue( basis.tags.contains( Writer.PASS_TAG ), "basis update data" );
		assertEquals( entries.get( "basis" ).detail, child.basis, "corrected basis link" );
	}

	private static void await( CountDownLatch event ) {
		try {
			Assertions.assertTrue( event.await( 10, TimeUnit.SECONDS ), "event deadline" );
		}
		catch( InterruptedException e ) {
			Thread.currentThread().interrupt();
			throw new IllegalStateException( "Interrupted while awaiting test event", e );
		}
	}

	private String summariseReportFiles( Path dir ) throws IOException {
		return Copy.pasta( Files.walk( dir )
				.filter( Files::isRegularFile )
				.map( dir::relativize )
				.map( String::valueOf )
				.map( s -> s.replace( '\\', '/' ) )
				// files produced by the angular build have a content-hash suffix
				// to avoid cached versions being used
				.map( s -> s.replaceAll( "\\.[a-f0-9]{16}\\.(js|css)", ".<hash>.$1" ) )
				.map( s -> s.replaceAll( "-[A-Za-z0-9_-]{8}\\.(js|css)", "-<hash>.$1" ) )
				.map( s -> s.replaceAll( "(res/)\\d+(\\.<hash>.js)", "$1_digits_$2" ) )
				.collect( groupingBy( s -> s ) )
				.entrySet().stream()
				.sorted( comparing( Entry::getKey ) )
				.map( e -> String.format( "%3d x %s", e.getValue().size(), e.getKey() ) )
				.collect( Collectors.joining( "\n" ) ) );
	}

	/**
	 * Exercises {@link Writer#writeDuctIndex(Path)}
	 *
	 * @throws Exception on error
	 */
	@Test
	void writeDuctIndex() throws Exception {

		Path dir = Paths.get( "target", "WriterTest", "writeDuctIndex" );

		Files.createDirectories( dir );

		Writer.writeDuctIndex( dir );

		// check file listing of report
		Assertions.assertEquals( Copy.pasta(
				"  1 x index.html",
				"  1 x res/3rdpartylicenses.txt",
				" 35 x res/chunk-<hash>.js",
				"  1 x res/entry.js",
				"  1 x res/favicon.ico",
				"  1 x res/main-<hash>.js",
				"  1 x res/polyfills-<hash>.js",
				"  1 x res/styles-<hash>.css",
				"  1 x res/system.min.js" ),
				summariseReportFiles( dir ) );
	}

	/**
	 * Confirms that application javascript is extracted without brittle text
	 * transformations.
	 *
	 * @throws Exception on failure
	 */
	@Test
	void javascriptResourcesAreUnchanged() throws Exception {
		Path dir = Paths.get( "target", "WriterTest", "javascriptResourcesAreUnchanged" );

		Files.createDirectories( dir );
		Writer w = writeReport( dir );

		Path mainFile = QuietFiles.list( w.path().resolve( "res" ) )
				.filter( p -> p.getFileName().toString()
						.matches( "main-[A-Za-z0-9_-]+\\.js" ) )
				.findAny()
				.orElseThrow( () -> new IllegalStateException(
						"Failed to find main-<hash>.js file in " + w.path() ) );

		String written = new String( QuietFiles.readAllBytes( mainFile ), UTF_8 );
		assertEquals( resource( mainFile.getFileName().toString() ), written );
	}

	private static String resource( String name ) {
		try( InputStream is = WriterTest.class.getResourceAsStream( name );
				ByteArrayOutputStream os = new ByteArrayOutputStream() ) {
			byte[] buff = new byte[8192];
			int read;
			while( (read = is.read( buff )) != -1 ) {
				os.write( buff, 0, read );
			}
			return new String( os.toByteArray(), UTF_8 );
		}
		catch( Exception e ) {
			throw new IllegalStateException( "Failed to read resource " + name, e );
		}
	}

	/**
	 * Demonstrates that the report will cope with a missing basis - we'll hoist to
	 * the nearest ancestor that <i>is</i> available.
	 */
	@Test
	void basisChaining() {
		Flow gramps = Creator.build( flow -> flow
				.meta( data -> data
						.description( "gramps" ) )
				.call( a -> a.from( Actrs.AVA ).to( Actrs.BEN )
						.request( new Text( "hi ben!" ) )
						.response( new Text( "hi ava!" ) ) ) );

		Flow pops = Deriver.build( gramps, flow -> flow
				.meta( data -> data
						.description( "pops" ) ) );

		Flow junior = Deriver.build( pops, flow -> flow
				.meta( data -> data
						.description( "junior" ) ) );

		Flow zygote = Deriver.build( junior, flow -> flow
				.meta( data -> data
						.description( "zygote" ) ) );

		Path dir = Paths.get( "target", "WriterTest", "basisChaining" );

		Writer writer = new Writer( "model", "test", dir );
		Reader reader = new Reader( dir );

		writer.with( zygote );
		assertHierarchy( reader, ""
				+ "zygote's basis is unknown basis:null",
				"zygote has an ancestry, but none of them are in the report" );
		assertWriterMissingBases( writer, ""
				+ "zygote : [ junior, pops, gramps ]" );

		writer.with( pops );
		assertHierarchy( reader, ""
				+ "zygote's basis is pops\n"
				+ "  pops's basis is unknown basis:null",
				"An ancestor has been added, zygote is updated" );
		assertWriterMissingBases( writer, ""
				+ "  pops : [ gramps ]\n"
				+ "zygote : [ junior ]" );

		writer.with( gramps );
		assertHierarchy( reader, ""
				+ "zygote's basis is pops\n"
				+ "  pops's basis is gramps\n"
				+ "gramps's basis is unknown basis:null",
				"A more distant ancestor has been added, no update" );
		assertWriterMissingBases( writer, ""
				+ "zygote : [ junior ]" );

		writer.with( junior );
		assertHierarchy( reader, ""
				+ "zygote's basis is junior\n"
				+ "  pops's basis is gramps\n"
				+ "gramps's basis is unknown basis:null\n"
				+ "junior's basis is pops",
				"The direct basis is added, zygote is updated again" );
		assertWriterMissingBases( writer, "" );
	}

	private void assertHierarchy( Reader reader, String expected, String comment ) {
		Map<String, String> idx = reader.read().entries.stream()
				.collect( Collectors.toMap( e -> e.detail, e -> e.description ) );

		assertEquals( expected,
				reader.read().entries.stream()
						.map( reader::detail )
						.map( d -> String.format(
								"%6s's basis is %s",
								d.description,
								idx.getOrDefault( d.basis, "unknown basis:" + d.basis ) ) )
						.collect( joining( "\n" ) ),
				comment );
	}

	private void assertWriterMissingBases( Writer writer, String expected ) {
		assertEquals( expected,
				writer.missingBases().entrySet().stream()
						.map( e -> String.format(
								"%6s : [ %s ]",
								e.getKey().meta().description(),
								e.getValue().stream().map( f -> f.meta().description() )
										.collect( joining( ", " ) ) ) )
						.sorted()
						.collect( joining( "\n" ) ) );
	}

	/**
	 * Persisted {@link FlowData} instances are not retained in memory after
	 * {@link Writer#with(Flow, java.util.function.Consumer...)} returns.
	 *
	 * @param dir temporary report directory
	 */
	@Test
	void detailIsNotRetainedInMemory( @TempDir Path dir ) {
		Writer writer = new Writer( "model", "test", dir );
		AtomicReference<WeakReference<FlowData>> detailRef = new AtomicReference<>();

		writer.with( Mdl.BASIS, fd -> detailRef.set( new WeakReference<>( fd ) ) );
		writer.with( Mdl.CHILD );

		for( int i = 0; i < 20 && detailRef.get().get() != null; i++ ) {
			System.gc();
		}

		assertNull( detailRef.get().get(),
				"Persisted FlowData should be eligible for GC once written" );
		assertEquals( List.of( "basis", "child" ),
				new Reader( dir ).read().entries.stream().map( e -> e.description ).toList() );
	}

	/**
	 * Repeated {@link Writer#with(Flow, java.util.function.Consumer...)} calls
	 * reload persisted state, re-attach {@link InteractionData#peer} at nested
	 * depths, and keep index insertion order.
	 *
	 * @param dir temporary report directory
	 */
	@Test
	void repeatUpdateReattachesPeersAndPreservesState( @TempDir Path dir ) {
		Flow nested = Creator.build( f -> f
				.meta( m -> m.description( "nested" ).tags( Tags.set( "z", "a" ) ) )
				.call( a -> a.from( Actrs.AVA ).to( Actrs.BEN )
						.tags( Tags.set( "zeta", "alpha" ) )
						.request( new Text( "outer-req" ) )
						.call( b -> b.to( Actrs.CHE )
								.tags( Tags.set( "omega", "beta" ) )
								.request( new Text( "inner-req" ) )
								.response( new Text( "inner-res" ) ) )
						.response( new Text( "outer-res" ) ) ) );
		Interaction rootNtr = nested.root();
		Interaction childNtr = rootNtr.children().findFirst().orElseThrow();

		Writer writer = new Writer( "model", "test", dir );
		writer.with( nested,
				d -> d.motivation = "first motivation",
				d -> d.exercised.add( "BEN" ),
				d -> d.logs.add( new LogEvent( Instant.EPOCH, "INFO", "src", "first log" ) ),
				d -> d.root.update(
						i -> i.peer == rootNtr,
						i -> {
							i.request.full.actual = "actual-outer-req";
							i.request.full.actualBytes = "actual-outer-req".getBytes( UTF_8 );
						} ) );
		writer.with( Mdl.DEPENDENCY );
		writer.with( nested,
				d -> d.tags.add( Writer.PASS_TAG ),
				d -> d.logs.add( new LogEvent( Instant.EPOCH, "INFO", "src", "second log" ) ),
				d -> d.root.update(
						i -> i.peer == childNtr,
						i -> {
							i.response.full.actual = "actual-inner-res";
							i.response.asserted.expect = "inner-res";
							i.response.asserted.actual = "actual-inner-res";
						} ) );

		Reader reader = new Reader( dir );
		List<com.mastercard.test.flow.report.data.Entry> entries = reader.read().entries;
		assertEquals( List.of( "nested", "dependency" ),
				entries.stream().map( e -> e.description ).toList(), "index order preserved" );

		FlowData persisted = reader.detail( entries.get( 0 ) );
		assertEquals( "first motivation", persisted.motivation );
		assertEquals( Set.of( "BEN" ), persisted.exercised );
		assertEquals( 2, persisted.logs.size() );
		assertEquals( List.of( "PASS", "a", "z" ), List.copyOf( persisted.tags ) );
		assertEquals( List.of( "alpha", "zeta" ), List.copyOf( persisted.root.tags ) );
		assertEquals( "actual-outer-req", persisted.root.request.full.actual );
		InteractionData child = persisted.root.children.get( 0 );
		assertEquals( List.of( "beta", "omega" ), List.copyOf( child.tags ) );
		assertEquals( "actual-inner-res", child.response.full.actual );
		assertEquals( "actual-inner-res", child.response.asserted.actual );
	}

	/**
	 * A late-arriving basis repair changes only the {@code basis} field on disk,
	 * preserving tag ordering, dependency tags, exact decimal context values, and
	 * non-ASCII UTF-8 content.
	 *
	 * @param dir temporary report directory
	 * @throws Exception on I/O failure
	 */
	@Test
	void basisRepairPreservesExactContent( @TempDir Path dir ) throws Exception {
		String nonAscii = "h\u00e9llo \u20ac \u00fc\u00df \u65e5\u672c";
		Flow dep = Creator.build( f -> f
				.meta( m -> m.description( "dep" )
						.tags( Tags.set( "zeta", "alpha", "mid", "beta", "kappa", "omega" ) ) )
				.call( a -> a.from( Actrs.AVA ).to( Actrs.CHE )
						.request( new Text( "dep-req" ) )
						.response( new Text( "dep-res" ) ) ) );
		Flow parent = Creator.build( f -> f
				.meta( m -> m.description( "parent" ).tags( Tags.set( "base" ) ) )
				.call( a -> a.from( Actrs.AVA ).to( Actrs.BEN )
						.request( new Text( nonAscii ) )
						.response( new Text( nonAscii ) ) ) );
		Flow child = Deriver.build( parent, f -> f
				.meta( m -> m.description( "child" ).tags( Tags.add( "derived" ) ) )
				.prerequisite( dep )
				.context( new DecimalContext() )
				.residue( new Mdl.Rsd() ) );

		Writer writer = new Writer( "model", "test", dir );
		writer.with( child,
				d -> d.motivation = nonAscii,
				d -> d.tags.add( Writer.PASS_TAG ),
				d -> d.root.update( i -> i.peer == child.root(),
						i -> i.response.full.actual = nonAscii ) );

		Path childFile = dir.resolve( Writer.DETAIL_DIR_NAME )
				.resolve( Writer.detailFilename( child ) + ".html" );
		String before = Files.readString( childFile, UTF_8 );

		writer.with( parent );

		String after = Files.readString( childFile, UTF_8 );
		assertEquals(
				before.replace( "\"basis\" : null",
						"\"basis\" : \"" + Writer.detailFilename( parent ) + "\"" ),
				after, "basis repair must alter only the basis field" );

		Reader reader = new Reader( dir );
		FlowData loaded = reader.detail( reader.read().entries.get( 0 ) );
		assertEquals( nonAscii, loaded.motivation );
		assertEquals( nonAscii, loaded.root.response.full.actual );
	}

	/**
	 * Callback failures on first and repeat writes leave report state intact.
	 *
	 * @param dir temporary report directory
	 * @throws Exception on I/O failure
	 */
	@Test
	void callbackFailureLeavesStateIntact( @TempDir Path dir ) throws Exception {
		Writer writer = new Writer( "model", "test", dir );
		RuntimeException boom = new RuntimeException( "boom" );

		// First-call callback failure leaves no index or missingBases entry
		assertSame( boom, assertThrows( RuntimeException.class,
				() -> writer.with( Mdl.CHILD, d -> {
					throw boom;
				} ) ) );
		assertTrue( writer.missingBases().isEmpty(), "no ghost missingBases entry" );
		assertNull( new Reader( dir ).read(), "no index published on failed first write" );

		// Repeat-call callback failure leaves prior detail intact
		writer.with( Mdl.BASIS, d -> d.tags.add( Writer.PASS_TAG ) );
		Path basisFile = dir.resolve( Writer.DETAIL_DIR_NAME )
				.resolve( Writer.detailFilename( Mdl.BASIS ) + ".html" );
		String originalBasisHtml = Files.readString( basisFile, UTF_8 );

		assertSame( boom, assertThrows( RuntimeException.class,
				() -> writer.with( Mdl.BASIS, d -> {
					d.tags.add( "mutated" );
					throw boom;
				} ) ) );
		assertEquals( originalBasisHtml, Files.readString( basisFile, UTF_8 ) );
		assertFalse( new Reader( dir ).read().entries.get( 0 ).tags.contains( "mutated" ) );
	}

	/**
	 * Missing, unreadable, malformed, or structurally mismatched persisted details
	 * fail with descriptive {@link IllegalStateException}s.
	 *
	 * @param dir temporary report directory
	 * @throws Exception on I/O failure
	 */
	@Test
	void corruptOrMissingDetailFails( @TempDir Path dir ) throws Exception {
		Writer writer = new Writer( "model", "test", dir );
		writer.with( Mdl.BASIS, d -> d.tags.add( Writer.PASS_TAG ) );
		Path basisFile = dir.resolve( Writer.DETAIL_DIR_NAME )
				.resolve( Writer.detailFilename( Mdl.BASIS ) + ".html" );
		String originalBasisHtml = Files.readString( basisFile, UTF_8 );

		// Missing detail file on repeat
		Files.delete( basisFile );
		IllegalStateException missingErr = assertThrows( IllegalStateException.class,
				() -> writer.with( Mdl.BASIS ) );
		assertTrue( missingErr.getMessage().contains( "basis" ), missingErr.getMessage() );
		assertTrue( missingErr.getMessage().contains( "is missing from" ), missingErr.getMessage() );
		assertEquals( NoSuchFileException.class, missingErr.getCause().getClass() );

		// Unreadable detail path (directory instead of file)
		Files.createDirectory( basisFile );
		IllegalStateException readErr = assertThrows( IllegalStateException.class,
				() -> writer.with( Mdl.BASIS ) );
		assertTrue( readErr.getMessage().contains( "Failed to read report detail" ),
				readErr.getMessage() );
		assertNotNull( readErr.getCause() );
		Files.delete( basisFile );

		// Malformed HTML without markers produces a short error without echoing body
		Files.writeString( basisFile, "TRUNCATED_HUGE_BODY_PAYLOAD", UTF_8 );
		IllegalStateException malformedErr = assertThrows( IllegalStateException.class,
				() -> writer.with( Mdl.BASIS ) );
		assertTrue( malformedErr.getMessage().contains( "is malformed" ), malformedErr.getMessage() );
		assertFalse( malformedErr.getMessage().contains( "TRUNCATED_HUGE_BODY_PAYLOAD" ) );
		assertNull( malformedErr.getCause() );

		// Invalid JSON inside markers
		Files.writeString( basisFile, "// START_JSON_DATA\n{bad json\n// END_JSON_DATA", UTF_8 );
		IllegalStateException jsonErr = assertThrows( IllegalStateException.class,
				() -> writer.with( Mdl.BASIS ) );
		assertTrue( jsonErr.getMessage().contains( "Failed to read report detail" ),
				jsonErr.getMessage() );
		assertNotNull( jsonErr.getCause() );
		Files.writeString( basisFile, originalBasisHtml, UTF_8 );

		// Model interaction mismatch on repeat
		AtomicBoolean mutated = new AtomicBoolean( false );
		Flow shifting = new ShiftingFlow( Mdl.BASIS, Mdl.DEPENDENCY, mutated );
		writer.with( shifting );
		mutated.set( true );
		IllegalStateException mismatchErr = assertThrows( IllegalStateException.class,
				() -> writer.with( shifting ) );
		assertTrue( mismatchErr.getMessage().contains( "shifting" ), mismatchErr.getMessage() );
		assertNotNull( mismatchErr.getCause() );
		assertTrue( mismatchErr.getCause().getMessage().contains( "AVA->BEN" ),
				mismatchErr.getCause().getMessage() );
	}

	/**
	 * A failed basis repair retains its pending entry so a later retry succeeds.
	 *
	 * @param dir temporary report directory
	 * @throws Exception on I/O failure
	 */
	@Test
	void failedBasisRepairRemainsRetryable( @TempDir Path dir ) throws Exception {
		Writer repairWriter = new Writer( "model", "test", dir );
		repairWriter.with( Mdl.CHILD );
		Path childFile = dir.resolve( Writer.DETAIL_DIR_NAME )
				.resolve( Writer.detailFilename( Mdl.CHILD ) + ".html" );
		byte[] childBackup = Files.readAllBytes( childFile );
		Files.delete( childFile );

		assertThrows( IllegalStateException.class, () -> repairWriter.with( Mdl.BASIS ) );
		assertEquals( List.of( Mdl.BASIS ), repairWriter.missingBases().get( Mdl.CHILD ),
				"failed repair must remain pending" );

		Files.write( childFile, childBackup );
		repairWriter.with( Mdl.BASIS );
		assertTrue( repairWriter.missingBases().isEmpty(), "retry clears missingBases" );
		Reader repairReader = new Reader( dir );
		assertEquals( Writer.detailFilename( Mdl.BASIS ),
				repairReader.detail( repairReader.read().entries.get( 0 ) ).basis );
	}

	/**
	 * When two distinct {@link Flow} instances share a detail file, renaming one
	 * under {@link Writer.Indexing#IMMEDIATE} preserves the file until no flow
	 * references it.
	 *
	 * @param dir temporary report directory
	 */
	@Test
	void sharedIdentityFlowsPreserveSharedFileOnImmediateRename( @TempDir Path dir ) {
		Flow first = Creator.build( f -> f
				.meta( m -> m.description( "same" ).tags( Tags.set( "tag" ) ) )
				.call( a -> a.from( Actrs.AVA ).to( Actrs.BEN )
						.request( new Text( "req" ) )
						.response( new Text( "res" ) ) ) );
		Flow second = Creator.build( f -> f
				.meta( m -> m.description( "same" ).tags( Tags.set( "tag" ) ) )
				.call( a -> a.from( Actrs.AVA ).to( Actrs.BEN )
						.request( new Text( "req" ) )
						.response( new Text( "res" ) ) ) );

		Writer writer = new Writer( "model", "test", dir );
		writer.with( first ).with( second );
		Path sharedFile = dir.resolve( Writer.DETAIL_DIR_NAME )
				.resolve( Writer.detailFilename( first ) + ".html" );
		assertTrue( Files.isRegularFile( sharedFile ) );

		writer.with( first, d -> d.tags.add( "renamed-first" ) );
		assertTrue( Files.isRegularFile( sharedFile ),
				"shared detail must remain while second flow references it" );

		writer.with( second, d -> d.tags.add( "renamed-second" ) );
		assertFalse( Files.exists( sharedFile ),
				"old detail should be deleted once no flow references it" );
	}

	private static final class DecimalContext implements Context {
		@JsonProperty("scale")
		public final BigDecimal scale = new BigDecimal( "12.50" );

		@JsonProperty("precise")
		public final BigDecimal precise = new BigDecimal( "1234567890.12345678901234567890" );

		@Override
		public String name() {
			return "DecimalContext";
		}

		@Override
		public Set<Actor> domain() {
			return Set.of( Actrs.BEN );
		}

		@Override
		public Context child() {
			return this;
		}
	}

	private static final class ShiftingFlow implements Flow {
		private final Flow initial;
		private final Flow alternate;
		private final AtomicBoolean switched;

		private ShiftingFlow( Flow initial, Flow alternate, AtomicBoolean switched ) {
			this.initial = initial;
			this.alternate = alternate;
			this.switched = switched;
		}

		@Override
		public Metadata meta() {
			return new Metadata() {
				@Override
				public String description() {
					return "shifting";
				}

				@Override
				public Set<String> tags() {
					return Set.of( "shift" );
				}

				@Override
				public String motivation() {
					return "";
				}

				@Override
				public String trace() {
					return "";
				}
			};
		}

		@Override
		public Interaction root() {
			return switched.get() ? alternate.root() : initial.root();
		}

		@Override
		public Stream<Actor> implicit() {
			return Stream.empty();
		}

		@Override
		public Flow basis() {
			return null;
		}

		@Override
		public Stream<Dependency> dependencies() {
			return Stream.empty();
		}

		@Override
		public Stream<Context> context() {
			return Stream.empty();
		}

		@Override
		public Stream<Residue> residue() {
			return Stream.empty();
		}
	}
}
