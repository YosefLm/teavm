"""Run the bundled compatibility suite using the Unciv web build."""
import argparse
import json
from pathlib import Path
import shutil
import subprocess
import sys

skill = Path(__file__).resolve().parents[1]
fork = skill.parents[2]
parser = argparse.ArgumentParser()
parser.add_argument("--unciv", type=Path, required=True)
parser.add_argument("--stock", type=Path, required=True)
parser.add_argument("--gradle", default=shutil.which("gradle"))
parser.add_argument("--browser-only", action="store_true")
args = parser.parse_args()
repo = args.unciv.resolve()
suite = repo / "web/validation/teavm-blockers"
if not (repo/"web/build.gradle.kts").is_file():
    sys.exit("Select an Unciv web checkout")
if not suite.exists():
    shutil.copytree(skill/"assets/teavm-blockers", suite)
build = suite/"build"
refs = {k: subprocess.check_output(["git","-C",p,"rev-parse","HEAD"],text=True).strip()
        for k,p in {"stock":args.stock.resolve(),"fork":fork}.items()}
if not args.browser_only:
    if not args.gradle:
        sys.exit("Supply --gradle")
    subprocess.run([args.gradle,"-Pweb",":web:classes"],cwd=repo,check=True)
    run = subprocess.run([sys.executable,suite/"run.py","--stock",args.stock.resolve(),
                          "--fork",fork,"--gradle",args.gradle],cwd=repo,text=True,
                         stdout=subprocess.PIPE)
    print(run.stdout)
    actual = {tuple(line.split()[:2]) for line in run.stdout.splitlines()
              if len(line.split()) >= 3 and line.split()[2] in {"PASS","FAIL","MISSING"}}
    expected = {(t,n) for t in ("jvm","stock","fork")
                for n in [f"{i:02}" for i in range(1,45 if t=="jvm" else 48)]+["12b","13b"]}
    if actual != expected or run.returncode not in (0,1):
        sys.exit("Incomplete matrix. Inspect Gradle logs before reporting.")
for t,sha in refs.items():
    if (build/t/"revision").read_text().strip()!=sha:
        sys.exit("Rebuild the matrix for the current revisions")
subprocess.run(["node",suite/"browser.cjs"],cwd=repo,check=True)
report = suite/"README.md"
text = report.read_text(encoding="utf8")
for t,sha in refs.items():
    row = next(line for line in text.splitlines() if line.startswith("| "+t.title()+" |"))
    old = row.split("[")[1].split("]")[0]
    text = text.replace(row,row.replace(old,sha))
report.write_text(text,encoding="utf8")
subprocess.run([sys.executable,suite/"snapshot.py"],cwd=repo,check=True)
data = json.loads((suite/"results.json").read_text())
print(data["browser"],data["revisions"],report)
