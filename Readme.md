# Contact Form Backend Api
A simple backend to handle a contact form submission from a web page. ********The frontend takes a request, sends an email containing the form data to a configured email and persists the form data to a database. If the user opted to subscribe, their email will be saved to a separate subscriber table.

## Step-by-step local setup:
requires [docker desktop](https://docs.docker.com/get-started/introduction/get-docker-desktop/) installed and running.
- set up a free account at brevo.com and [generate an api key](https://help.brevo.com/hc/en-us/articles/209467485-Create-and-manage-your-API-keys)
- clone this project
- in project root folder, create a .env file with the following variables:
```
BREVO_API_KEY=<your-brevo-api-key>
EMAIL_SENDER=<your-email> # make sure this matches your brevo account email
POSTGRES_URL=<your-database-url:database-port> # not required for local testing/developing but required in live deploy
POSTGRES_DB=<your-database-name>
POSTGRES_USER=<database-username>
POSTGRES_PASSWORD=<database-password>
FRONTEND_ORIGIN_URL=<url-to-your-frontend> # for example "http://localhost:3000"
```
- in root folder:
```
mkdir .secrets
touch .secrets/BREVO_API_KEY.secret
touch .secrets/EMAIL_SENDER.secret
```
- add <your-brevo-api-key> to .secrets/BREVO_API_KEY.secret
- add <your-email>to .secrets/EMAIL_SENDER.secret
- run postgres container and backend java containers with `docker compose up -d` or `docker compose up --watch` if you want the app to be rebuilt on changes.
- test your backend is running with [curl](https://everything.curl.dev/install/index.html):
```
curl --json \
'{ "name":"test", "email":"test@example.com", "message":"test message", "subscribed":true, "sandboxed":true }' \
localhost:8080/contact-form
```
- set up a frontend, or clone my [basic next.js-frontend](https://github.com/audioanton/dev-website-frontend)


## Languages and frameworks used:
- Java
- Spring boot framework
- Docker
- Postgressql database

## Deployment suggestions
My app is deployed at [render.com](https://render.com) using my docker hub repository image and a webhook.
But you can deploy to basically any cloud service, just make sure to enter the required environment variables when deploying.

## Notes on workflows
There are two github actions in .github/workflows folder, one to run tests and one to publish an image to docker hub. To run these 'as is' on your github account you need to add three repository secrets:
```
BREVO_API_KEY
DOCKER_PASSWORD # actually a docker token
DOCKER_USERNAME
```
along with the repository variable IMAGE_NAME which decides the name of your docker image to be published.



## Some helpful bash commands for building and running this api:

### use docker compose to run both backend and db locally:
```
docker compose up -d
```

### run postgres in running container:
```
docker exec -it <container-name-or-id> <database-name> -U <username>
```

### show all tables in psql:
`\dt;`

### test and build backend image locally:
```
export BREVO_API_KEY=<your-api-key>
export EMAIL_SENDER=<your-sender-email>
docker build --secret "id=BREVO_API_KEY" .
```

### run postgres only alpine container locally:
```
docker run -d --name postgres-db -p "5433:5432" -e POSTGRES_USER=<user-name> -e POSTGRES_PASSWORD=<your-password> -e POSTGRES_DB=<your-database-name> postgres:alpine
```


### libsql
```
docker run -d \
-p 8878:8080 \
-v $(pwd)/libsql_data:/data \
--name libsql-server \
ghcr.io/tursodatabase/libsql-server:latest \
--db-path /data/
```