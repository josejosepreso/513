#!/bin/sh

curl -X POST \
	localhost:8080/api/bookings/create \
	-H "Content-Type: application/json" \
	-d '{
		"clientId": 2,
		"vehicleId": 2,
		"date": "2025-10-10",
		"days": 10
	}' \
	| jq
