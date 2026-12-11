package com.mastercard.test.flow.validation;

import static java.util.stream.Collectors.toCollection;

import java.io.PrintStream;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;
import java.util.function.Function;
import java.util.stream.Stream;

import com.github.difflib.DiffUtils;
import com.github.difflib.patch.AbstractDelta;
import com.mastercard.test.flow.Flow;
import com.mastercard.test.flow.Interaction;
import com.mastercard.test.flow.Message;
import com.mastercard.test.flow.Model;

/**
 * Answers questions about the {@link Flow}s of a {@link Model} as plain text,
 * without exercising any system
 */
public class Inspector {

	/**
	 * Exit code when the arguments are invalid or do not select exactly one flow
	 */
	public static final int INVALID = 2;

	private static final String TAGS = "tags";
	private static final String LIST = "list";
	private static final String SHOW = "show";
	private static final String DIFF = "diff";
	private static final String INCLUDE = "--include";
	private static final String EXCLUDE = "--exclude";
	private static final String DESCRIPTION = "--description";
	private static final String CONTENT = "--content";
	private static final String RESPONDER = "--responder";
	private static final String TRACE = "--trace";
	private static final String AGAINST = "--against";

	private static final List<String> COMMANDS = Arrays.asList( LIST, SHOW, DIFF );
	private static final List<String> VALUED = Arrays.asList(
			INCLUDE, EXCLUDE, DESCRIPTION, CONTENT, RESPONDER, AGAINST );

	/**
	 * The most flows that an ambiguous selection will name
	 */
	private static final int CANDIDATES = 20;

	private static final String USAGE = "Usage: tags | list|show|diff"
			+ " [" + INCLUDE + " tag,tag] [" + EXCLUDE + " tag,tag] [" + DESCRIPTION + " text]"
			+ " [" + CONTENT + " text] [" + RESPONDER + " actor] [" + TRACE + "] [" + AGAINST
			+ " identity] [identity]";

	private final PrintStream out;
	private final Map<String, String> options = new HashMap<>();
	private String identity;

	private Inspector( PrintStream out ) {
		this.out = out;
	}

	/**
	 * @param model The flows to inspect
	 * @param out   Where to print the answer
	 * @param args  <code>tags</code> on its own, or <code>list</code>,
	 *              <code>show</code> or <code>diff</code>, then the options that
	 *              narrow the flows, then optionally the identity of one flow
	 * @return The exit code: 0 if the answer was printed, {@value #INVALID} if the
	 *         arguments are invalid or do not select exactly one flow
	 */
	public static int inspect( Model model, PrintStream out, String... args ) {
		if( args.length == 1 && TAGS.equals( args[0] ) ) {
			model.tags().union().forEach( out::println );
			return 0;
		}
		Inspector inspector = new Inspector( out );
		if( !inspector.parse( args ) ) {
			out.println( USAGE );
			return INVALID;
		}
		List<Flow> flows = inspector.matches( model );
		if( LIST.equals( args[0] ) ) {
			flows.forEach( inspector::list );
			return 0;
		}
		if( flows.isEmpty() ) {
			out.println( "No flow matches" );
			return INVALID;
		}
		if( flows.size() > 1 ) {
			flows.stream().limit( CANDIDATES ).forEach( flow -> out.println( flow.meta().id() ) );
			out.println( flows.size() + " flows match, select one by its identity" );
			return INVALID;
		}
		Flow flow = flows.get( 0 );
		Flow other = flow.basis();
		String against = inspector.options.get( AGAINST );
		if( against != null ) {
			other = model.flows( inspector.tags( INCLUDE ), inspector.tags( EXCLUDE ) )
					.filter( f -> against.equals( f.meta().id() ) )
					.findFirst().orElse( null );
			if( other == null ) {
				out.println( "No flow matches " + AGAINST );
				return INVALID;
			}
		}
		out.println( flow.meta().id() );
		out.println( "  trace: " + flow.meta().trace() );
		if( SHOW.equals( args[0] ) ) {
			inspector.walk( flow.root(), 1, inspector::show );
		}
		else {
			inspector.diff( flow, other );
		}
		return 0;
	}

	private boolean parse( String... args ) {
		if( args.length == 0 || !COMMANDS.contains( args[0] ) ) {
			return false;
		}
		Iterator<String> remaining = Arrays.asList( args ).subList( 1, args.length ).iterator();
		while( remaining.hasNext() ) {
			if( !accept( args[0], remaining.next(), remaining ) ) {
				return false;
			}
		}
		return true;
	}

	/**
	 * @param remaining The arguments after this one, from which an option takes its
	 *                  value
	 * @return Whether the argument was understood
	 */
	private boolean accept( String command, String arg, Iterator<String> remaining ) {
		if( TRACE.equals( arg ) && LIST.equals( command ) ) {
			options.put( TRACE, "" );
			return true;
		}
		if( VALUED.contains( arg )
				&& (!AGAINST.equals( arg ) || DIFF.equals( command ))
				&& remaining.hasNext() ) {
			String value = remaining.next();
			options.put( arg, value );
			return !value.startsWith( "--" );
		}
		if( !arg.startsWith( "--" ) && identity == null ) {
			identity = arg;
			return true;
		}
		return false;
	}

	private List<Flow> matches( Model model ) {
		String content = options.get( CONTENT );
		return model.flows( tags( INCLUDE ), tags( EXCLUDE ) )
				.filter( flow -> identity == null || identity.equals( flow.meta().id() ) )
				.filter( flow -> contains( flow.meta().description(),
						options.getOrDefault( DESCRIPTION, "" ) ) )
				.filter( flow -> content == null || all( flow.root() )
						.filter( this::wanted )
						.anyMatch( ntr -> contains( ntr.request().assertable(), content )
								|| contains( ntr.response().assertable(), content ) ) )
				.toList();
	}

	private Set<String> tags( String option ) {
		return Stream.of( options.getOrDefault( option, "" ).split( "," ) )
				.filter( tag -> !tag.isEmpty() )
				.collect( toCollection( TreeSet::new ) );
	}

	private static boolean contains( String text, String part ) {
		return text.toLowerCase( Locale.ROOT ).contains( part.toLowerCase( Locale.ROOT ) );
	}

	private static Stream<Interaction> all( Interaction ntr ) {
		return Stream.concat( Stream.of( ntr ), ntr.children().flatMap( Inspector::all ) );
	}

	private boolean wanted( Interaction ntr ) {
		String responder = options.get( RESPONDER );
		return responder == null || responder.equalsIgnoreCase( ntr.responder().name() );
	}

	private void list( Flow flow ) {
		out.println( flow.meta().id()
				+ (options.containsKey( TRACE ) ? " | " + flow.meta().trace() : "") );
	}

	/**
	 * Visits the messages of the wanted interactions in the order they are sent
	 *
	 * @return The position of the next interaction, counting depth-first
	 */
	private int walk( Interaction ntr, int position, Visitor visitor ) {
		String name = position + ". " + name( ntr );
		if( wanted( ntr ) ) {
			visitor.visit( name + " request", ntr, Interaction::request );
		}
		int next = position + 1;
		for( Interaction child : ntr.children().toList() ) {
			next = walk( child, next, visitor );
		}
		if( wanted( ntr ) ) {
			visitor.visit( name + " response", ntr, Interaction::response );
		}
		return next;
	}

	private interface Visitor {
		void visit( String name, Interaction ntr, Function<Interaction, Message> message );
	}

	private static String name( Interaction ntr ) {
		return ntr.requester().name() + " -> " + ntr.responder().name()
				+ (ntr.tags().isEmpty() ? "" : " " + new TreeSet<>( ntr.tags() ));
	}

	private void show( String name, Interaction ntr, Function<Interaction, Message> message ) {
		out.println( "  " + name );
		lines( message.apply( ntr ) ).forEach( line -> out.println( "    " + line ) );
	}

	private static List<String> lines( Message message ) {
		return Arrays.asList( message.assertable().split( "\\R", -1 ) );
	}

	/**
	 * @param other The basis of the flow, or the flow that was asked for instead
	 */
	private void diff( Flow flow, Flow other ) {
		if( other == null ) {
			out.println( "  no basis" );
			return;
		}
		if( options.containsKey( AGAINST ) ) {
			out.println( "  against: " + other.meta().id() );
		}
		else {
			for( Flow basis = other; basis != null; basis = basis.basis() ) {
				out.println( "  basis: " + basis.meta().id() );
			}
		}

		// interactions of the other flow that have yet to be paired
		Map<List<Object>, Deque<Interaction>> unpaired = new HashMap<>();
		all( other.root() ).forEach( ntr -> unpaired
				.computeIfAbsent( pairing( ntr ), key -> new ArrayDeque<>() )
				.add( ntr ) );
		Map<Interaction, Interaction> pairs = new IdentityHashMap<>();
		all( flow.root() ).forEach( ntr -> pairs.put( ntr,
				unpaired.getOrDefault( pairing( ntr ), new ArrayDeque<>() ).poll() ) );

		walk( flow.root(), 1, ( name, ntr, message ) -> {
			Interaction pair = pairs.get( ntr );
			if( pair == null ) {
				show( name + ": added", ntr, message );
				return;
			}
			List<AbstractDelta<String>> deltas = DiffUtils
					.diff( lines( message.apply( pair ) ), lines( message.apply( ntr ) ) )
					.getDeltas();
			if( !deltas.isEmpty() ) {
				out.println( "  " + name );
			}
			for( AbstractDelta<String> delta : deltas ) {
				delta.getSource().getLines().forEach( line -> out.println( "    - " + line ) );
				delta.getTarget().getLines().forEach( line -> out.println( "    + " + line ) );
			}
		} );

		all( other.root() )
				.filter( this::wanted )
				.filter( ntr -> unpaired.get( pairing( ntr ) ).contains( ntr ) )
				.forEach( ntr -> out.println( "  " + name( ntr ) + ": removed" ) );
	}

	/**
	 * @return What an interaction must share with one in the other flow to be
	 *         compared with it
	 */
	private static List<Object> pairing( Interaction ntr ) {
		return Arrays.asList( ntr.requester().name(), ntr.responder().name(), ntr.tags() );
	}
}
