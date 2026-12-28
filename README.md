# JSONPlaceholder MVC – Kotlin

A small Spring Boot MVC application using Gradle Kotlin DSL. It exposes one endpoint and calls the public JSONPlaceholder API.

## Generate with Spring Initializr

The project settings correspond to:

- Project: Gradle - Kotlin
- Language: Kotlin
- Spring Boot: 4.0.6
- Group: `com.example`
- Artifact: `jsonplaceholder-mvc-kotlin`
- Packaging: Jar
- Java: 17
- Dependencies: Spring Web

The generated project is then extended with the Kotlin/Jackson dependencies and application classes included here.

## Run

Requires JDK 17 or later and Gradle (or use the Gradle wrapper if you add one):

```bash
gradle bootRun
```

## Try the endpoint

```bash
curl http://localhost:8080/api/posts/1
```

The controller calls `PostService`, which delegates to `JsonPlaceholderClient`. The client makes an HTTP GET request to:

```text
https://jsonplaceholder.typicode.com/posts/1
```

Example response:

```json
{
  "userId": 1,
  "id": 1,
  "title": "sunt aut facere repellat provident occaecati excepturi optio reprehenderit",
  "body": "quia et suscipit..."
}
```

## Request flow

`GET /api/posts/{id}` → `PostController` → `PostService` → `JsonPlaceholderClient` → JSONPlaceholder

This is Spring MVC (servlet-based), not WebFlux. `RestClient` is Spring's synchronous HTTP client.


## Build and run with Docker

Build the image locally:

```bash
docker build -t jsonplaceholder-mvc-kotlin .
```

Run it:

```bash
docker run --rm -p 8080:8080 jsonplaceholder-mvc-kotlin
```

Then call `http://localhost:8080/api/posts/1`.

## Publish to GitHub Container Registry (GHCR)

The workflow at `.github/workflows/publish-image.yml` builds and publishes the image to GHCR when you push to `main`, push a version tag such as `v1.0.0`, or run the workflow manually.

It uses the automatically provided `GITHUB_TOKEN`; no personal access token or extra repository secret is required. The workflow grants that token `packages: write`.

Published image name:

```text
ghcr.io/<lowercase-owner>/<lowercase-repository>
```

On pushes to `main`, the workflow publishes `:latest` and a commit-SHA tag. On version-tag pushes, it also publishes the version tag.

To pull and run the published image:

```bash
docker pull ghcr.io/<lowercase-owner>/<lowercase-repository>:latest
docker run --rm -p 8080:8080 ghcr.io/<lowercase-owner>/<lowercase-repository>:latest
```

Replace the owner and repository placeholders with your GitHub account or organisation and repository names. The first published package may be private by default; change its visibility in the package settings if you want others to pull it without authentication.
# jsonplaceholder-mvc-kotlin-
# jsonplaceholder-mvc-kotlin-
