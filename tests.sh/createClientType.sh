#!/bin/sh

curl -X POST \
	localhost:8080/api/clientType/create \
	-H "Content-Type: application/json" \
	-d '{
		"description": "NuevoTIPO"
	}'
