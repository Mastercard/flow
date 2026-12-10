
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

The source of a derived flow shows only what it changes, so you cannot read its complete messages from the code. The `Inspector` class prints them as plain text. It lists the flows of a model, shows the messages of one flow, and shows how one flow differs from the flow it was derived from. It only reads the model: nothing is started, and no test or report is needed. That suits a terminal, and it suits an AI coding agent that is looking for a flow to build on.

### Setting it up

The inspector needs your model, so add a small launcher next to it, in the same way as for [coppice](../coppice):

```java
public class ModelInspector {
	public static void main( String... args ) {
		System.exit( Inspector.inspect( MySystem.MODEL, System.out, args ) );
	}
}
```

Then run it from the module that holds the launcher, so that Maven supplies the classpath:

```
mvn -q exec:java -Dexec.mainClass=your.pkg.ModelInspector -Dexec.classpathScope=test -Dexec.args="list --include abc"
```

### Finding flows

`tags` prints every tag that the model declares, one on each line. Start there to see which words you can filter on. It takes no options, and it does not need to build any flow, so it is quick on a large model too.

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
| `--responder BEN` | have the `--content` text in an interaction that this actor answers. Without `--content` it does not narrow the flows |

The text of `--description`, `--content` and `--responder` is matched without regard to case. It is plain text, not a pattern.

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

 * The `basis` lines name the flow that this one was derived from, then the flow that one was derived from, and so on. The comparison is always with the first of them. That flow does not have to be in the model that you are inspecting.
 * A line that starts with `-` is in the basis and not in the flow. A line that starts with `+` is in the flow and not in the basis. A message that is the same in both is not printed.
 * `added` marks an interaction that the basis does not have, and its messages are printed whole. An interaction that only the basis has is named on a line that ends with `removed`.
 * An interaction is compared with the one in the basis that has the same two actors and the same tags.
 * A flow that was not derived from another prints `no basis`.

### Comparing two flows

Two flows that were derived from the same basis each differ from it in many lines, and it is hard to see from that how they differ from each other. Add `--against` with the identity of another flow, and `diff` compares the flow with that one in place of its basis.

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

 * The `against` line names the flow that was compared with. Lines that start with `-` are in that flow, and lines that start with `+` are in the flow you selected.
 * Give the identity exactly as `list` prints it.
 * The other flow is looked for among the flows that `--include` and `--exclude` allow, so those tags have to fit both flows. If it is not found, `diff` prints `No flow matches --against`.

### When the selection is not one flow

`show` and `diff` need exactly one flow. If more than one is left, they print the identities of up to 20 of them and then how many there are, so that you can pick one. If none is left, they print `No flow matches`.

### Exit code

| code | meaning |
| ---- | ------- |
| `0` | The answer was printed. A `list` that finds no flows prints nothing, and that is not an error |
| `2` | The arguments were not understood, `show` or `diff` did not get exactly one flow, or the `--against` flow was not found |

### On a large model

The tags are handed to the model, so a model that builds its flows on demand only builds the ones that can match. Give `--include` whenever you can, also when you select a flow by its identity. `--content` has to produce the text of every message of every flow that the other options leave, so it is the slowest option. On a model of about 11,000 flows it added roughly ten seconds to a search of all flows.
