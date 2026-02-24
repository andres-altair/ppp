#!/bin/sh
# entrypoint.sh

export SPRING_DATASOURCE_URL=$(cat /run/secrets/pg_url)
export SPRING_DATASOURCE_USERNAME=$(cat /run/secrets/pg_user)
export SPRING_DATASOURCE_PASSWORD=$(cat /run/secrets/pg_password)
export SPRING_JPA_HIBERNATE_DDL_AUTO=update
export APP_MESSAGE=$(cat /run/secrets/app_message)

until pg_isready -h postgres -p 5432; do
  echo "Esperando a que PostgreSQL esté listo..."
  sleep 2
done

exec java -jar /app/app.jar