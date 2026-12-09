@products
Feature: Search and sort products
  Shoppers find products by searching and sorting the list.

  Background:
    Given I am logged in as the practice user

  @smoke
  Scenario Outline: Searching for "<term>" shows the matching products
    When I search for "<term>"
    Then the product count says "<count>"

    Examples:
      | term     | count              |
      | watch    | Showing 1 product  |
      | wireless | Showing 2 products |
      | qwerty   | Showing 0 products |

  Scenario: Sorting by price puts the cheapest product first
    When I sort the products by price from low to high
    Then the sort label says "Sorted by: Price (low to high)"
    And "USB-C Cable" is shown above "Phone Stand"
