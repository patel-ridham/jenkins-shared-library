#!/bin/bash
URL=$1
MAX_RETRIES=${2:-5}

for i in $(seq 1 $MAX_RETRIES); do
    STATUS=$(curl -s -o /dev/null -w "%{http_code}" "$URL")
    if [ "$STATUS" = "200" ]; then
        echo "✅ Health check passed on attempt $i"
        exit 0
    fi
    echo "⏳ Attempt $i/$MAX_RETRIES - got status $STATUS"
    sleep 10
done

echo "❌ Health check failed after $MAX_RETRIES attempts"
exit 1
