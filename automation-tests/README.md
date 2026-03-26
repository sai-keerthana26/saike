# Automation Tests - Selenium + TestNG

## Prerequisites
- Java 17+
- Maven installed
- Chrome browser installed
- Backend running at `http://localhost:8080`
- Frontend running at `http://localhost:4200`

## Framework Highlights
- Selenium WebDriver
- TestNG test runner
- Page Object Model (POM)
- WebDriverManager for Chrome driver setup

## Test Cases Covered
- Add client
- Update client
- Delete client
- Form validation errors
- AI risk output display

## Run Tests
```bash
cd automation-tests
mvn test
```

## Configuration
Edit `src/test/resources/config.properties` to change base URL or browser settings.
