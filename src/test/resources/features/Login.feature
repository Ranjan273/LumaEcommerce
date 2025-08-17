Feature: User Login

  Scenario: Successful login with valid credentials
    Given the user is on the login page
    When the user enters valid "ranjanjyoti273@gmail.com" and "Nisu@001"
    And clicks the login button
    Then the user should be redirected to the dashboard