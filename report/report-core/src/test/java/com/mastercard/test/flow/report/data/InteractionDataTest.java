package com.mastercard.test.flow.report.data;

import static java.util.Collections.emptyList;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.TreeSet;

import org.junit.jupiter.api.Test;

import com.mastercard.test.flow.Flow;
import com.mastercard.test.flow.Interaction;
import com.mastercard.test.flow.builder.Creator;
import com.mastercard.test.flow.msg.txt.Text;
import com.mastercard.test.flow.report.Mdl.Actrs;

/**
 * Exercises {@link InteractionData}
 */
@SuppressWarnings("static-method")
class InteractionDataTest {

	/**
	 * Exercises
	 * {@link InteractionData#update(java.util.function.Predicate, java.util.function.Consumer)}
	 */
	@Test
	void update() {
		InteractionData child = new InteractionData( "BEN", "CHE", new TreeSet<>(),
				null, null, emptyList() );
		InteractionData parent = new InteractionData( "AVA", "BEN", new TreeSet<>(),
				null, null, Arrays.asList( child ) );

		parent.update( i -> "CHE".equals( i.responder ), i -> i.tags.add( "updated" ) );

		assertEquals( "[]", parent.tags.toString() );
		assertEquals( "[updated]", child.tags.toString() );
	}

	/**
	 * Exercises {@link InteractionData#withPeer(Interaction)} across nested
	 * interactions and unsorted tags.
	 */
	@Test
	void withPeer() {
		Flow flow = Creator.build( f -> f
				.meta( m -> m.description( "nested" ) )
				.call( a -> a.from( Actrs.AVA ).to( Actrs.BEN )
						.request( new Text( "req1" ) )
						.call( b -> b.to( Actrs.CHE )
								.request( new Text( "req2" ) )
								.response( new Text( "res2" ) ) )
						.response( new Text( "res1" ) ) ) );
		Interaction rootNtr = flow.root();
		Interaction childNtr = rootNtr.children().findFirst().orElseThrow();

		TransmissionData childReq = new TransmissionData( new MessageData( "req2", null, "a2", null ),
				new AssertedData( null, null ) );
		TransmissionData childRes = new TransmissionData( new MessageData( "res2", null, "r2", null ),
				new AssertedData( null, null ) );
		InteractionData deserializedChild = new InteractionData( "BEN", "CHE",
				new LinkedHashSet<>( List.of( "zeta", "alpha" ) ), childReq, childRes, emptyList() );
		InteractionData deserializedRoot = new InteractionData( "AVA", "BEN",
				new LinkedHashSet<>( List.of( "omega", "beta" ) ), null, null,
				List.of( deserializedChild ) );

		InteractionData linked = deserializedRoot.withPeer( rootNtr );

		assertSame( rootNtr, linked.peer );
		assertEquals( List.of( "beta", "omega" ), List.copyOf( linked.tags ) );
		assertEquals( 1, linked.children.size() );
		InteractionData linkedChild = linked.children.get( 0 );
		assertSame( childNtr, linkedChild.peer );
		assertEquals( List.of( "alpha", "zeta" ), List.copyOf( linkedChild.tags ) );
		assertSame( childReq, linkedChild.request );
		assertSame( childRes, linkedChild.response );
	}

	/**
	 * Exercises mismatch detection in
	 * {@link InteractionData#withPeer(Interaction)}.
	 */
	@Test
	void withPeerMismatch() {
		Flow flow = Creator.build( f -> f
				.meta( m -> m.description( "single" ) )
				.call( a -> a.from( Actrs.AVA ).to( Actrs.BEN )
						.request( new Text( "req" ) )
						.response( new Text( "res" ) ) ) );
		Interaction root = flow.root();

		InteractionData badRequester = new InteractionData( "CHE", "BEN", new TreeSet<>(),
				null, null, emptyList() );
		IllegalStateException reqErr = assertThrows( IllegalStateException.class,
				() -> badRequester.withPeer( root ) );
		assertTrue( reqErr.getMessage().contains( "CHE->BEN" ), reqErr.getMessage() );
		assertTrue( reqErr.getMessage().contains( "AVA->BEN" ), reqErr.getMessage() );

		InteractionData badResponder = new InteractionData( "AVA", "CHE", new TreeSet<>(),
				null, null, emptyList() );
		IllegalStateException resErr = assertThrows( IllegalStateException.class,
				() -> badResponder.withPeer( root ) );
		assertTrue( resErr.getMessage().contains( "AVA->CHE" ), resErr.getMessage() );

		InteractionData extraChild = new InteractionData( "AVA", "BEN", new TreeSet<>(),
				null, null, List.of(
						new InteractionData( "BEN", "CHE", new TreeSet<>(), null, null, emptyList() ) ) );
		IllegalStateException childErr = assertThrows( IllegalStateException.class,
				() -> extraChild.withPeer( root ) );
		assertTrue( childErr.getMessage().contains( "1 children, model has 0" ),
				childErr.getMessage() );
	}
}
