Prerequisites: Java 21 installed and available on PATH.

Compile (PowerShell):

```powershell
$files = Get-ChildItem -Recurse -Filter *.java -Path .\src | ForEach-Object {$_.FullName}
javac -d out @($files)
```

Run:

```powershell
java -cp out edu.ccrm.cli.Main
```

Enabling assertions (for invariant checks):

```powershell
java -ea -cp out edu.ccrm.cli.Main
```

Test data is in `test-data` for import commands in the CLI. Use the Import Data option to load `test-data/students.csv`.
