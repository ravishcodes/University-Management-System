#!/usr/bin/env bash
set -euo pipefail

if [ ! -f out/Splash.class ]; then
  ./build.sh
fi

MAIN_CLASS="${1:-Splash}"
echo "Starting ${MAIN_CLASS}..."
java -cp "out:lib/*:resources" "${MAIN_CLASS}"
