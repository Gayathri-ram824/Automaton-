Feature: test login functionality

  Scenario: check login is successfull with valid credentials
    Given Browser is open
    And User is on login page
    When User enters username and password
    Then user is navigated to the home page