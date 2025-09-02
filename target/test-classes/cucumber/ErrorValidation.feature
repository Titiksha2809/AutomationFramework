@tag
Feature: Error Validation 

@Validations
  Scenario Outline:
    Given I landed on home page
    And Logged in with username "<name>" and password "<password>"
    Then "Incorrect email or password." is displayed
    
    Examples:
    | name           | password      | 
    | john@test4.com | Password@1234 |
    