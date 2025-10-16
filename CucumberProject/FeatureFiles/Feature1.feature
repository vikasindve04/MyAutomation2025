Feature: Login Feature of Flipkart Appplication

  Scenario: Vrify login is working
    Given application is up and ruuning.
    When I enter valid credentials
      | Username1 | Password |
    Then I should be logged in to application
    ##Gherkins
