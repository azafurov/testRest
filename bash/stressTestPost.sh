#!/bin/bash


BASE_URL="http://localhost:8080/api/v1/news"
ITERATIONS=500
for (( i = 0; i < ITERATIONS; i++ )); do
    echo "Testing request N $i"

    http_code=$(curl -s -o /dev/null -w "%{http_code}" \
        -X POST \
        -H "Content-Type: application/json" \
        -d "{\"head\": \"news N ${i}\", \"description\": \"news description N ${i}\"}" \
        "$BASE_URL")

    echo "Http code: ${http_code}"
done
echo "final"