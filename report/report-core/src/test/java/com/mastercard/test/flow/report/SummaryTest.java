package com.mastercard.test.flow.report;

import static java.nio.charset.StandardCharsets.UTF_8;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.Instant;
import java.util.List;
import java.util.stream.Stream;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import com.mastercard.test.flow.Flow;
import com.mastercard.test.flow.Interaction;
import com.mastercard.test.flow.builder.Creator;
import com.mastercard.test.flow.msg.txt.Text;
import com.mastercard.test.flow.report.Mdl.Actrs;
import com.mastercard.test.flow.report.data.AssertedData;
import com.mastercard.test.flow.report.data.LogEvent;
import com.mastercard.test.flow.report.data.ResidueData;
import com.mastercard.test.flow.util.Tags;

/**
 * Exercises {@link Summary}
 */
@SuppressWarnings("static-method")
class SummaryTest {

	private static final String USAGE = "Usage: Summary <report directory> [--failures]";

	/**
	 * Calls the same pair of actors twice, so that only position tells the
	 * interactions apart
	 */
	private static final Flow NESTED = Creator.build( f -> f
			.meta( m -> m.description( "nested" ).tags( Tags.set( "z", "a" ) ) )
			.call( a -> a.from( Actrs.AVA ).to( Actrs.BEN )
					.request( new Text( "outer-req" ) )
					.call( b -> b.to( Actrs.CHE )
							.request( new Text( "first-req" ) )
							.response( new Text( "first-res" ) ) )
					.call( b -> b.to( Actrs.CHE )
							.tags( Tags.set( "omega", "beta" ) )
							.request( new Text( "inner-req" ) )
							.response( new Text( "inner-res" ) ) )
					.response( new Text( "outer-res" ) ) ) );

	/**
	 * The report directory is the only mandatory argument
	 */
	@Test
	void usage() {
		assertEquals( USAGE, run( 2 ) );
		assertEquals( USAGE, run( 2, "--failures" ) );
		assertEquals( USAGE, run( 2, "one", "two" ) );
		assertEquals( USAGE, run( 2, "one", "--unknown" ) );
	}

	/**
	 * A path that cannot be read as a report is named along with the reason
	 *
	 * @param dir temporary directory
	 * @throws Exception IO failure
	 */
	@Test
	void unreadable( @TempDir Path dir ) throws Exception {
		assertEquals( "Cannot read report <dir>/absent: is not a directory",
				run( 2, dir, dir.resolve( "absent" ).toString() ) );

		assertEquals( "Cannot read report <dir>: holds no report",
				run( 2, dir, dir.toString() ) );

		Files.write( dir.resolve( "index.html" ), "not a report\nat all".getBytes( UTF_8 ) );
		assertEquals( "Cannot read report <dir>: Start or end line not found in",
				run( 2, dir, dir.toString() ) );

		assertTrue( run( 2, "bad\0path" ).startsWith( "Cannot read report bad" ) );
	}

	/**
	 * Every flow is listed with its result, and a flow that did not pass sets the
	 * exit code
	 *
	 * @param dir temporary report directory
	 */
	@Test
	void flows( @TempDir Path dir ) {
		WriterTest.writeReport( dir ).with( NESTED );

		assertEquals( Copy.pasta(
				"report: <dir> | model: model title | test: test title | time: <time>",
				"PASS basis [abc, def]",
				"FAIL child [abc, def, extra!, ghi]",
				"SKIP dependency [abc, ghi, jkl, mno]",
				"ERROR dependent [mno, pqr, stu]",
				"not run nested [a, z]" ),
				Copy.pasta( run( 1, dir, dir.toString() ) ) );

		assertEquals( Copy.pasta(
				"report: <dir> | model: model title | test: test title | time: <time>",
				"FAIL child [abc, def, extra!, ghi]",
				"ERROR dependent [mno, pqr, stu]" ),
				Copy.pasta( run( 1, dir, "--failures", dir.toString() ) ) );
	}

	/**
	 * Skipped and unexercised flows do not count as failures
	 *
	 * @param dir temporary report directory
	 */
	@Test
	void noFailures( @TempDir Path dir ) {
		new Writer( "model", "test", dir )
				.with( Mdl.BASIS, d -> d.tags.add( Writer.PASS_TAG ) )
				.with( Mdl.DEPENDENCY, d -> d.tags.add( Writer.SKIP_TAG ) )
				.with( NESTED );

		assertEquals( Copy.pasta(
				"report: <dir> | model: model | test: test | time: <time>",
				"PASS basis [abc, def]",
				"SKIP dependency [abc, ghi, jkl, mno]",
				"not run nested [a, z]" ),
				Copy.pasta( run( 0, dir, dir.toString() ) ) );

		assertEquals( Copy.pasta(
				"report: <dir> | model: model | test: test | time: <time>" ),
				Copy.pasta( run( 0, dir, dir.toString(), "--failures" ) ) );
	}

	/**
	 * A flow that did not pass shows only the lines that differ, for every
	 * interaction and residue that was compared, and its errors
	 *
	 * @param dir temporary report directory
	 */
	@Test
	void differences( @TempDir Path dir ) {
		Interaction root = NESTED.root();
		List<Interaction> children = root.children().toList();

		new Writer( "model", "test", dir ).with( NESTED,
				d -> d.tags.add( Writer.FAIL_TAG ),
				d -> d.root.update( i -> i.peer == root, i -> {
					i.request.asserted.expect = "a\nb\nc";
					i.request.asserted.actual = "a\nB\nc\nd";
				} ),
				d -> d.root.update( i -> i.peer == children.get( 0 ), i -> {
					i.request.asserted.expect = "same";
					i.request.asserted.actual = "same";
					i.response.asserted.expect = "never arrived";
				} ),
				d -> d.root.update( i -> i.peer == children.get( 1 ), i -> {
					i.response.asserted.expect = "inner-res";
					i.response.asserted.actual = "other";
				} ),
				d -> d.residue.add( new ResidueData( "unchecked", null, null, null ) ),
				d -> d.residue.add( new ResidueData( "matching", null, null,
						new AssertedData( "x", "x" ) ) ),
				d -> d.residue.add( new ResidueData( "differing", null, null,
						new AssertedData( "x", "y" ) ) ),
				d -> d.residue.add( new ResidueData( "trailing", null, null,
						new AssertedData( "x\n", "x" ) ) ),
				d -> d.logs.add( new LogEvent( Instant.EPOCH, "INFO", "src", "chatter" ) ),
				d -> d.logs.add( new LogEvent( Instant.EPOCH, "ERROR", "src",
						"Encountered error: java.lang.IllegalStateException: boom\n\tat somewhere" ) ),
				d -> d.logs.add( new LogEvent( Instant.EPOCH, "ERROR", "src", null ) ),
				d -> d.logs.add( new LogEvent( Instant.EPOCH, "ERROR", "src", "\n" ) ),
				d -> d.logs.add( new LogEvent( Instant.EPOCH, "ERROR", "src", "last" ) ) );

		assertEquals( Copy.pasta(
				"report: <dir> | model: model | test: test | time: <time>",
				"FAIL nested [a, z]",
				"  1. AVA -> BEN request",
				"    - b",
				"    + B",
				"    + d",
				"  3. BEN -> CHE [beta, omega] response",
				"    - inner-res",
				"    + other",
				"  residue differing",
				"    - x",
				"    + y",
				"  residue trailing",
				"    - ",
				"  ERROR Encountered error: java.lang.IllegalStateException: boom",
				"  ERROR ",
				"  ERROR ",
				"  ERROR last" ),
				Copy.pasta( run( 1, dir, dir.toString() ) ) );
	}

	/**
	 * A message that the exercised actors should have sent or received, but which
	 * was not captured, is named. Messages between other actors are not.
	 *
	 * @param dir temporary report directory
	 */
	@Test
	void notCaptured( @TempDir Path dir ) {
		Interaction root = NESTED.root();
		List<Interaction> children = root.children().toList();

		new Writer( "model", "test", dir )
				.with( NESTED,
						d -> d.tags.add( Writer.FAIL_TAG ),
						d -> d.exercised.add( "BEN" ),
						d -> d.root.update( i -> i.peer == root, i -> {
							i.request.asserted.expect = "same";
							i.request.asserted.actual = "same";
							i.response.asserted.expect = "x";
							i.response.asserted.actual = "y";
						} ),
						d -> d.root.update( i -> i.peer == children.get( 0 ), i -> {
							i.request.asserted.expect = "a";
							i.request.asserted.actual = "b";
						} ) )
				.with( Mdl.DEPENDENCY,
						d -> d.tags.add( Writer.FAIL_TAG ),
						d -> d.exercised.add( "BEN" ) );

		assertEquals( Copy.pasta(
				"report: <dir> | model: model | test: test | time: <time>",
				"FAIL nested [a, z]",
				"  2. BEN -> CHE request",
				"    - a",
				"    + b",
				"  2. BEN -> CHE response: not captured",
				"  3. BEN -> CHE [beta, omega] request: not captured",
				"  3. BEN -> CHE [beta, omega] response: not captured",
				"  1. AVA -> BEN response",
				"    - x",
				"    + y",
				"FAIL dependency [abc, ghi, jkl, mno]" ),
				Copy.pasta( run( 1, dir, dir.toString() ) ) );
	}

	/**
	 * A flow that did not pass and has lost or damaged its detail file says so, and
	 * the rest of the report is still summarised
	 *
	 * @param dir temporary report directory
	 * @throws Exception IO failure
	 */
	@Test
	void missingDetail( @TempDir Path dir ) throws Exception {
		new Writer( "model", "test", dir )
				.with( Mdl.BASIS, d -> d.tags.add( Writer.ERROR_TAG ) )
				.with( Mdl.DEPENDENCY, d -> d.tags.add( Writer.PASS_TAG ) );
		List<Path> details;
		try( Stream<Path> files = Files.list( dir.resolve( "detail" ) ) ) {
			details = files.toList();
		}

		for( Path detail : details ) {
			Files.write( detail, "not a detail\nat all".getBytes( UTF_8 ) );
		}
		assertEquals( Copy.pasta(
				"report: <dir> | model: model | test: test | time: <time>",
				"ERROR basis [abc, def]",
				"  detail unreadable: Start or end line not found in",
				"PASS dependency [abc, ghi, jkl, mno]" ),
				Copy.pasta( run( 1, dir, dir.toString() ) ) );

		for( Path detail : details ) {
			Files.delete( detail );
		}
		assertEquals( Copy.pasta(
				"report: <dir> | model: model | test: test | time: <time>",
				"ERROR basis [abc, def]",
				"  no detail found",
				"PASS dependency [abc, ghi, jkl, mno]" ),
				Copy.pasta( run( 1, dir, dir.toString() ) ) );
	}

	private static String run( int exitCode, String... args ) {
		ByteArrayOutputStream captured = new ByteArrayOutputStream();
		int actual = Summary.run( new PrintStream( captured, true, UTF_8 ), args );
		String output = new String( captured.toByteArray(), UTF_8 );
		assertEquals( exitCode, actual, output );
		return output.replace( "\r", "" ).trim();
	}

	private static String run( int exitCode, Path dir, String... args ) {
		return run( exitCode, args )
				.replace( dir.toString(), "<dir>" )
				.replace( '\\', '/' )
				.replaceAll( "\\d{4}-\\d\\d-\\d\\dT[\\d:.]+Z", "<time>" );
	}
}
