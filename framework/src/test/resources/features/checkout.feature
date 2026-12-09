@checkout
Feature: Checkout

  Background:
    Given I am logged in as the practice user
    And the cart has "USB-C Cable"
    And I go to checkout

  @smoke @screenshots
  Scenario: An order paid by UPI is placed
    When I fill in the delivery details:
      | name    | Asha Rao              |
      | phone   | 9876543210            |
      | address | 12 MG Road, Bengaluru |
      | pincode | 560001                |
    And I place the order paying by "upi"
    Then I see this message:
      """
      Thank you for your order!
      """
    And the order amount is "Amount: ₹248"

  Scenario: Cash on delivery adds a fee
    When I choose to pay by "cod"
    Then the cash on delivery fee is "₹30"
    And the amount to pay is "₹278"

  Scenario Outline: A wrong <field> shows an error
    When I fill in the delivery details:
      | name    | Asha Rao              |
      | phone   | <phone>               |
      | address | 12 MG Road, Bengaluru |
      | pincode | <pincode>             |
    And I choose to pay by "card"
    And I tap Place order
    Then the <field> error says "<error>"

    Examples:
      | field   | phone      | pincode | error                                |
      | phone   | 98765      | 560001  | Enter a valid 10-digit mobile number |
      | pincode | 9876543210 | 012345  | Enter a valid 6-digit pincode        |
