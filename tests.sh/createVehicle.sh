#!/bin/sh

curl -X POST \
	localhost:8080/api/vehicles/create \
	-H "Content-Type: application/json" \
	-d '{ "model": "Lamborghini", "year": 2010, "available": true, "vehicleTypeDescription": "Carro Compacto" }'
