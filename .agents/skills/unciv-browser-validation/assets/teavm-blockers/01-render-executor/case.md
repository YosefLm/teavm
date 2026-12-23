# Serial render executor

## Expected behavior

Two tasks finish in submission order on one worker. The first sleeps and resumes on that same thread.

## Relevance

This tests the old serial render executor. The current gdx-teavm backend uses a suspendable worker. This API is absent on the reduced branch. The previous fork passed this probe.

## Validation snapshot

Tested against the [pinned toolchains](../README.md#reproduction) in this report.

| Probe | JVM | Stock JS (Node) | Fork JS (Node) | Stock Chrome | Fork Chrome |
|---|---|---|---|---|---|
| [Case01.java](Case01.java) | Pass | Missing API | Missing API | Compile blocked | Compile blocked |

- **Stock 01**  `Class java.util.concurrent.ThreadPoolExecutor was not found`
- **Fork 01**  `Class java.util.concurrent.ThreadPoolExecutor was not found`

Headless Chrome 159 runs each compiled case in a fresh page. Compile blocked means TeaVM emitted no runnable JavaScript.

## How to reproduce

From the Unciv root with the [setup described here](../README.md#reproduction), run

```powershell
python web/validation/teavm-blockers/run.py --cases 1
```

The JVM and each generated JavaScript program must finish successfully and print their own `PASS:Case01` marker.
After a full build, run `node web/validation/teavm-blockers/browser.cjs` from the repository root to repeat the Chrome checks, including this case.
