# 19 — `ScheduledThreadPoolExecutor`

## Expected behavior

A one-shot scheduled callable completes and publishes its result through a scheduled future.

## Relevance

The JVM coroutine adapter checks this scheduled pool type. The web dispatcher no longer constructs the JVM adapter. This API is absent on the reduced branch. The previous fork passed this probe.

## Validation snapshot

Tested against the [pinned toolchains](../README.md#reproduction) in this report.

| Probe | JVM | Stock JS (Node) | Fork JS (Node) | Stock Chrome | Fork Chrome |
|---|---|---|---|---|---|
| [Case19.java](Case19.java) | Pass | Missing API | Missing API | Compile blocked | Compile blocked |

- **Stock 19**  `Class java.util.concurrent.ScheduledThreadPoolExecutor was not found`
- **Fork 19**  `Class java.util.concurrent.ScheduledThreadPoolExecutor was not found`

Headless Chrome 159 runs each compiled case in a fresh page. Compile blocked means TeaVM emitted no runnable JavaScript.

## How to reproduce

From the Unciv root with the [setup described here](../README.md#reproduction), run

```powershell
python web/validation/teavm-blockers/run.py --cases 19
```

The JVM and each generated JavaScript program must finish successfully and print their own `PASS:Case19` marker.
After a full build, run `node web/validation/teavm-blockers/browser.cjs` from the repository root to repeat the Chrome checks, including this case.
