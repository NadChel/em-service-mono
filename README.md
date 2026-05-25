# EM Services Mono

A demo project managing users and cards.

*It's a monolithic implementation of the project. For a microservice implementation, please visit [em-services](https://github.com/NadChel/em-services).*

## Getting started

1. Clone. Be sure Git is installed.
```shell
git clone https://github.com/NadChel/em-service-mono
```
2. Navigate to the project root.
```shell
cd em-service-mono
```
3. Run `docker-compose.yml`. Docker Engine should be running (on Windows, you can open Docker Desktop).
```shell
docker-compose up
```
4. Once the service is up, open its UI page and visit the endpoints. By default, UI is exposed at `localhost:8080/swagger-ui.html`.

## Notes

* All business endpoints, except `/login`, require authentication. Once you've successfully logged in and got a JWT string, click the `Authorize` button in a service's UI and paste it in the `Value` field.
* `*/admin/**` endpoints require ADMIN privileges.
* The root admin, if absent, is created automatically on start-up (admin:admin by default). It's the only user that exists in the database on the first run.
* If you want to run it in your IDE (not with `docker-compose`), be sure to include an `.env` file in the root. The file must specify `APP_ENCRYPTION_PASSWORD` and `APP_ENCRYPTION_SALT` (hexadecimal strings). `.env` is purposefully excluded from Git.
