#!/bin/sh

curl -X POST \
	localhost:8080/api/vehicleType/create \
	-H "Content-Type: application/json" \
	-d '{
		"description": "Deportivo",
		"price": 50
	}'
