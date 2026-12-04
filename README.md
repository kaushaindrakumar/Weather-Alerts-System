# Weather Alerts System — Emergency Response API Demo

A Java 21 / Spring Boot 3.2 learning project demonstrating REST endpoints, Spring Data JPA queries and grouping of example emergency-response records. The current implementation does not fetch live weather forecasts or send alerts.

## Run locally

Requires JDK 21. Use the included Maven wrapper.

```bash
./mvnw spring-boot:run
./mvnw test
```

On Windows use `mvnw.cmd` instead. Default local port: 8080. The in-memory H2 database is populated with example records on startup.

## Architecture

HTTP controller → Spring Data JPA repository → H2 database. Business logic currently lives in the controller; extracting a service layer is planned.

## API reference

| Method | Route | Purpose |
| --- | --- | --- |
| GET | /apiPerson/person | List example people |
| GET | /apiPerson/communityEmail/city/{city} | Emails by city |
| GET | /apiPerson/personInfo?firstName=John&lastName=Doe | Person lookup |
| GET | /apiPerson/firestation?stationNumber=1 | Households by station |
| GET | /apiPerson/fire?address=123%20Main%20St | Address lookup |
| GET | /apiPerson/phoneAlert?stationNumber=1 | Phone numbers by station |
| GET | /apiPerson/childAlert?address=123%20Main%20St | Example minors by address |
| GET | /apiPerson/flood | People grouped by station |

## Safety and limitations

Local educational demonstration only. Do not use real personal or health data, deploy publicly, or rely on this application for emergency response. Current endpoints lack authentication and authorization and may return sensitive fields. The seed data must be synthetic. No production security, availability or performance guarantees are made.

## Tests and next steps

The existing test is a Spring context-load smoke test. Planned work: DTOs, validation, service layer, authentication and authorization, restricted data projections, repository and API tests, pagination and dependency updates. CI is intended to run the Maven test suite; passing CI is not evidence of complete coverage.
