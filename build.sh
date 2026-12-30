#!/usr/bin/env bash
set -euo pipefail

mkdir -p out
echo "Compiling University Management System..."
javac -Xlint:all -cp "lib/*" -d out src/*.java
echo "Build succeeded. Output written to out/"
