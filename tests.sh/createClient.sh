#!/bin/sh

curl -X POST \
	localhost:8080/api/clients/create \
	-H "Content-Type: application/json" \
	-d '{
		"name": "Jose",
		"lastName": "Bautista",
		"joinDate": "2025-08-01",
		"clientType": 1
	}'
