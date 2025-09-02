@tag
Feature: Purchase the item from Website

  Background:
    Given I landed on home page

@Regression
  Scenario Outline: Add "<ProductName>"
    Given Logged in with username "<name>" and password "<password>"
    When I add the product <ProductName> to cart
    And Checkout <ProductName> and submit the order
    Then "THANKYOU FOR THE ORDER." message is displayed on ConfirmationPage

  Examples:
    | name           | password     | ProductName   |
    | john@test4.com | Password@123 | ZARA COAT 3   |
    | john@test4.com | Password@123 | IPHONE 13 PRO |
