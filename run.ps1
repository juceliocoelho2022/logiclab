$ErrorActionPreference = 'Stop'
Set-Location $PSScriptRoot
New-Item -ItemType Directory -Force target/classes | Out-Null
$src = Get-ChildItem src/main/java -Recurse -Filter *.java | ForEach-Object FullName
javac -encoding UTF-8 -d target/classes $src
if ($LASTEXITCODE -ne 0) { exit $LASTEXITCODE }
java -cp target/classes br.com.logiclab.Main
