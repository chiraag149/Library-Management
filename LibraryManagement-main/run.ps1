$ErrorActionPreference = "Stop"

$root = Split-Path -Parent $MyInvocation.MyCommand.Path
$src = Join-Path $root "src\main\java"
$out = Join-Path $root "out"
$lib = Join-Path $root "lib"
$driver = Join-Path $lib "h2.jar"

if (-not (Test-Path $driver)) {
    Write-Host "Missing JDBC driver: $driver"
    Write-Host "Download h2.jar from https://h2database.com and place it in the lib folder."
    exit 1
}

New-Item -ItemType Directory -Force -Path $out | Out-Null
$sources = Get-ChildItem -Path $src -Recurse -Filter *.java | ForEach-Object { $_.FullName }
javac -d $out $sources
java -cp "$out;$driver" library.LibraryApp
