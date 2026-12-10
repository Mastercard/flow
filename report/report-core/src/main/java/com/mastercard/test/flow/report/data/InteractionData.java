package com.mastercard.test.flow.report.data;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;
import java.util.function.Consumer;
import java.util.function.Predicate;
import java.util.stream.Collectors;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.mastercard.test.flow.Actor;
import com.mastercard.test.flow.Interaction;
import com.mastercard.test.flow.Message;

/**
 * Encapsulates the data of {@link Interaction}
 */
public class InteractionData {

	/**
	 * The name of the actor that sends the request
	 */
	@JsonProperty("requester")
	public final String requester;

	/**
	 * The name of the actor that sends the response
	 */
	@JsonProperty("responder")
	public final String responder;

	/**
	 * {@link Interaction} tags
	 */
	@JsonProperty("tags")
	public final Set<String> tags;

	/**
	 * The request
	 */
	@JsonProperty("request")
	public final TransmissionData request;
	/**
	 * The response
	 */
	@JsonProperty("response")
	public final TransmissionData response;

	/**
	 * Child interactions
	 */
	@JsonProperty("children")
	public final List<InteractionData> children;

	/**
	 * The interaction from which this data is extracted
	 */
	@JsonIgnore
	public final Interaction peer;

	private InteractionData(
			Interaction peer,
			String requester,
			String responder,
			Set<String> tags,
			TransmissionData request,
			TransmissionData response,
			List<InteractionData> children ) {
		this.peer = peer;
		this.requester = requester;
		this.responder = responder;
		this.tags = new TreeSet<>( tags );
		this.request = request;
		this.response = response;
		this.children = children;
	}

	/**
	 * @param requester Requesting {@link Actor}
	 * @param responder Responding {@link Actor}
	 * @param tags      metadata
	 * @param request   Request {@link Message}
	 * @param response  Response {@link Message}
	 * @param children  Consequences
	 */
	public InteractionData(
			@JsonProperty("requester") String requester,
			@JsonProperty("responder") String responder,
			@JsonProperty("tags") Set<String> tags,
			@JsonProperty("request") TransmissionData request,
			@JsonProperty("response") TransmissionData response,
			@JsonProperty("children") List<InteractionData> children ) {
		this( null, requester, responder, tags, request, response, children );
	}

	/**
	 * @param ntr The interaction to capture
	 */
	public InteractionData( Interaction ntr ) {
		this(
				ntr,
				ntr.requester().name(),
				ntr.responder().name(),
				ntr.tags(),
				new TransmissionData( ntr.request() ),
				new TransmissionData( ntr.response() ),
				ntr.children()
						.map( InteractionData::new )
						.collect( Collectors.toList() ) );
	}

	/**
	 * Re-attaches {@link #peer} references from a live {@link Interaction} tree
	 * onto this deserialized data.
	 *
	 * @param ntr The corresponding {@link Interaction} from the model
	 * @return A copy of this tree with {@link #peer} populated on every node
	 * @throws IllegalStateException If the interaction structure or actor names no
	 *                               longer match
	 */
	public InteractionData withPeer( Interaction ntr ) {
		String expectedRequester = ntr.requester().name();
		String expectedResponder = ntr.responder().name();
		if( !expectedRequester.equals( requester ) || !expectedResponder.equals( responder ) ) {
			throw new IllegalStateException( String.format(
					"Persisted interaction %s->%s does not match model interaction %s->%s",
					requester, responder, expectedRequester, expectedResponder ) );
		}
		List<Interaction> modelChildren = ntr.children().toList();
		if( children.size() != modelChildren.size() ) {
			throw new IllegalStateException( String.format(
					"Persisted interaction %s->%s has %d children, model has %d",
					requester, responder, children.size(), modelChildren.size() ) );
		}
		List<InteractionData> linkedChildren = new ArrayList<>( children.size() );
		for( int i = 0; i < children.size(); i++ ) {
			linkedChildren.add( children.get( i ).withPeer( modelChildren.get( i ) ) );
		}
		return new InteractionData( ntr, requester, responder, tags, request, response,
				linkedChildren );
	}

	/**
	 * Applies data updates
	 *
	 * @param target returns true for interactions to update
	 * @param update How to update appropriate interactions
	 */
	public void update( Predicate<InteractionData> target, Consumer<InteractionData> update ) {
		if( target.test( this ) ) {
			update.accept( this );
		}
		children.forEach( c -> c.update( target, update ) );
	}
}
