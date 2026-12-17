# Selenium Java Automation Practice

A Maven-based Selenium WebDriver and TestNG automation project for learning browser automation, data-driven testing, popup handling, mouse actions, and TestNG features against ActiTime and other demo websites.

## Technology

- Java
- Maven
- Selenium WebDriver 4.44.0
- TestNG 7.11.0
- Apache POI 5.5.1
- Google Chrome

## Project Structure

```text
src/main/java/com/Actitime/generic/Library/
  Baseclass.java    # TestNG setup, login, logout, and browser lifecycle
  FileUtility.java  # Properties and Excel data helpers

src/test/java/
  automation/        # Browser basics, waits, windows, popups, and keyboard actions
  dataDrivenTesting/# Properties and Excel-based test examples
  mouseaction/      # Mouse hover, drag/drop, scrolling, and disabled elements
  popup/            # Alert and popup examples
  mockCampus/       # Additional practice examples
  testngScripts/    # TestNG annotations, listeners, and suite examples

src/test/resources/Testsdata/
  config.properties
  customerapitestingdata.xlsx

Batch.xml             # TestNG suite entry point
pom.xml               # Maven dependencies
```

## Prerequisites

- JDK installed and available on `JAVA_HOME`
- Maven installed
- Google Chrome installed
- ChromeDriver compatible with the installed Chrome version
- Internet access for the external demo sites

ChromeDriver can be managed through Selenium Manager for compatible Selenium setups, or it can be supplied through the system `PATH`.

## Setup

1. Clone or open the project in an IDE such as Eclipse or IntelliJ IDEA.
2. Import it as a Maven project.
3. Configure the ActiTime test data in `src/test/resources/Testsdata/config.properties`:

```properties
Url=https://your-actitime-url
Username=your-username
Password=your-password
```

4. Replace or update `src/test/resources/Testsdata/customerapitestingdata.xlsx` when a test reads workbook data.

Do not commit real passwords or private credentials. Use local configuration or environment-specific secret management for shared projects.

## Running Examples

### Run a standalone example

Open a Java class under `src/test/java` that contains a `main` method and run it from the IDE.

### Run the TestNG suite

Open `Batch.xml` in Eclipse or IntelliJ and run it as a TestNG Suite.

The suite currently includes:

- `testngScripts.updateoustomer`
- `testngScripts.addCoutomar`
- `testngScripts.Demo`
- `testngScripts.createCoustomar`
- `testngScripts.modifyCoustomer`

If Maven does not discover the TestNG suite automatically, run the suite explicitly from the IDE or configure the Maven Surefire plugin to use `Batch.xml`.

## Build

From the project root:

```bash
mvn clean compile
```

To resolve dependencies and run the project lifecycle:

```bash
mvn clean test
```

Note: many example classes are standalone `main` methods and the default Maven test discovery may not execute every one of them. Use the TestNG suite or run the required class directly.

## Reports

TestNG output is generated under `test-output/`. Open `test-output/index.html` or `test-output/emailable-report.html` in a browser to inspect results.
