# Flight Booking Selenium Java Automation Framework

A professional Selenium Java automation project for a complete flight-booking workflow. This project is designed for a QA profile with around 2 years of automation experience and around 3.9 years total QA experience.

The tests automate a realistic flight booking system that includes:

- Trip type radio buttons: one-way and round-trip
- Origin and destination dropdowns
- Departure and return calendar fields
- Passenger count and cabin class dropdowns
- Flight search and flight selection
- Passenger details form
- Seat preference and meal preference dropdowns
- Terms checkbox
- Booking confirmation validation
- Negative validation scenarios
- Page Object Model framework
- TestNG assertions and test organization
- Selenium waits and reusable utilities
- Screenshot capture on failure
- ExtentReports HTML report
- Cross-browser support through WebDriverManager
- Headless execution support

## Why this project is interview friendly

This is not a simple record-and-playback script. It shows practical automation engineering skills:

1. Framework design using Page Object Model.
2. Reusable driver management.
3. Centralized waits and configuration handling.
4. Clear positive and negative test scenarios.
5. End-to-end validation from flight search to booking confirmation.
6. Failure evidence using screenshots.
7. Reporting using ExtentReports.
8. Maven and TestNG based execution.

## Tech stack

- Java 17
- Selenium WebDriver 4
- TestNG
- Maven
- WebDriverManager
- ExtentReports
- HTML/CSS/JavaScript demo flight app included in test resources

## Project structure

```text
flight-booking-selenium-java
├── pom.xml
├── testng.xml
├── README.md
├── .gitignore
├── src
│   └── test
│       ├── java
│       │   └── com
│       │       └── flightbooking
│       │           ├── base
│       │           │   └── BaseTest.java
│       │           ├── constants
│       │           │   └── FrameworkConstants.java
│       │           ├── driver
│       │           │   └── DriverFactory.java
│       │           ├── listeners
│       │           │   └── TestListener.java
│       │           ├── pages
│       │           │   ├── BasePage.java
│       │           │   ├── BookingConfirmationPage.java
│       │           │   ├── FlightResultsPage.java
│       │           │   ├── FlightSearchPage.java
│       │           │   └── PassengerDetailsPage.java
│       │           ├── tests
│       │           │   ├── FlightBookingTest.java
│       │           │   └── FlightSearchValidationTest.java
│       │           └── utils
│       │               ├── ConfigReader.java
│       │               ├── DateUtils.java
│       │               ├── ExtentReportManager.java
│       │               └── ScreenshotUtils.java
│       └── resources
│           ├── app
│           │   └── index.html
│           └── config
│               └── config.properties
└── test-output
    ├── extent-report.html
    └── screenshots
```

## Prerequisites

Install:

- Java 17 or later
- Maven 3.8 or later
- Chrome, Firefox, or Edge browser

Check versions:

```bash
java -version
mvn -version
```

## How to run

Run all tests with default settings:

```bash
mvn clean test
```

Run in Chrome headless mode:

```bash
mvn clean test -Dbrowser=chrome -Dheadless=true
```

Run in Firefox:

```bash
mvn clean test -Dbrowser=firefox
```

Run in Edge:

```bash
mvn clean test -Dbrowser=edge
```

## Reports and screenshots

After execution, open:

```text
test-output/extent-report.html
```

Failure screenshots are saved here:

```text
test-output/screenshots
```

## Test scenarios covered

### Positive E2E scenario

`FlightBookingTest.shouldBookRoundTripFlightSuccessfully`

Validates:

- User selects round-trip radio button
- User selects From and To dropdowns
- User selects departure and return dates
- User chooses passenger count and cabin class
- User searches flights
- User selects a flight
- User enters passenger information
- User selects title, seat, and meal preferences
- User accepts terms and completes booking
- System displays booking confirmation reference

### One-way booking scenario

`FlightBookingTest.shouldBookOneWayFlightSuccessfully`

Validates:

- User selects one-way radio button
- Return date field is hidden
- User books a one-way flight successfully

### Negative validation scenario

`FlightSearchValidationTest.shouldShowValidationWhenOriginAndDestinationAreSame`

Validates:

- User cannot search flights when origin and destination are the same
- Correct validation error is displayed

### Round-trip validation scenario

`FlightSearchValidationTest.shouldRequireReturnDateForRoundTrip`

Validates:

- User cannot search round-trip flights without a return date
- Correct validation error is displayed

## Resume-ready project description

You can describe this project on your resume like this:

> Designed and developed a Selenium Java TestNG automation framework for a flight-booking application using Page Object Model, reusable WebDriver utilities, explicit waits, ExtentReports, and screenshot capture. Automated end-to-end booking workflows covering radio buttons, dropdowns, calendar fields, dynamic flight results, passenger forms, validation messages, and booking confirmation.

## Interview talking points

Use these points when explaining the project:

- I followed Page Object Model to keep test logic separate from page locators and actions.
- I used explicit waits instead of Thread.sleep to improve stability.
- I created reusable utilities for configuration, screenshots, dates, and reports.
- I covered both positive and negative scenarios.
- I made the framework configurable for browser and headless execution.
- I validated business outcomes, not just button clicks.
- The automation verifies the booking reference and passenger details on the confirmation page.

## Suggested future improvements

- Add data-driven testing using JSON, Excel, or CSV.
- Add API layer validation for booking creation.
- Add Jenkins or GitHub Actions CI execution.
- Add Dockerized browser execution.
- Add Allure reporting.
- Add retry analyzer for known flaky external dependencies.
