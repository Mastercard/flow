package com.mastercard.test.flow.example.app.model;

import com.mastercard.test.flow.validation.Inspector;

/**
 * Launcher for an {@link Inspector} of {@link ExampleSystem#MODEL}
 */
public class InspectorMain {

	/**
	 * @param args As for {@link Inspector#inspect}
	 */
	public static void main( String[] args ) {
		System.exit( Inspector.inspect( ExampleSystem.MODEL, System.out, args ) );
	}
}
