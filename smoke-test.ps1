$ErrorActionPreference = "Stop"

$root = Split-Path -Parent $MyInvocation.MyCommand.Path
$src = Join-Path $root "src\main\java"
$test = Join-Path $root "src\test\java"
$out = Join-Path $root "out"
$driver = Join-Path $root "lib\h2.jar"

if (-not (Test-Path $driver)) {
    Write-Host "Missing JDBC driver: $driver"
    exit 1
}

New-Item -ItemType Directory -Force -Path $out | Out-Null
$sources = @()
$sources += Get-ChildItem -Path $src -Recurse -Filter *.java | ForEach-Object { $_.FullName }
$sources += Get-ChildItem -Path $test -Recurse -Filter *.java | ForEach-Object { $_.FullName }
javac -d $out $sources
java -cp "$out;$driver" library.SmokeTest
