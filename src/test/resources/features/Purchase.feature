Feature: Purchase in sauce labs apps

  @PositiveTest
  Scenario: Successfully buy backpack and bike light
    Given I am on the login page
    When I login with username "standard_user" and password "secret_sauce"
    And I click login
    And I add "Sauce Labs Backpack" to cart
    And I add "Sauce Labs Bike Light" to cart
    And I click the cart icon
    And I click checkout button
    And I input first name "Andhika", last name "Surya" and zip code "12440"
    And I click continue button
    And I click finish button
    Then I should see text "THANK YOU FOR YOU ORDER"

