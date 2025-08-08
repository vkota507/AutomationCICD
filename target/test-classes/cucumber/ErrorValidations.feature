@tag
Feature: Error alidation

     In want to use this template for my feature file
     
     
     Background: 
     Given I landed on Ecommerce Page

  @ErrorValidation 
    Scenario Outline: Error Validation
    Given I landed on Ecommerce Page
    When Logged in with usernam <name> and password <password>
    Then "Incorrect email or password." mesaage as dispalyed
    
    
    Examples:
      | name                  | password | 
      | kvkreddy507@gmail.com | Admin143 |