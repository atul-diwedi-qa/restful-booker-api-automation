# Restful-Booker API Automation

REST API test automation framework built with **Java, RestAssured, TestNG and Maven**, running against the public [Restful-Booker](https://restful-booker.herokuapp.com) practice API.

## What it covers
- `GET /booking`: checks the API returns a list of booking ids with status 200
- `POST /booking`: creates a booking and validates the returned booking id and saved details (name, price, check-in date)

More tests (get, update and delete a booking) are planned.

## Tech stack
- Java 17+
- RestAssured 5.5.0
- TestNG 7.10.2
- Maven

## Project structure
```
src/test/java/com/atul/api/
├── base/         BaseTest.java           Shared setup (base URL)
├── endpoints/    Endpoints.java          API paths in one place
├── payloads/     BookingPayload.java     Request body builders
├── validators/   ResponseValidator.java  Reusable response checks
└── tests/        BookingTests.java       Test cases
```

## How to run
```bash
git clone https://github.com/atul-diwedi-qa/restful-booker-api-automation.git
cd restful-booker-api-automation
mvn test
```
Requires Java 17 or higher and Maven installed.

## Notes
- All test data is made up, and the API is a public practice service.
- Test reports are generated in `target/surefire-reports/`.

## Author
Atul Diwedi · [LinkedIn](https://www.linkedin.com/in/atul-diwedi01aaap20) · atul1212kr@gmail.com
