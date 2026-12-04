# Weather Alerts System — Emergency Response API Demo

Educational Java 21 / Spring Boot backend that reports aggregate station population counts from synthetic in-memory records. It does not fetch weather forecasts, dispatch emergency services, or send notifications.

## Attribution and licensing

This repository is a fork of [SCMLuke/Weather-Alerts-System](https://github.com/SCMLuke/Weather-Alerts-System). The upstream project is not an original implementation by this fork's owner. The improvement branch contains AI-assisted refactoring for learning purposes. Neither repository exposes a confirmed license in GitHub's repository metadata; no new license is asserted. Confirm upstream permission before reuse or distribution beyond GitHub's applicable fork permissions.

## Architecture

```mermaid
flowchart LR
  A[Authenticated client] --> B[Spring Security]
  B --> C[REST controller]
  C --> D[Station service]
  D --> E[JPA repository]
  E --> F[(H2 database)]
```

The repository computes aggregates in the database; the API returns a typed StationSummary DTO rather than resident entities. Individual names, addresses, emails, phone numbers and medical data are not returned by the new API.

## Local setup

Requires JDK 21. Set a strong local demo password before running:

```bash
export ALERTS_VIEWER_PASSWORD='replace-with-your-own-local-password'
./mvnw spring-boot:run
```

On Windows PowerShell, use `$env:ALERTS_VIEWER_PASSWORD` and `./mvnw.cmd`. Without a supplied password the application generates an undisclosed credential, so there is no usable default login.

```bash
curl -u viewer http://localhost:8080/api/v1/stations
curl -u viewer http://localhost:8080/api/v1/stations/1
```

curl prompts for the password. Example response for station 1:

```json
{"stationNumber":1,"residents":2,"adults":1,"children":1}
```

## API contract

| Method | Route | Result |
| --- | --- | --- |
| GET | /api/v1/stations | Ordered array of station aggregates |
| GET | /api/v1/stations/{stationNumber} | Single station aggregate |

Authentication required: HTTP Basic, viewer role. Invalid station identifiers return 400, unknown stations 404, and invalid or missing credentials 401. Other routes are denied. Legacy /apiPerson endpoints were intentionally removed: this is a breaking API change to reduce exposure of sensitive records.

## Testing

```bash
./mvnw verify
```

MockMvc integration tests cover credentials, aggregate values, invalid inputs, missing stations and denial of legacy routes. GitHub Actions uses the runner-installed Maven with Java 21, dependency caching and bounded retries for recognized transient transfer failures. This avoids the wrapper distribution download in CI. A previous CI run failed before testing due to HTTP 429; the updated workflow's result must be checked separately. Maven and Docker have not been executed locally during this stabilization. Dependency advisory coverage is unverified; the current Spring Boot version must not be considered security-cleared.

## Docker

```bash
docker build -t station-alerts .
docker run --rm -p 127.0.0.1:8080:8080 -e ALERTS_VIEWER_PASSWORD station-alerts
```

The image uses a multi-stage build and a non-root runtime user. Set ALERTS_VIEWER_PASSWORD in your shell first. Container execution still needs verification.

## Boundaries and future work

This is a local learning demonstration, not a production system. Use only synthetic data. HTTP Basic is appropriate for local demonstration; real deployments require TLS, managed identities, secret rotation, audit logging and a privacy review, including small-group aggregate disclosure. H2 is ephemeral. A dependency security scan, current supported Spring Boot upgrade, load testing, database migration and operational monitoring are outstanding.
