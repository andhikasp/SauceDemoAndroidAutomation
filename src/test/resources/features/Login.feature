Feature: Login Scenario
  @PositiveTest
  Scenario: Success Login using valid username and password
    Given I am on the login page
    When I login with username "standard_user" and password "secret_sauce"
    And I click login
    Then I success login


