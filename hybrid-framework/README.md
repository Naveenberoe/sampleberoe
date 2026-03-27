# Hybrid Selenium Framework (Java + TestNG)

This is a Hybrid test automation framework using:
- Page Object Model
- Data-Driven testing (JSON, CSV, and Excel utility)
- TestNG listeners
- Test retry analyzer
- Extent report
- WebDriverManager

## Project Structure

- src/test/java/com/hybrid/framework/base
- src/test/java/com/hybrid/framework/factory
- src/test/java/com/hybrid/framework/pages
- src/test/java/com/hybrid/framework/tests
- src/test/java/com/hybrid/framework/utils
- src/test/java/com/hybrid/framework/dataproviders
- src/test/java/com/hybrid/framework/listeners
- src/test/java/com/hybrid/framework/reports
- src/test/resources/config/config.properties
- src/test/resources/config/qa.properties
- src/test/resources/config/stage.properties
- src/test/resources/config/prod.properties
- src/test/resources/testdata/login-data.json
- src/test/resources/testdata/login-data.csv
- Jenkinsfile

## Run From Terminal

Compile only:

mvn -DskipTests=true test

Run test suite:

mvn test

Run in headless mode:

mvn test -Dheadless=true

Run on specific browser:

mvn test -Dbrowser=edge

Run with environment profile:

mvn test -Denv=stage

Supported browsers in this setup:
- chrome
- edge
- firefox

Retry behavior:
- Controlled by retryCount in config.properties
- Example: retryCount=2 retries failed tests up to 2 times

## Report Output

- test-output/extent-report/index.html
- test-output/screenshots

## Eclipse Import

1. File > Import > Maven > Existing Maven Projects
2. Select the hybrid-framework folder
3. Right-click testng.xml and run as TestNG suite

## Jenkins

Use the Jenkinsfile in project root to run this framework in CI with runtime parameters:
- BROWSER
- ENV
- HEADLESS
