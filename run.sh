#!/usr/bin/env bash
set -euo pipefail

ROOT="$(cd "$(dirname "$0")" && pwd)"
SRC="$ROOT/src/main/java"
OUT="$ROOT/out"
DRIVER="$ROOT/lib/h2.jar"

if [ ! -f "$DRIVER" ]; then
  echo "Missing JDBC driver: $DRIVER"
  echo "Download h2.jar from https://h2database.com and place it in the lib folder."
  exit 1
fi

mkdir -p "$OUT"
javac -d "$OUT" $(find "$SRC" -name '*.java')
java -cp "$OUT:$DRIVER" library.LibraryApp
