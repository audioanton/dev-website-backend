# run postgres locally (without docker compose):
docker run -d --name postgres-db -p "5433:5432" -e POSTGRES_USER=test -e POSTGRES_PASSWORD=<password> -e POSTGRES_DB=dev-website-db postgres:alpine

# test and build backend locally:
export BREVO_API_KEY=<api-key>
docker build --secret "id=BREVO_API_KEY" -t audioanton/dev-website-backend .
docker build --secret "id=BREVO_API_KEY" -t <docker-user>/<dockerhub-repo> .
# optional flags:
--progress=plain --no-cache

# run postgres in running container:
docker exec -it <container-name-or-id> <db-name> -U <username>
docker exec -it postgres-db psql dev-website-db -U test

# show all tables in psql:
\dt;
