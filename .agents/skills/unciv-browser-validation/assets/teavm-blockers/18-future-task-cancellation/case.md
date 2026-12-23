# 18 — `FutureTask.cancel`

## Expected behavior

Cancelling before execution prevents the callable from running, marks the task done and makes retrieval throw `CancellationException`. A negative timeout returns an already completed result immediately and throws TimeoutException for unfinished work.

## Relevance

This isolates cancellation of a Java FutureTask. The game uses coroutine jobs on the browser event loop. This API is absent on the reduced branch. The previous fork passed this probe.

## Validation snapshot

Tested against the [pinned toolchains](../README.md#reproduction) in this report.

| Probe | JVM | Stock JS (Node) | Fork JS (Node) | Stock Chrome | Fork Chrome |
|---|---|---|---|---|---|
| [Case18.java](Case18.java) | Pass | Missing API | Missing API | Compile blocked | Compile blocked |

- **Stock 18**  `Class java.util.concurrent.FutureTask was not found`
- **Fork 18**  `Class java.util.concurrent.FutureTask was not found`

Headless Chrome 159 runs each compiled case in a fresh page. Compile blocked means TeaVM emitted no runnable JavaScript.

## How to reproduce

From the Unciv root with the [setup described here](../README.md#reproduction), run

```powershell
python web/validation/teavm-blockers/run.py --cases 18
```

The JVM and each generated JavaScript program must finish successfully and print their own `PASS:Case18` marker.
After a full build, run `node web/validation/teavm-blockers/browser.cjs` from the repository root to repeat the Chrome checks, including this case.
