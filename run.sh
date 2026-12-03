#!/usr/bin/env bash
set -eu
ROOT="$(CDPATH= cd -- "$(dirname -- "$0")" && pwd)"
cd "$ROOT"
if ! command -v javac >/dev/null 2>&1 || ! command -v java >/dev/null 2>&1; then
  echo "Nie znaleziono JDK. Zainstaluj JDK 8 lub nowsze (java i javac w PATH)." >&2
  exit 1
fi
mkdir -p build/src build/classes
# Work around a Swing API typo in the checked-in demo source while compiling a build copy.
sed 's/startMenu\.moveToFront();/desktop.moveToFront(startMenu);/' NovaraOS.java > build/src/NovaraOS.java
if grep -q 'startMenu\.moveToFront();' build/src/NovaraOS.java; then
  echo "Nie udało się przygotować źródła Java." >&2
  exit 1
fi
javac -encoding UTF-8 -d build/classes build/src/NovaraOS.java
exec java -cp build/classes NovaraOS
