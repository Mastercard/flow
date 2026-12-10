package com.mastercard.test.flow.validation;

import static com.mastercard.test.flow.util.Tags.tags;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.io.UnsupportedEncodingException;
import java.util.Set;
import java.util.stream.Stream;

import org.junit.jupiter.api.Test;

import com.mastercard.test.flow.Flow;
import com.mastercard.test.flow.Interaction;
import com.mastercard.test.flow.Message;
import com.mastercard.test.flow.Metadata;
import com.mastercard.test.flow.Model;
import com.mastercard.test.flow.util.TaggedGroup;

/**
 * Exercises {@link Inspector}
 */
@SuppressWarnings("static-method")
class InspectorTest {

	private static final String USAGE = "Usage: tags | list|show|diff"
			+ " [--include tag,tag] [--exclude tag,tag] [--description text]"
			+ " [--content text] [--responder actor] [--trace] [--against identity] [identity]\n";

	/**
	 * <pre>
	 * basis [abc, def]      AVA -> BEN ( BEN -> CHE [quiet] )
	 * derived [abc, ghi]    AVA -> BEN ( BEN -> CHE [quiet], BEN -> DAN )
	 * pruned [xyz]          AVA -> BEN
	 * </pre>
	 *
	 * Each is the basis of the next
	 */
	private static Model model() {
		Interaction basisRoot = ntr( "AVA", "Hi Ben!\nHow are you?", "Hi Ava!\nFine", "BEN" );
		Interaction basisChild = ntr( "BEN", "Any cheese?", "No cheese", "CHE", "quiet" );
		when( basisRoot.children() ).thenAnswer( a -> Stream.of( basisChild ) );
		Flow basis = flow( "basis", "Basis.java:1", null, basisRoot, "abc", "def" );

		Interaction derivedRoot = ntr( "AVA", "Hi Ben!\nHow is Che?", "Hi Ava!\nFine", "BEN" );
		Interaction derivedChild = ntr( "BEN", "Any cheese?", "Some Cheddar", "CHE", "quiet" );
		Interaction derivedAdded = ntr( "BEN", "Dan?", "Yes?\nI'm here", "DAN" );
		when( derivedRoot.children() ).thenAnswer( a -> Stream.of( derivedChild, derivedAdded ) );
		Flow derived = flow( "derived", "Derived.java:2", basis, derivedRoot, "abc", "ghi" );

		Interaction prunedRoot = ntr( "AVA", "Hi Ben!\nHow is Che?", "Hi Ava!\nFine", "BEN" );
		Flow pruned = flow( "pruned", "Pruned.java:3", derived, prunedRoot, "xyz" );

		return model( basis, derived, pruned );
	}

	/**
	 * The tags of the model are printed without asking it for any flow
	 */
	@Test
	void modelTags() {
		Model model = mock( Model.class );
		when( model.tags() ).thenReturn( new TaggedGroup( "abc" ).union( "xyz", "def" ) );

		assertEquals( "exit 0\nabc\ndef\nxyz\n", run( model, "tags" ) );
		verify( model, never() ).flows( any(), any() );

		assertEquals( "exit 2\n" + USAGE, run( model, "tags", "--include", "abc" ) );
	}

	/**
	 * Flows are listed by identity
	 */
	@Test
	void list() {
		check( 0, ""
				+ "basis [abc, def]\n"
				+ "derived [abc, ghi]\n"
				+ "pruned [xyz]\n",
				"list" );
	}

	/**
	 * The trace is added on request
	 */
	@Test
	void listTrace() {
		check( 0, ""
				+ "basis [abc, def] | Basis.java:1\n"
				+ "derived [abc, ghi] | Derived.java:2\n"
				+ "pruned [xyz] | Pruned.java:3\n",
				"list", "--trace" );
	}

	/**
	 * Flows are narrowed by tags
	 */
	@Test
	void tagFilters() {
		check( 0, "basis [abc, def]\nderived [abc, ghi]\n", "list", "--include", "abc" );
		check( 0, "basis [abc, def]\n", "list", "--include", "abc,def" );
		check( 0, "derived [abc, ghi]\npruned [xyz]\n", "list", "--exclude", "def" );
		check( 0, "derived [abc, ghi]\n", "list", "--exclude", "def,xyz" );
		check( 0, "derived [abc, ghi]\n", "list", "--include", "abc", "--exclude", "def" );
	}

	/**
	 * Flows are narrowed by a case-insensitive part of the description
	 */
	@Test
	void descriptionFilter() {
		check( 0, "derived [abc, ghi]\n", "list", "--description", "RIV" );
		check( 0, "basis [abc, def]\n", "list", "--description", "basis" );
	}

	/**
	 * Flows are narrowed by a case-insensitive part of a message, in requests and
	 * in responses
	 */
	@Test
	void contentFilter() {
		check( 0, "derived [abc, ghi]\npruned [xyz]\n", "list", "--content", "how IS che" );
		check( 0, "derived [abc, ghi]\n", "list", "--content", "CHEDDAR" );
	}

	/**
	 * The content filter can be limited to the interactions of one responder
	 */
	@Test
	void contentFilterResponder() {
		check( 0, "basis [abc, def]\nderived [abc, ghi]\n",
				"list", "--content", "cheese", "--responder", "che" );
		check( 0, "", "list", "--content", "cheese", "--responder", "BEN" );
		check( 0, "basis [abc, def]\n", "list", "--content", "how are", "--responder", "BEN" );
	}

	/**
	 * Messages are only rendered when the content filter asks for it
	 */
	@Test
	void listDoesNotRender() {
		Interaction root = ntr( "AVA", "unused", "unused", "BEN" );
		Message unrenderable = mock( Message.class );
		when( unrenderable.assertable() ).thenThrow( new IllegalStateException( "rendered" ) );
		when( root.request() ).thenReturn( unrenderable );
		Model model = model( flow( "costly", "Costly.java:4", null, root, "abc" ) );

		assertEquals( "exit 0\ncostly [abc]\n", run( model, "list" ) );
	}

	/**
	 * A flow can be picked out by its exact identity
	 */
	@Test
	void identity() {
		check( 0, "derived [abc, ghi]\n", "list", "derived [abc, ghi]" );
		check( 0, "", "list", "derived" );
	}

	/**
	 * An empty list is not an error
	 */
	@Test
	void listEmpty() {
		check( 0, "", "list", "--include", "nope" );
	}

	/**
	 * The messages of one flow are printed whole, in the order they are sent
	 */
	@Test
	void show() {
		check( 0, ""
				+ "derived [abc, ghi]\n"
				+ "  trace: Derived.java:2\n"
				+ "  1. AVA -> BEN request\n"
				+ "    Hi Ben!\n"
				+ "    How is Che?\n"
				+ "  2. BEN -> CHE [quiet] request\n"
				+ "    Any cheese?\n"
				+ "  2. BEN -> CHE [quiet] response\n"
				+ "    Some Cheddar\n"
				+ "  3. BEN -> DAN request\n"
				+ "    Dan?\n"
				+ "  3. BEN -> DAN response\n"
				+ "    Yes?\n"
				+ "    I'm here\n"
				+ "  1. AVA -> BEN response\n"
				+ "    Hi Ava!\n"
				+ "    Fine\n",
				"show", "derived [abc, ghi]" );
	}

	/**
	 * The messages can be limited to the interactions of one responder, which keep
	 * their position in the whole flow
	 */
	@Test
	void showResponder() {
		check( 0, ""
				+ "derived [abc, ghi]\n"
				+ "  trace: Derived.java:2\n"
				+ "  3. BEN -> DAN request\n"
				+ "    Dan?\n"
				+ "  3. BEN -> DAN response\n"
				+ "    Yes?\n"
				+ "    I'm here\n",
				"show", "--description", "derived", "--responder", "dan" );
	}

	/**
	 * Windows line endings in a message do not leak into the output
	 */
	@Test
	void showLineEndings() {
		Interaction root = ntr( "AVA", "one\r\ntwo", "three\n", "BEN" );
		Model model = model( flow( "windows", "Windows.java:5", null, root ) );

		assertEquals( ""
				+ "exit 0\n"
				+ "windows []\n"
				+ "  trace: Windows.java:5\n"
				+ "  1. AVA -> BEN request\n"
				+ "    one\n"
				+ "    two\n"
				+ "  1. AVA -> BEN response\n"
				+ "    three\n"
				+ "    \n",
				run( model, "show" ) );
	}

	/**
	 * An empty line at the end of a message is a difference like any other
	 */
	@Test
	void diffTrailingLine() {
		Flow basis = flow( "short", "Short.java:13", null, ntr( "AVA", "one", "same", "BEN" ) );
		Flow derived = flow( "long", "Long.java:14", basis, ntr( "AVA", "one\n", "same", "BEN" ) );

		assertEquals( ""
				+ "exit 0\n"
				+ "long []\n"
				+ "  trace: Long.java:14\n"
				+ "  basis: short []\n"
				+ "  1. AVA -> BEN request\n"
				+ "    + \n",
				run( model( basis, derived ), "diff", "long []" ) );
	}

	/**
	 * The filters have to leave exactly one flow
	 */
	@Test
	void selection() {
		check( 2, ""
				+ "basis [abc, def]\n"
				+ "derived [abc, ghi]\n"
				+ "2 flows match, select one by its identity\n",
				"show", "--include", "abc" );
		check( 2, "No flow matches\n", "show", "--include", "nope" );
		check( 2, "No flow matches\n", "diff", "no such identity" );
	}

	/**
	 * A loose selection on a large model does not flood the output
	 */
	@Test
	void selectionLimit() {
		Flow[] flows = new Flow[21];
		StringBuilder listed = new StringBuilder();
		for( int i = 0; i < flows.length; i++ ) {
			flows[i] = flow( "flow " + i, "Many.java:" + i, null, ntr( "AVA", "req", "res", "BEN" ) );
			if( i < 20 ) {
				listed.append( "flow " ).append( i ).append( " []\n" );
			}
		}

		assertEquals( "exit 2\n" + listed + "21 flows match, select one by its identity\n",
				run( model( flows ), "show" ) );
	}

	/**
	 * Only the lines that differ from the basis are printed, and an interaction
	 * that the basis lacks is printed whole
	 */
	@Test
	void diff() {
		check( 0, ""
				+ "derived [abc, ghi]\n"
				+ "  trace: Derived.java:2\n"
				+ "  basis: basis [abc, def]\n"
				+ "  1. AVA -> BEN request\n"
				+ "    - How are you?\n"
				+ "    + How is Che?\n"
				+ "  2. BEN -> CHE [quiet] response\n"
				+ "    - No cheese\n"
				+ "    + Some Cheddar\n"
				+ "  3. BEN -> DAN request: added\n"
				+ "    Dan?\n"
				+ "  3. BEN -> DAN response: added\n"
				+ "    Yes?\n"
				+ "    I'm here\n",
				"diff", "derived [abc, ghi]" );
	}

	/**
	 * The whole basis chain is named, nearest first, and interactions that only the
	 * direct basis has are named
	 */
	@Test
	void diffRemoved() {
		check( 0, ""
				+ "pruned [xyz]\n"
				+ "  trace: Pruned.java:3\n"
				+ "  basis: derived [abc, ghi]\n"
				+ "  basis: basis [abc, def]\n"
				+ "  BEN -> CHE [quiet]: removed\n"
				+ "  BEN -> DAN: removed\n",
				"diff", "--include", "xyz" );
	}

	/**
	 * A flow that was not derived from another
	 */
	@Test
	void diffNoBasis() {
		check( 0, ""
				+ "basis [abc, def]\n"
				+ "  trace: Basis.java:1\n"
				+ "  no basis\n",
				"diff", "--description", "basis" );
	}

	/**
	 * The differences can be limited to the interactions of one responder
	 */
	@Test
	void diffResponder() {
		check( 0, ""
				+ "derived [abc, ghi]\n"
				+ "  trace: Derived.java:2\n"
				+ "  basis: basis [abc, def]\n"
				+ "  2. BEN -> CHE [quiet] response\n"
				+ "    - No cheese\n"
				+ "    + Some Cheddar\n",
				"diff", "derived [abc, ghi]", "--responder", "CHE" );
		check( 0, ""
				+ "pruned [xyz]\n"
				+ "  trace: Pruned.java:3\n"
				+ "  basis: derived [abc, ghi]\n"
				+ "  basis: basis [abc, def]\n"
				+ "  BEN -> DAN: removed\n",
				"diff", "pruned [xyz]", "--responder", "DAN" );
	}

	/**
	 * Interactions between the same actors with the same tags are paired in order
	 */
	@Test
	void diffRepeated() {
		Interaction basisRoot = ntr( "AVA", "start", "end", "BEN" );
		Interaction basisFirst = ntr( "BEN", "first", "1", "CHE" );
		Interaction basisSecond = ntr( "BEN", "second", "2", "CHE" );
		when( basisRoot.children() ).thenAnswer( a -> Stream.of( basisFirst, basisSecond ) );
		Flow basis = flow( "twice", "Twice.java:6", null, basisRoot );

		Interaction moreRoot = ntr( "AVA", "start", "end", "BEN" );
		Interaction moreFirst = ntr( "BEN", "first", "1", "CHE" );
		Interaction moreSecond = ntr( "BEN", "second", "two", "CHE" );
		Interaction moreThird = ntr( "BEN", "third", "3", "CHE" );
		when( moreRoot.children() ).thenAnswer( a -> Stream.of( moreFirst, moreSecond, moreThird ) );
		Flow more = flow( "thrice", "Thrice.java:7", basis, moreRoot );

		Interaction fewerRoot = ntr( "AVA", "start", "end", "BEN" );
		Interaction fewerFirst = ntr( "BEN", "first", "1", "CHE" );
		when( fewerRoot.children() ).thenAnswer( a -> Stream.of( fewerFirst ) );
		Flow fewer = flow( "once", "Once.java:8", basis, fewerRoot );

		Model model = model( basis, more, fewer );

		assertEquals( ""
				+ "exit 0\n"
				+ "thrice []\n"
				+ "  trace: Thrice.java:7\n"
				+ "  basis: twice []\n"
				+ "  3. BEN -> CHE response\n"
				+ "    - 2\n"
				+ "    + two\n"
				+ "  4. BEN -> CHE request: added\n"
				+ "    third\n"
				+ "  4. BEN -> CHE response: added\n"
				+ "    3\n",
				run( model, "diff", "thrice []" ) );

		assertEquals( ""
				+ "exit 0\n"
				+ "once []\n"
				+ "  trace: Once.java:8\n"
				+ "  basis: twice []\n"
				+ "  BEN -> CHE: removed\n",
				run( model, "diff", "once []" ) );
	}

	/**
	 * Interactions are only paired when their tags are the same, however the tags
	 * are printed
	 */
	@Test
	void diffTags() {
		Interaction basisRoot = ntr( "AVA", "old", "same", "BEN", "a, b" );
		Flow basis = flow( "one tag", "OneTag.java:9", null, basisRoot );
		Interaction derivedRoot = ntr( "AVA", "new", "same", "BEN", "a", "b" );
		Flow derived = flow( "two tags", "TwoTags.java:10", basis, derivedRoot );

		assertEquals( ""
				+ "exit 0\n"
				+ "two tags []\n"
				+ "  trace: TwoTags.java:10\n"
				+ "  basis: one tag []\n"
				+ "  1. AVA -> BEN [a, b] request: added\n"
				+ "    new\n"
				+ "  1. AVA -> BEN [a, b] response: added\n"
				+ "    same\n"
				+ "  AVA -> BEN [a, b]: removed\n",
				run( model( basis, derived ), "diff", "two tags []" ) );
	}

	/**
	 * A flow is compared with its basis even when the basis is not in the model
	 */
	@Test
	void diffBasisOutsideModel() {
		Flow elsewhere = flow( "elsewhere", "Elsewhere.java:11", null,
				ntr( "AVA", "theirs", "same", "BEN" ) );
		Flow here = flow( "here", "Here.java:12", elsewhere,
				ntr( "AVA", "ours", "same", "BEN" ) );
		Model model = model( here );

		assertEquals( "exit 0\nhere []\n", run( model, "list" ) );
		assertEquals( ""
				+ "exit 0\n"
				+ "here []\n"
				+ "  trace: Here.java:12\n"
				+ "  basis: elsewhere []\n"
				+ "  1. AVA -> BEN request\n"
				+ "    - theirs\n"
				+ "    + ours\n",
				run( model, "diff" ) );
	}

	/**
	 * A flow can be compared with any other flow of the model, where the basis
	 * chain is not of interest
	 */
	@Test
	void diffAgainst() {
		check( 0, ""
				+ "pruned [xyz]\n"
				+ "  trace: Pruned.java:3\n"
				+ "  against: basis [abc, def]\n"
				+ "  1. AVA -> BEN request\n"
				+ "    - How are you?\n"
				+ "    + How is Che?\n"
				+ "  BEN -> CHE [quiet]: removed\n",
				"diff", "pruned [xyz]", "--against", "basis [abc, def]" );
	}

	/**
	 * A flow that has no basis can still be compared with another
	 */
	@Test
	void diffAgainstNoBasis() {
		check( 0, ""
				+ "basis [abc, def]\n"
				+ "  trace: Basis.java:1\n"
				+ "  against: pruned [xyz]\n"
				+ "  1. AVA -> BEN request\n"
				+ "    - How is Che?\n"
				+ "    + How are you?\n"
				+ "  2. BEN -> CHE [quiet] request: added\n"
				+ "    Any cheese?\n"
				+ "  2. BEN -> CHE [quiet] response: added\n"
				+ "    No cheese\n",
				"diff", "basis [abc, def]", "--against", "pruned [xyz]" );
	}

	/**
	 * The other flow is looked for among the flows that the tag options allow
	 */
	@Test
	void diffAgainstTags() {
		check( 0, ""
				+ "derived [abc, ghi]\n"
				+ "  trace: Derived.java:2\n"
				+ "  against: basis [abc, def]\n"
				+ "  2. BEN -> CHE [quiet] response\n"
				+ "    - No cheese\n"
				+ "    + Some Cheddar\n",
				"diff", "derived [abc, ghi]", "--include", "abc", "--responder", "CHE",
				"--against", "basis [abc, def]" );
		check( 2, "No flow matches --against\n",
				"diff", "derived [abc, ghi]", "--include", "ghi", "--against", "basis [abc, def]" );
		check( 2, "No flow matches --against\n",
				"diff", "derived [abc, ghi]", "--exclude", "def", "--against", "basis [abc, def]" );
		check( 2, "No flow matches --against\n",
				"diff", "derived [abc, ghi]", "--against", "basis" );
	}

	/**
	 * An option is only accepted by the command that it applies to
	 */
	@Test
	void misplacedOptions() {
		check( 2, USAGE, "show", "pruned [xyz]", "--against", "basis [abc, def]" );
		check( 2, USAGE, "list", "--against", "basis [abc, def]" );
		check( 2, USAGE, "show", "pruned [xyz]", "--trace" );
		check( 2, USAGE, "diff", "pruned [xyz]", "--trace" );
	}

	/**
	 * Arguments that cannot be understood
	 */
	@Test
	void usage() {
		check( 2, USAGE );
		check( 2, USAGE, "browse" );
		check( 2, USAGE, "list", "--colour" );
		check( 2, USAGE, "list", "--include" );
		check( 2, USAGE, "list", "--include", "--trace" );
		check( 2, USAGE, "list", "one identity", "another identity" );
	}

	private static void check( int exit, String output, String... args ) {
		assertEquals( "exit " + exit + "\n" + output, run( model(), args ) );
	}

	private static String run( Model model, String... args ) {
		ByteArrayOutputStream bytes = new ByteArrayOutputStream();
		try( PrintStream out = new PrintStream( bytes, true, "UTF-8" ) ) {
			int exit = Inspector.inspect( model, out, args );
			return "exit " + exit + "\n" + bytes.toString( "UTF-8" ).replace( "\r", "" );
		}
		catch( UnsupportedEncodingException e ) {
			throw new IllegalStateException( e );
		}
	}

	private static Model model( Flow... flows ) {
		Model model = mock( Model.class );
		when( model.flows( any(), any() ) ).thenAnswer( a -> {
			Set<String> include = a.getArgument( 0 );
			Set<String> exclude = a.getArgument( 1 );
			return Stream.of( flows )
					.filter( f -> f.meta().tags().containsAll( include ) )
					.filter( f -> exclude.stream().noneMatch( f.meta().tags()::contains ) );
		} );
		return model;
	}

	private static Flow flow( String description, String trace, Flow basis, Interaction root,
			String... tags ) {
		Metadata meta = mock( Metadata.class );
		when( meta.description() ).thenReturn( description );
		when( meta.tags() ).thenReturn( tags( tags ) );
		when( meta.trace() ).thenReturn( trace );
		when( meta.id() ).thenCallRealMethod();

		Flow flow = mock( Flow.class );
		when( flow.meta() ).thenReturn( meta );
		when( flow.basis() ).thenReturn( basis );
		when( flow.root() ).thenReturn( root );
		return flow;
	}

	private static Interaction ntr( String from, String req, String res,
			String to, String... tags ) {
		Interaction ntr = mock( Interaction.class );
		when( ntr.requester() ).thenReturn( () -> from );
		Message reqm = msg( req );
		when( ntr.request() ).thenReturn( reqm );
		when( ntr.responder() ).thenReturn( () -> to );
		Message resm = msg( res );
		when( ntr.response() ).thenReturn( resm );
		when( ntr.tags() ).thenReturn( tags( tags ) );
		when( ntr.children() ).thenAnswer( a -> Stream.empty() );
		return ntr;
	}

	private static Message msg( String content ) {
		Message msg = mock( Message.class );
		when( msg.assertable() ).thenReturn( content );
		return msg;
	}
}
