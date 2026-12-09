@login
Feature: Login
  As a shopper
  I want to log in with my username and password
  So that I can shop in the app

  Background:
    Given the login screen is open

  @smoke
  Scenario: The practice user can log in
    When I log in as "qauser" with password "Pass@123"
    Then I see the products screen with 10 products

  Scenario Outline: Wrong details show the error "<error>"
    When I log in as "<username>" with password "<password>"
    Then I see the login error "<error>"

    Examples:
      | username   | password | error                                          |
      | qauser     | wrong123 | Invalid username or password                   |
      | lockeduser | Pass@123 | This account is locked. Please contact support |
      |            | Pass@123 | Username is required                           |
