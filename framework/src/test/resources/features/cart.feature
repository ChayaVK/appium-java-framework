@cart
Feature: Cart and delivery fee
  Orders below ₹999 pay ₹49 for delivery. From ₹999, delivery is free.

  Background:
    Given I am logged in as the practice user

  @smoke
  Scenario Outline: Delivery for "<product>" costs <delivery>
    When I add "<product>" to the cart
    And I open the cart
    Then the delivery fee is "<delivery>"
    And the total is "<total>"

    Examples:
      | product     | delivery | total  |
      | USB-C Cable | ₹49      | ₹248   |
      | Smart Watch | Free     | ₹3,999 |

  Scenario: Several products in one cart
    When I add these products to the cart:
      | USB-C Cable |
      | Phone Stand |
    And I open the cart
    Then the subtotal is "₹498"
    And the total is "₹547"

  Scenario: Removing the last item empties the cart
    When I add "Power Bank 10000 mAh" to the cart
    And I open the cart
    And I remove "Power Bank 10000 mAh" from the cart
    Then the cart is empty
