Feature: Login functionality

  Scenario: Successful login with valid credentials
    Given I open the login page
    When I enter valid username and password
    Then I should see the homepage


  Scenario Outline: Verify login functionality using Excel data
    Given user launches the browser
    When user navigates to https://practicetestautomation.com/practice-test-login/
    And user enters username and password from Excel row "<RowNumber>"
    Then user should see "<ExpectedResult>" message

    Examples:
      | RowNumber | ExpectedResult |
      | 1          | success        |
      | 2          | failure        |








