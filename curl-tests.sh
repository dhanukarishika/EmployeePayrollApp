#!/usr/bin/env bash
# Quick manual test of every endpoint. Start the application first: mvn spring-boot:run
BASE="http://localhost:8080/employeepayrollservice"

echo "--- POST create"
curl -i -X POST "$BASE/create" -H "Content-Type: application/json" -d '{"name":"Asha","salary":50000}'

echo; echo "--- GET all"
curl -i "$BASE/get"

echo; echo "--- GET by id 1"
curl -i "$BASE/get/1"

echo; echo "--- PUT update id 1"
curl -i -X PUT "$BASE/update/1" -H "Content-Type: application/json" -d '{"name":"Asha Rao","salary":65000}'

echo; echo "--- INVALID input (expect 400)"
curl -i -X POST "$BASE/create" -H "Content-Type: application/json" -d '{"name":"","salary":-100}'

echo; echo "--- BROKEN JSON (expect 400)"
curl -i -X POST "$BASE/create" -H "Content-Type: application/json" -d '{ not json'

echo; echo "--- TEXT ID (expect 400)"
curl -i "$BASE/get/abc"

echo; echo "--- NONEXISTENT id (expect 404)"
curl -i "$BASE/get/99"
curl -i -X PUT "$BASE/update/99" -H "Content-Type: application/json" -d '{"name":"Asha Rao","salary":65000}'
curl -i -X DELETE "$BASE/delete/99"

echo; echo "--- DELETE id 1"
curl -i -X DELETE "$BASE/delete/1"

echo; echo "--- GET all (should be empty now)"
curl -i "$BASE/get"
