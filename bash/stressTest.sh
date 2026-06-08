#!/bin/bash

BASE_URL="http://localhost:8080"
ITERATIONS=500
for (( i = 0; i < ITERATIONS; i++ )); do
    echo "testing get all"
    curl --request GET -sL --url "$BASE_URL/api/v1/news" --output '/dev/null' -w "Http status %{http_code}"
    sleep 0.1
done

echo "final"