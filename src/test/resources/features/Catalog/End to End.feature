@EndtoEnd
Feature: End to End Checkout Test

  @AddToCart
  Scenario: Add an item to the cart
    Given the user is on the Products Page
    When the user selects the Product "Sauce Lab Back Packs"
    And the user land to Detail Product and sets the quantity to "2"
    And the user adds the product to the cart
    Then the product should be displayed in the cart
    When the user proceeds to checkout and login with valid credentials
    And the user enters shipping information
      | Full Name | Shindy Adelia |
      | Address1  | Nday Sayang   |
      | Address2  | Nday Jablay   |
      | City      | Shindy        |
      | State     | Nday          |
      | ZipCode   | 12341         |
      | Country   | Yully         |
    And the user enters payment information
      | Full Name       | Shinday          |
      | Card Number     | 4111111111111111 |
      | Expiration Date | 1225             |
      | CVV             | 123              |
    Then the order should be successfully placed and a confirmation message displayed
