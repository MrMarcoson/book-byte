# book-byte

## Components
 - bookbyte-server - SpringBoot Java 17 backend server, used as auth resource server with Keycloak
 - bookbyte-client - React JavaScript frontend client
 - keycloak - OAuth2 Security provider, used for authentication and authorisation

## Starting up project
Book-Byte is fully containerized and is intented to be used by Docker. To start project, type in console:
> docker-compose up --build

![docker_container](./img/docker_container.png "Docker Container")

## Application workflow
![workflow](./img/workflow.png "Workflow")

## Application Resources

### Book-Byte Client
[http://localhost:3000](http://localhost:3000)

### H2 Database
[http://localhost:8081/h2-console](http://localhost:8081/h2-console)
    
    username: sa
    password:
    url: jdbc:h2:mem:mydb
    driverClassName: org.h2.Driver

### Swagger UI documentation
[http://localhost:8081/swagger-ui/index.html](http://localhost:8081/swagger-ui/index.html)

### Api documentation
[http://localhost:8081/v3/api-docs](http://localhost:8081/v3/api-docs)

## Auth workflow

1. [Register](http://localhost:8080/realms/book-byte/protocol/openid-connect/auth?client_id=account-console&redirect_uri=http%3A%2F%2Flocalhost%3A8080%2Frealms%2Fbook-byte%2Faccount%2F%23%2F&state=da1250ff-64c9-4a48-84d4-1415cbd220a6&response_mode=fragment&response_type=code&scope=openid&nonce=f6858b9b-910a-4b2e-b0f2-bf8d40d2cd70&code_challenge=f9HBAI-HEtAKrkUz6x7Al8DgEtR-VTOGbXC8uGsz_iY&code_challenge_method=S256
   ) user to Keycloak. By default new user has role *user*.
2. Get token from Keycloak. 

Request:
 
    curl --location 'http://localhost:8080/realms/book-byte/protocol/openid-connect/token' \
    --header 'Content-Type: application/x-www-form-urlencoded' \
    --data-urlencode 'grant_type=password' \
    --data-urlencode 'client_id=bookbyte-server' \
    --data-urlencode 'username=admin' \
    --data-urlencode 'password=admin'

Response:

    {
        "access_token": "eyJhbGciOiJSUzI1NiIsInR5cCIgOiAiSldUIiwia2lkIiA6ICJoWFZ0bFlqOTlhTGEwMmF3VjhLdmpRcmx1Y1ZZSVktc0dTeVJmSEF4Sl9RIn0.eyJleHAiOjE3MDU5NTc5NTcsImlhdCI6MTcwNTk1NzY1NywianRpIjoiNjkyNjY0ODgtZmU3NC00OTUyLTkzODktNWU4ZTJlOWY5ZWExIiwiaXNzIjoiaHR0cDovL2xvY2FsaG9zdDo4MDgwL3JlYWxtcy9ib29rLWJ5dGUiLCJhdWQiOiJhY2NvdW50Iiwic3ViIjoiMjc2MjlhMDctYjlmMC00MDViLWJjZTUtMTgzZmUyODY2NWU4IiwidHlwIjoiQmVhcmVyIiwiYXpwIjoiYm9va2J5dGUtc2VydmVyIiwic2Vzc2lvbl9zdGF0ZSI6IjEyODU0ZDQ2LWRiOGEtNDU5OS04MzhlLWVhMzQ1ODQyMzE2YyIsImFjciI6IjEiLCJhbGxvd2VkLW9yaWdpbnMiOlsiKiJdLCJyZWFsbV9hY2Nlc3MiOnsicm9sZXMiOlsiZGVmYXVsdC1yb2xlcy1ib29rLWJ5dGUiLCJvZmZsaW5lX2FjY2VzcyIsImFkbWluIiwidW1hX2F1dGhvcml6YXRpb24iLCJ1c2VyIl19LCJyZXNvdXJjZV9hY2Nlc3MiOnsiYm9va2J5dGUtc2VydmVyIjp7InJvbGVzIjpbImFkbWluIiwidXNlciJdfSwiYWNjb3VudCI6eyJyb2xlcyI6WyJtYW5hZ2UtYWNjb3VudCIsIm1hbmFnZS1hY2NvdW50LWxpbmtzIiwidmlldy1wcm9maWxlIl19fSwic2NvcGUiOiJlbWFpbCBwcm9maWxlIiwic2lkIjoiMTI4NTRkNDYtZGI4YS00NTk5LTgzOGUtZWEzNDU4NDIzMTZjIiwiZW1haWxfdmVyaWZpZWQiOmZhbHNlLCJuYW1lIjoiYWRtaW4gYWRtaW4iLCJwcmVmZXJyZWRfdXNlcm5hbWUiOiJhZG1pbiIsImdpdmVuX25hbWUiOiJhZG1pbiIsImZhbWlseV9uYW1lIjoiYWRtaW4iLCJlbWFpbCI6ImFkbWluQGdtYWlsLmNvbSJ9.cBzu-quh6jnXGMxze-YmxY1qZElO-wx-2y1Eu8SppPNdcDYT9kXrjFIg4S_joXULYTubTyvcudXxj4jdiWNBaP6Ahd6Nwgp6BmYBzefDgpvCMKTeuBc76rUuHtr9NLKwC8TVrOEIHQwYGsokQWYlqI0zW-ZudxEX0WSVVo9swqrz1_pwEJm-f2mSLhgkIrkdju9EphcgXiNvbLKVbP25DMMfqIuSm0d0I7FreLdDwqAWQcibHuZDyZ75-WkWBwhbQEp5vni-UR2Sk9V2xsMFXY6BOj8SU5oldh6Z8vICJtA-B9wLW0V_mbp1UZVSY5xjm-ZdIqxYSyzm3QgQFY3bhA",
        "expires_in": 300,
        "refresh_expires_in": 1800,
        "refresh_token": "eyJhbGciOiJIUzI1NiIsInR5cCIgOiAiSldUIiwia2lkIiA6ICJlZDNkMjVhYS05ODVjLTQwNzMtYTgwMy0zMzYwMzFiOTlhNTUifQ.eyJleHAiOjE3MDU5NTk0NTcsImlhdCI6MTcwNTk1NzY1NywianRpIjoiNjRhYzMxZjktZDAyOC00NzExLTlhMDctNWQ0OGMwZjNjMTE4IiwiaXNzIjoiaHR0cDovL2xvY2FsaG9zdDo4MDgwL3JlYWxtcy9ib29rLWJ5dGUiLCJhdWQiOiJodHRwOi8vbG9jYWxob3N0OjgwODAvcmVhbG1zL2Jvb2stYnl0ZSIsInN1YiI6IjI3NjI5YTA3LWI5ZjAtNDA1Yi1iY2U1LTE4M2ZlMjg2NjVlOCIsInR5cCI6IlJlZnJlc2giLCJhenAiOiJib29rYnl0ZS1zZXJ2ZXIiLCJzZXNzaW9uX3N0YXRlIjoiMTI4NTRkNDYtZGI4YS00NTk5LTgzOGUtZWEzNDU4NDIzMTZjIiwic2NvcGUiOiJlbWFpbCBwcm9maWxlIiwic2lkIjoiMTI4NTRkNDYtZGI4YS00NTk5LTgzOGUtZWEzNDU4NDIzMTZjIn0.kZtR2iozI-Uf7PImp7uxmYD8_6cGwYUNTJdIpBL4x6I",
        "token_type": "Bearer",
        "not-before-policy": 0,
        "session_state": "12854d46-db8a-4599-838e-ea345842316c",
        "scope": "email profile"
    }

2. Copy access_token.

3. Make request to server.

Request:

    curl --location 'http://localhost:8081/api/v1/books' \
    --header 'Authorization: Bearer eyJhbGciOiJSUzI1NiIsInR5cCIgOiAiSldUIiwia2lkIiA6ICJoWFZ0bFlqOTlhTGEwMmF3VjhLdmpRcmx1Y1ZZSVktc0dTeVJmSEF4Sl9RIn0.eyJleHAiOjE3MDU5NTc5NTcsImlhdCI6MTcwNTk1NzY1NywianRpIjoiNjkyNjY0ODgtZmU3NC00OTUyLTkzODktNWU4ZTJlOWY5ZWExIiwiaXNzIjoiaHR0cDovL2xvY2FsaG9zdDo4MDgwL3JlYWxtcy9ib29rLWJ5dGUiLCJhdWQiOiJhY2NvdW50Iiwic3ViIjoiMjc2MjlhMDctYjlmMC00MDViLWJjZTUtMTgzZmUyODY2NWU4IiwidHlwIjoiQmVhcmVyIiwiYXpwIjoiYm9va2J5dGUtc2VydmVyIiwic2Vzc2lvbl9zdGF0ZSI6IjEyODU0ZDQ2LWRiOGEtNDU5OS04MzhlLWVhMzQ1ODQyMzE2YyIsImFjciI6IjEiLCJhbGxvd2VkLW9yaWdpbnMiOlsiKiJdLCJyZWFsbV9hY2Nlc3MiOnsicm9sZXMiOlsiZGVmYXVsdC1yb2xlcy1ib29rLWJ5dGUiLCJvZmZsaW5lX2FjY2VzcyIsImFkbWluIiwidW1hX2F1dGhvcml6YXRpb24iLCJ1c2VyIl19LCJyZXNvdXJjZV9hY2Nlc3MiOnsiYm9va2J5dGUtc2VydmVyIjp7InJvbGVzIjpbImFkbWluIiwidXNlciJdfSwiYWNjb3VudCI6eyJyb2xlcyI6WyJtYW5hZ2UtYWNjb3VudCIsIm1hbmFnZS1hY2NvdW50LWxpbmtzIiwidmlldy1wcm9maWxlIl19fSwic2NvcGUiOiJlbWFpbCBwcm9maWxlIiwic2lkIjoiMTI4NTRkNDYtZGI4YS00NTk5LTgzOGUtZWEzNDU4NDIzMTZjIiwiZW1haWxfdmVyaWZpZWQiOmZhbHNlLCJuYW1lIjoiYWRtaW4gYWRtaW4iLCJwcmVmZXJyZWRfdXNlcm5hbWUiOiJhZG1pbiIsImdpdmVuX25hbWUiOiJhZG1pbiIsImZhbWlseV9uYW1lIjoiYWRtaW4iLCJlbWFpbCI6ImFkbWluQGdtYWlsLmNvbSJ9.cBzu-quh6jnXGMxze-YmxY1qZElO-wx-2y1Eu8SppPNdcDYT9kXrjFIg4S_joXULYTubTyvcudXxj4jdiWNBaP6Ahd6Nwgp6BmYBzefDgpvCMKTeuBc76rUuHtr9NLKwC8TVrOEIHQwYGsokQWYlqI0zW-ZudxEX0WSVVo9swqrz1_pwEJm-f2mSLhgkIrkdju9EphcgXiNvbLKVbP25DMMfqIuSm0d0I7FreLdDwqAWQcibHuZDyZ75-WkWBwhbQEp5vni-UR2Sk9V2xsMFXY6BOj8SU5oldh6Z8vICJtA-B9wLW0V_mbp1UZVSY5xjm-ZdIqxYSyzm3QgQFY3bhA'
