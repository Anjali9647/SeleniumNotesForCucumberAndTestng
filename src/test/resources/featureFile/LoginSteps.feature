Feature: Login using Excel data

  Scenario: Verify login using credentials from Excel
    Given user launches the Chrome browser
    When user opens the login page
    And user enters username and password from Excel file
    Then user should be logged in successfully
