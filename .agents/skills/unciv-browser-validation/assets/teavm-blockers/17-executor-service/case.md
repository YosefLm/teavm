# 17 — `ExecutorService.submit, Future.get, shutdown`

## Expected behavior

All three submit overloads reject null tasks. After orderly shutdown the callable returns 42, both runnables have run and their futures return null and the supplied value respectively. The pool terminates.

## Relevance

The cached pool inherits submit from TAbstractExecutorService. This probe checks the shared implementation independently of the web dispatcher.

## Caveats

The cached pool supplies a concrete service. The callable makes task completion observable independently of Kotlin.

## Validation snapshot

Tested against the [pinned toolchains](../README.md#reproduction) in this report.

| Probe | JVM | Stock JS (Node) | Fork JS (Node) | Stock Chrome | Fork Chrome |
|---|---|---|---|---|---|
| [Case17.java](Case17.java) | Pass | Missing API | Pass | Compile blocked | Pass |

- **Stock 17**  `Class java.util.concurrent.Executors was not found`

Headless Chrome 159 runs each compiled case in a fresh page. Compile blocked means TeaVM emitted no runnable JavaScript.

## How to reproduce

From the Unciv root with the [setup described here](../README.md#reproduction), run

```powershell
python web/validation/teavm-blockers/run.py --cases 17
```

The JVM and each generated JavaScript program must finish successfully and print their own `PASS:Case17` marker.
After a full build, run `node web/validation/teavm-blockers/browser.cjs` from the repository root to repeat the Chrome checks, including this case.
