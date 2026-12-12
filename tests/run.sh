#!/usr/bin/env bash
set -euo pipefail
cd "$(dirname "$0")/.."
tmp=$(mktemp -d); trap 'rm -rf "$tmp"' EXIT
javac -d "$tmp" app/src/main/java/pe/cinecam/pro/ZoomMath.java tests/ZoomMathTest.java
java -cp "$tmp" pe.cinecam.pro.ZoomMathTest
