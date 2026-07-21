#!/usr/bin/env bash
set -euo pipefail
cd "$(dirname "$0")"

echo "==> Installing dependencies and compiling..."
sh mvnw -q -DskipTests package

echo ""
echo "==> Setup complete."
echo "    Start the app:  java -jar target/inventory-0.1.0.jar"
echo "    Then open:       http://localhost:8080"
