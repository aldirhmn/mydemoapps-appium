@Product
Feature: Product Feature

  @RemoveFromCart
  Scenario: Remove Product From Cart
    Given the user is on the Products Page
    When the user selects the Product "Sauce Lab Back Packs"
    And the user land to Detail Product and sets the quantity to "2"
    And the user adds the product to the cart
    Then the product should be displayed in the cart
    When the user removes the product from the cart
    Then the cart should be empty