#Autor: Maria Alejandra Rodriguez
@stories
Feature: Product exploration at SwagLabs

  Background:
    Given the user is on the login page
    When the user logs in with valid credentials
      | userNameField | passwordField |
      | standard_user | secret_sauce  |
  @scenario1
  Scenario: Add product to cart
    When the user select the Add to cart button
    Then the cart shows one product
  @scenario2
   Scenario: View product details from product image
      When the user selects the product image
      Then the product details are displayed with name, description, and price
  @scenario3
  Scenario: Purchase multiple products
    When the user adds for products to the cart
    And the user goes to the shopping cart
    And the user complete the information
      | firstNameField | lastNameField |postalCodeField |
      | pruebas        | Rodriguez     | 12345          |
    Then the purchase is successfully completed