# 16 — `Executors.newCachedThreadPool(ThreadFactory)`

## Expected behavior

The pool uses the supplied factory and finishes accepted work on its named worker during orderly shutdown.

## Relevance

The desktop fallback uses a custom thread factory. The TeaVM platform check discards that branch before dependency analysis. This API is absent on the reduced branch. The previous fork passed this probe.

## Validation snapshot

Tested against the [pinned toolchains](../README.md#reproduction) in this report.

| Probe | JVM | Stock JS (Node) | Fork JS (Node) | Stock Chrome | Fork Chrome |
|---|---|---|---|---|---|
| [Case16.java](Case16.java) | Pass | Missing API | Missing API | Compile blocked | Compile blocked |

- **Stock 16**  `Class java.util.concurrent.Executors was not found`
- **Fork 16**  `Class java.util.concurrent.Executors was not found`

Headless Chrome 159 runs each compiled case in a fresh page. Compile blocked means TeaVM emitted no runnable JavaScript.

## How to reproduce

From the Unciv root with the [setup described here](../README.md#reproduction), run

```powershell
python web/validation/teavm-blockers/run.py --cases 16
```

The JVM and each generated JavaScript program must finish successfully and print their own `PASS:Case16` marker.
After a full build, run `node web/validation/teavm-blockers/browser.cjs` from the repository root to repeat the Chrome checks, including this case.
