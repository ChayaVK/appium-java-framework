# Fails on purpose, to show a failure screenshot in the report and the rerun file.
# The runner skips @demo. Run it with: -Dcucumber.filter.tags=@demo
@demo
Feature: Failure demo

  Scenario: The product count is wrong on purpose
    Given the login screen is open
    When I log in as "qauser" with password "Pass@123"
    Then I see the products screen with 12 products
