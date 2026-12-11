
<!-- title start -->

# validation-core

Model validation components

[![javadoc](https://javadoc.io/badge2/com.mastercard.test.flow/validation-core/javadoc.svg)](https://javadoc.io/doc/com.mastercard.test.flow/validation-core)

 * [../validation](..) Checking model consistency

<!-- title end -->

## Overview

This module provides:
 * An API for defining validation checks to apply to system models
 * A suggested range of validation checks
 * An abstract mechanism for performing such checks
 * A text [inspector](#inspecting-a-model) that shows what the flows of a model contain

The `validation-junit4` and `validation-junit5` projects provide concrete implementations of the check mechanism.
One or other of those should be applied to your system model.

## Usage

It is unlikely that you'll need to depend directly on this module, it will be supplied transitively by `validation-junit4` or `validation-junit5`.

## Custom checks

Implement `Validation` to add your own checks to those supplied by `AbstractValidator.defaultChecks()`.
Each `Validation` produces a stream of `Check` instances, so keep the number of checks proportional to the size of the model - a check for every pair of flows will exhaust memory on large models.
Where the property being checked is that some per-flow value is unique across the model, extend `FlowKeyCheck`: it groups flows by that value in a single pass and reports every flow that shares a value in one violation.

## Inspecting a model

The source of a derived flow shows only what it changes. The `Inspector` class prints the rest as plain text: the tags and the flows of a model, the complete messages of one flow, and the lines by which one flow differs from another. It works from the model alone, in a terminal, which also suits an AI coding agent that is looking for a flow to build on.

### Setting it up

The inspector needs your model, so add a small launcher next to it, in the same way as for [coppice](../coppice), as in [InspectorMain][InspectorMain]:

<!-- code_link_start -->

[InspectorMain]: ../../example/app-model/src/test/java/com/mastercard/test/flow/example/app/model/InspectorMain.java

<!-- code_link_end -->

```java
public class ModelInspector {
	public static void main( String... args ) {
		System.exit( Inspector.inspect( MySystem.MODEL, System.out, args ) );
	}
}
```

Then run it from the module that holds the launcher. `test-compile` builds the launcher, and Maven supplies the classpath:

```
mvn -q test-compile exec:java "-Dexec.mainClass=your.pkg.ModelInspector" "-Dexec.classpathScope=test" "-Dexec.args=list --include abc"
```

Put single quotes around an argument that contains spaces, such as a flow's identity: `"-Dexec.args=show --include abc 'derived [abc, ghi]'"`.

### Finding flows

`tags` prints every tag that the model declares, one on each line. These are the words that `--include` and `--exclude` accept.

`list` prints one line for each flow: its description and then its tags. Together these are the identity of the flow.

```
basis [abc, def]
derived [abc, ghi]
pruned [xyz]
```

These options narrow the flows. They can be combined, and they work the same way for `show` and `diff`.

| option | keeps the flows that |
| ------ | -------------------- |
| `--include abc,def` | have all of these tags |
| `--exclude abc,def` | have none of these tags |
| `--description text` | have this text in their description |
| `--content text` | have this text in a request or a response |
| `--responder BEN` | have the `--content` text in an interaction that this actor answers |

`--description`, `--content` and `--responder` match plain text and ignore case.

Add `--trace` to `list` to see where each flow is defined in the code:

```
derived [abc, ghi] | Derived.java:2
```

### Reading one flow

`show` prints the complete messages of one flow, in the order they are sent. Choose the flow by giving its identity exactly as `list` prints it, or by using the options above so that only one flow is left.

```
> show "derived [abc, ghi]" --responder DAN
derived [abc, ghi]
  trace: Derived.java:2
  3. BEN -> DAN request
    Dan?
  3. BEN -> DAN response
    Yes?
    I'm here
```

 * Each message is named by the position of its interaction in the flow, the two actors, any tags on the interaction, and whether it is the request or the response. Positions count from 1 at the first interaction and then follow the calls that it makes.
 * `--responder` limits the output to the interactions that this actor answers. They keep the position that they have in the whole flow.
 * The messages are printed as the model holds them, including the values that a test would mask before comparing.

### Comparing a flow with its basis

`diff` prints only what the flow changes in the flow that it was derived from.

```
> diff "derived [abc, ghi]"
derived [abc, ghi]
  trace: Derived.java:2
  basis: basis [abc, def]
  1. AVA -> BEN request
    - How are you?
    + How is Che?
  2. BEN -> CHE [quiet] response
    - No cheese
    + Some Cheddar
  3. BEN -> DAN request: added
    Dan?
  3. BEN -> DAN response: added
    Yes?
    I'm here
```

 * The `basis` lines name the flow that this one was derived from, then the flow that one was derived from, and so on. The comparison is with the first of them, wherever it is defined.
 * Only the lines that differ are printed. A line that starts with `-` is in the basis, and a line that starts with `+` is in the flow.
 * `added` marks an interaction that only the flow has, and its messages are printed whole. `removed` marks an interaction that only the basis has.
 * An interaction is compared with the one in the basis that has the same two actors and the same tags.
 * A flow that was not derived from another prints `no basis`.

### Comparing two flows

Two flows that were derived from the same basis can each differ from it in many lines. To see how they differ from each other, add `--against` with the identity of the other flow, and `diff` compares with that flow in place of the basis.

```
> diff "pruned [xyz]" --against "basis [abc, def]"
pruned [xyz]
  trace: Pruned.java:3
  against: basis [abc, def]
  1. AVA -> BEN request
    - How are you?
    + How is Che?
  BEN -> CHE [quiet]: removed
```

 * The `against` line names the other flow. It stands where the basis stood, so the rest reads as above.
 * Give the identity exactly as `list` prints it.
 * Both flows must pass the `--include` and `--exclude` filters.

### When the selection is not one flow

`show` and `diff` need exactly one flow. If more than one is left, they print the identities of up to 20 of them and then how many there are, so that you can pick one. If none is left, they print `No flow matches`.

### Exit code

| code | meaning |
| ---- | ------- |
| `0` | The answer was printed. A `list` that finds no flow prints nothing |
| `2` | The arguments were not understood, `show` or `diff` did not get exactly one flow, or the `--against` flow was not found |

### On a large model

Filter by tags first, also when you select a flow by its identity. The tags are handed to the model, and a model that builds its flows on demand then builds only the flows that can match.
