package com.mastercard.test.flow.report;

import java.io.PrintStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.Instant;
import java.util.Arrays;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;
import java.util.stream.Stream;

import com.github.difflib.DiffUtils;
import com.github.difflib.patch.AbstractDelta;
import com.mastercard.test.flow.report.data.AssertedData;
import com.mastercard.test.flow.report.data.Entry;
import com.mastercard.test.flow.report.data.FlowData;
import com.mastercard.test.flow.report.data.Index;
import com.mastercard.test.flow.report.data.InteractionData;
import com.mastercard.test.flow.report.data.LogEvent;
import com.mastercard.test.flow.report.data.ResidueData;

/**
 * Prints a compact text summary of an execution report
 */
public class Summary {

	private static final String FAILURES_ONLY = "--failures";

	/**
	 * In order of precedence, should a flow somehow bear more than one
	 */
	private static final List<String> RESULTS = Arrays.asList(
			Writer.ERROR_TAG, Writer.FAIL_TAG, Writer.SKIP_TAG, Writer.PASS_TAG );

	private static final List<String> NOT_PASSED = Arrays.asList(
			Writer.ERROR_TAG, Writer.FAIL_TAG );

	/**
	 * Exit code when the report could not be read
	 */
	public static final int UNREADABLE = 2;

	private Summary() {
		// no instances
	}

	/**
	 * @param args The report directory, and optionally <code>--failures</code> to
	 *             limit the output to flows that did not pass
	 */
	// printing to the terminal is the purpose of this class
	@SuppressWarnings("java:S106")
	public static void main( String... args ) {
		System.exit( run( System.out, args ) );
	}

	/**
	 * @param out  Where to print the summary
	 * @param args As for {@link #main(String...)}
	 * @return The exit code: 0 if no flow failed, 1 if some flow did,
	 *         {@value #UNREADABLE} if the report could not be read
	 */
	public static int run( PrintStream out, String... args ) {
		List<String> paths = Stream.of( args )
				.filter( a -> !FAILURES_ONLY.equals( a ) )
				.toList();
		boolean failuresOnly = paths.size() < args.length;
		if( paths.size() != 1 ) {
			out.println( "Usage: Summary <report directory> [" + FAILURES_ONLY + "]" );
			return UNREADABLE;
		}

		String dir = paths.get( 0 );
		Reader reader = null;
		String unreadable = null;
		Index index = null;
		try {
			Path path = Paths.get( dir );
			if( !Files.isDirectory( path ) ) {
				unreadable = "is not a directory";
			}
			else {
				reader = new Reader( path );
				index = reader.read();
				if( index == null ) {
					unreadable = "holds no report";
				}
			}
		}
		catch( IllegalStateException | IllegalArgumentException e ) {
			unreadable = firstLine( e.getMessage() );
		}
		if( index == null ) {
			out.println( "Cannot read report " + dir + ": " + unreadable );
			return UNREADABLE;
		}

		out.println( "report: " + dir
				+ " | model: " + index.meta.modelTitle
				+ " | test: " + index.meta.testTitle
				+ " | time: " + Instant.ofEpochMilli( index.meta.timestamp ) );

		int exitCode = 0;
		for( Entry entry : index.entries ) {
			String result = RESULTS.stream()
					.filter( entry.tags::contains )
					.findFirst()
					.orElse( "not run" );
			boolean failed = NOT_PASSED.contains( result );
			if( failed || !failuresOnly ) {
				Set<String> tags = new TreeSet<>( entry.tags );
				tags.removeAll( RESULTS );
				out.println( result + " " + entry.description + " " + tags );
			}
			if( failed ) {
				exitCode = 1;
				detail( out, reader, entry );
			}
		}
		return exitCode;
	}

	private static String firstLine( String text ) {
		// the limit keeps empty lines, so text that is only a line end has a first line
		return text == null ? "" : text.split( "\\R", -1 )[0];
	}

	private static void detail( PrintStream out, Reader reader, Entry entry ) {
		FlowData flow;
		try {
			flow = reader.detail( entry );
		}
		catch( IllegalStateException | IllegalArgumentException e ) {
			out.println( "  detail unreadable: " + firstLine( e.getMessage() ) );
			return;
		}
		if( flow == null ) {
			out.println( "  no detail found" );
			return;
		}
		interaction( out, flow.root, 1, flow.exercised );
		for( ResidueData residue : flow.residue ) {
			difference( out, "residue " + residue.name, residue.masked, false );
		}
		for( LogEvent event : flow.logs ) {
			if( "ERROR".equals( event.level ) ) {
				out.println( "  ERROR " + firstLine( event.message ) );
			}
		}
	}

	/**
	 * @return The position of the next interaction, counting depth-first
	 */
	private static int interaction( PrintStream out, InteractionData ntr, int position,
			Set<String> exercised ) {
		String name = position + ". " + ntr.requester + " -> " + ntr.responder
				+ (ntr.tags.isEmpty() ? "" : " " + ntr.tags);
		boolean expected = exercised.contains( ntr.requester )
				|| exercised.contains( ntr.responder );
		difference( out, name + " request", ntr.request.asserted, expected );
		int next = position + 1;
		for( InteractionData child : ntr.children ) {
			next = interaction( out, child, next, exercised );
		}
		difference( out, name + " response", ntr.response.asserted, expected );
		return next;
	}

	/**
	 * @param expected Whether the absence of actual content is worth a line
	 */
	private static void difference( PrintStream out, String name, AssertedData data,
			boolean expected ) {
		if( data == null || data.actual == null ) {
			if( expected ) {
				out.println( "  " + name + ": not captured" );
			}
			return;
		}
		if( data.expect == null || data.expect.equals( data.actual ) ) {
			return;
		}
		out.println( "  " + name );
		// the limit keeps trailing empty lines, so a trailing newline shows as a
		// difference
		List<String> expect = Arrays.asList( data.expect.split( "\\R", -1 ) );
		List<String> actual = Arrays.asList( data.actual.split( "\\R", -1 ) );
		for( AbstractDelta<String> delta : DiffUtils.diff( expect, actual ).getDeltas() ) {
			delta.getSource().getLines().forEach( line -> out.println( "    - " + line ) );
			delta.getTarget().getLines().forEach( line -> out.println( "    + " + line ) );
		}
	}
}
