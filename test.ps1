$ErrorActionPreference = 'Stop'
Set-Location $PSScriptRoot
New-Item -ItemType Directory -Force target/test-classes | Out-Null
$src = Get-ChildItem src -Recurse -Filter *.java | ForEach-Object FullName
javac -encoding UTF-8 -d target/test-classes $src
if ($LASTEXITCODE -ne 0) { exit $LASTEXITCODE }
java -cp target/test-classes br.com.logiclab.EngineCheck
if ($LASTEXITCODE -ne 0) { exit $LASTEXITCODE }
python -m unittest discover -s python -v
if ($LASTEXITCODE -ne 0) { exit $LASTEXITCODE }
python python/contract_check.py target/test-classes
exit $LASTEXITCODE
