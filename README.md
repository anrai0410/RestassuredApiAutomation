# Rest Assured API Automation

A starter API automation framework using Java, Maven, Rest Assured, and TestNG. The sample tests target [ReqRes](https://reqres.in/).

## Prerequisites

- Java 17 or newer
- Maven 3.8 or newer

## Run the tests

```bash
mvn test
```

By default, the framework uses `https://reqres.in` and the public ReqRes demo API key `reqres-free-v1`. You can override these settings with environment variables:

```bash
API_BASE_URL=https://reqres.in REQRES_API_KEY=reqres-free-v1 mvn test
```

`API_BASE_URL` should be the API host, without a resource path such as `/api/users`. Keep API keys out of source control; provide your own key through `REQRES_API_KEY` if needed.

## Project layout

```text
src/test/java/com/example/api/
├── config/ApiConfig.java
├── tests/BaseApiTest.java
└── tests/UserApiTest.java
```

`ApiConfig` centralizes environment-specific settings. `BaseApiTest` provides a shared request specification, and `UserApiTest` contains sample user read, list, and create tests.
