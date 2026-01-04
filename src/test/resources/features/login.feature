Feature: Flipkart Login Functionality

  Scenario: Login with valid credentials
    Given user opens Flipkart website
    When user enters username and password
    And user clicks on login button
    Then user should be logged in successfully
