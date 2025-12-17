#!/bin/bash

docker rm -f country-postgres 2>/dev/null

docker run -d \
  --name country-postgres \
  -e POSTGRES_DB=country \
  -e POSTGRES_USER=postgres \
  -e POSTGRES_PASSWORD=secret \
  -p 5438:5432 \
  postgres:16

sleep 3

docker exec country-postgres psql -U postgres -d country -c "CREATE SCHEMA IF NOT EXISTS country;"