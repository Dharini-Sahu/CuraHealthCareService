CURA Healthcare Service: UI Test Automation

Selenium test automation for the CURA Healthcare demo site, with a Jenkins CI pipeline.

Test coverage
Home page title check
Login from the Make Appointment button
Login from the side menu and appointment booking
Data-driven login with valid and invalid credentials from Excel
Tech stack

Java (JDK 21), Selenium WebDriver, TestNG, Maven, Page Object Model, Apache POI, Extent Reports, Log4j2, Jenkins

Project structure
Jenkinsfile
CuraHealthCareService/
├── Configuration/   browser and application settings
├── TestData/        Excel test data
├── src/test/java/   page objects, test cases, utilities
├── pom.xml
└── testng.xml
How to run

You need JDK 21, Maven and Google Chrome.

git clone https://github.com/Dharini-Sahu/CuraHealthCareService.git
cd CuraHealthCareService/CuraHealthCareService
mvn clean test

To run without a visible browser (headless mode):

mvn clean test -Dheadless=true

You can also open pom.xml in IntelliJ IDEA and run testng.xml.

Reports and logs
Extent HTML report: Reports/
Execution log: logs/
CI pipeline (Jenkins, Windows)

The Jenkinsfile compiles the project with Maven, runs the tests in headless Chrome, publishes test results and archives the reports and logs.

It checks GitHub for new commits about every 5 minutes and also runs nightly.

To set it up, add a JDK named JDK21 and a Maven installation named Maven3 under Manage Jenkins → Tools, then create a Pipeline job from this repository (branch main).