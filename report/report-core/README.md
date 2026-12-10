
<!-- title start -->

# report-core

Report input/output

[![javadoc](https://javadoc.io/badge2/com.mastercard.test.flow/report-core/javadoc.svg)](https://javadoc.io/doc/com.mastercard.test.flow/report-core)

 * [../report](..) Visualising assertion results

<!-- title end -->

## Usage

It is unlikely that you'll need to depend directly on this module, it will be transitively supplied by [`assert-junit4`](../../assert/assert-junit4) or [`assert-junit5`](../../assert/assert-junit5).

## Functionality

This module provides an object model for the data in an execution report along with facilities for writing and reading that data to and from storage.

### Index publication

The three-argument `Writer` constructor uses `Writer.Indexing.IMMEDIATE`, preserving the compatibility behavior of publishing a complete index after every successful update.

Lifecycle-aware callers can select `Writer.Indexing.FIRST_THEN_EXPLICIT`. The first completely successful update publishes a readable snapshot; later updates write their details but leave that snapshot stale until the caller invokes `Writer.publishIndex()`. Calling `publishIndex()` before an update, or again without another update, is a no-op. JUnit 5 selects this policy internally and publishes from its final completing dynamic-test body, so ordinary `Flocessor.tests()` users do not need to call it.

Deferred index snapshots are replaced atomically, so failed publication preserves any earlier index. If a deferred detail update or publication fails, the original operation fails and later publication remains invalidated rather than advertising a misleading complete report. Detail files retain their existing direct-write failure semantics, so a failed rewrite of an already-indexed detail is not guaranteed to preserve that detail's prior contents.

### Text summary

The execution report is built to be read in a browser. The `Summary` class prints the outcome of the same run as a few lines of plain text, which suits a terminal, a build log, or an AI coding agent that is running the tests.

It is also the quickest way to see every problem in a flow. A failing test shows only the first problem that the flow ran into, but the report records all of them, and the summary lists them all.

#### Running it

Give it the path of a report directory. Run it from a module that already runs flow tests, so that Maven supplies the classpath:

```
mvn -q exec:java -Dexec.mainClass=com.mastercard.test.flow.report.Summary -Dexec.classpathScope=test -Dexec.args="path/to/report"
```

Add `--failures` after the path to list only the flows that did not pass. The summary only reads the report. It does not change it and it does not open a browser.

If the path contains a space, wrap the whole argument in single quotes, so that the double quotes reach Maven: `'-Dexec.args="path with spaces/report"'`.

#### Reading the output

```
report: path/to/report | model: model title | test: test title | time: 2026-12-10T11:17:49.123Z
PASS basis [abc, def]
FAIL nested [a, z]
  1. AVA -> BEN request
    - b
    + B
  2. BEN -> CHE response: not captured
  3. BEN -> CHE [beta, omega] response
    - inner-res
    + other
  residue differing
    - x
    + y
  ERROR Encountered error: java.lang.IllegalStateException: boom
SKIP dependency [abc, ghi]
not run dependent [mno, pqr]
```

 * The first line says which report was read, the model and the test that produced it, and when it was written, so you can check that it belongs to the run you just made.
 * Then there is one line for each flow: its result, its description and its tags. `not run` means that the flow is in the report but was never exercised.
 * A flow with the result `FAIL` or `ERROR` is followed by the detail of what went wrong:
   * Each message whose content differs from the expectation is named by its position in the flow, the two actors, any tags on the interaction, and whether it is the request or the response. Positions count from 1 at the first interaction and then follow the calls that it makes.
   * Under the name are only the lines that differ. A line that starts with `-` was expected and did not appear. A line that starts with `+` appeared and was not expected.
   * `not captured` marks a message that the system under test should have sent or received, but for which the test recorded nothing, so it could not be compared. This usually means that the system stopped before it got that far. It also appears for any message that the test does not capture at all.
   * `residue` lines show the same kind of difference for data that the flow leaves behind, such as a database row.
   * `ERROR` lines hold the first line of each error that was logged while the flow ran.
   * `no detail found` or `detail unreadable` means that the report file for that flow is missing or damaged.

#### Exit code

| code | meaning |
| ---- | ------- |
| `0` | The report was read, and no flow has the result `FAIL` or `ERROR` |
| `1` | The report was read, and at least one flow has the result `FAIL` or `ERROR` |
| `2` | The report could not be read. One line names the path and the reason |

## Testing

In addition to the unit tests for the report input/output functionality, this module also contains [selenium-powered](https://www.selenium.dev/) tests to exercise the functionality of the [report webapp](../report-ng).

The following system properties offer some control over the behaviour of the selenium-based tests:

| property            | description |
| ------------------- | ------------|
| `browser.skip`  | Set to `true` to skip test execution. This is convenient if you haven't changed the webapp. |
| `browser.show`  | Set to `true` to show test execution on a visible browser instance |
| `browser.share` | Set to `true` to use a single browser instance for all tests. This is faster, but can exhibit stability issues |
