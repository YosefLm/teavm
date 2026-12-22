---
name: unciv-browser-validation
description: Compare the Unciv compatibility cases on stock TeaVM and this fork, run generated JS in Chrome and Node, check JVM and compiler baselines, refresh the per-case reports, and review license compatibility of fork changes.
---

Run from this TeaVM checkout. Use the Unciv web fork (tested at YosefLm/unciv-web f8ad846cb3479ee20c7b21d8ed6436fa64f59062), a separate upstream TeaVM checkout and this fork. See [setup and pinned baseline](assets/teavm-blockers/README.md#reproduction). Confirm the source revisions and disclose local modifications. Keep Gradle runs serial. Set CHROME to the browser executable if needed.

From the fork root run:

```powershell
python .agents/skills/unciv-browser-validation/scripts/validate.py --unciv ../Unciv --stock ../teavm-vanilla
```

Pass --gradle with a Gradle 9.6.1 executable if needed. The script installs the bundled suite only if missing and otherwise uses the existing Unciv suite. Read the active suite before running it. Output stays under Unciv/web/validation/teavm-blockers. Use --browser-only only for fresh, complete builds of the same sources. It repeats Chrome and regenerates reports. Never use a partial build for a full report.

Check results.json, README.md and all 47 case.md files. Count the 44 primary application probes separately from 12b and 13b. Missing APIs block compilation. Browser failures require an emitted program. Cases 45-47 are compiler JUnit suites and have no browser entry point. Investigate Node/Chrome differences in build/<target>/CaseNN.browser.log. Report the two revisions, Chrome version, counts and remaining failures. This suite does not exercise a full game session.

If asked to file an issue, check for an existing report in the requested fork and include exact versions, minimal reproduction, expected and observed behavior. Do not publish the suite or contact upstream without a request.

## Review license compatibility for each fix

Use the [license inventory](provenance.md) to assess whether the fork can distribute the change under its intended Apache-2.0 terms. Apply the same criteria regardless of who wrote the code or what tools they used. Independent implementations do not require a pre-existing port source.

1. Record the changed files, symbols and related cases. Distinguish inherited code, independent additions, third-party adaptations and unknown origins. Record unknowns honestly. A shared signature, header or similarity score alone cannot establish copying or clearance.
2. For incorporated third-party code, link the exact repository, revision, files and applicable license. Check file-specific exceptions and dependencies. Preserve required notices, attribution, license texts and change statements. Check the specific terms before reusing any OpenJDK implementation.
3. Keep existing code when no incompatibility has been identified. Record concrete attribution gaps separately and correct them where possible. Flag uncertain third-party rights for review before distribution. Recommend replacement only for the affected portions when the intended use cannot satisfy their terms or permission cannot be obtained.
4. Update the inventory with evidence and the resulting action. Keep optional alternatives separate from actual sources. Report runtime compatibility independently using the browser workflow above.
