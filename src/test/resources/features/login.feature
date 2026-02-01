Feature: Susscessfull login testcases

  Scenario: Valid login
    Given user on login page
    When user enters "student" and "Password123" as credentials
    And user click on submit
    Then user logins successfully