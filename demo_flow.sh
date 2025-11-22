#!/bin/bash

# Base URL (Gateway)
BASE_URL="http://localhost:8080"

echo "--- 1. Registering a new user ---"
curl -s -X POST $BASE_URL/auth/register \
     -H "Content-Type: application/json" \
     -d '{"username": "demo_user", "password": "password123"}'
echo -e "\n"

echo "--- 2. Logging in to get JWT Token ---"
TOKEN=$(curl -s -X POST $BASE_URL/auth/token \
     -H "Content-Type: application/json" \
     -d '{"username": "demo_user", "password": "password123"}')

echo "Token received: $TOKEN"
echo -e "\n"

if [ -z "$TOKEN" ]; then
    echo "Error: Failed to get token. Is the Auth Service running?"
    exit 1
fi

echo "--- 3. Accessing Protected Project Service (via Gateway) ---"
echo "Requesting projects with Authorization header..."
curl -s -X GET $BASE_URL/api/projects \
     -H "Authorization: Bearer $TOKEN" | python3 -m json.tool

echo -e "\n"
echo "--- Demo Complete ---"
