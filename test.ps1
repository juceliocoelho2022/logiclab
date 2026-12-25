$ErrorActionPreference = 'Stop'
Set-Location $PSScriptRoot
mvn -Pstatic-analysis clean verify
if ($LASTEXITCODE -ne 0) { exit $LASTEXITCODE }
python -m unittest discover -s python -v
if ($LASTEXITCODE -ne 0) { exit $LASTEXITCODE }
python python/contract_check.py
exit $LASTEXITCODE
