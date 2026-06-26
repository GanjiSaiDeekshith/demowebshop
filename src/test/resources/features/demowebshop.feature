Feature: Demowebshop End-to-End Testing Scenarios
 
  Background: 
    Given I navigate to the Demowebshop homepage
 
  Scenario: 1. Product Search and Add to Cart
    When I search for "Computing and Internet"
    And I click "Add to cart" for the item
    Then the product should be successfully added to the cart
 
  Scenario: 2. Checkout Process with Invalid Data Handling
    When I add a product to the cart and navigate to checkout
    And I try to proceed without entering mandatory billing details
    Then I should see validation error messages for required fields
 
  Scenario: 3. User Registration with Invalid Data Handling
    When I click on the Register link
    And I attempt to register leaving the email field blank
    Then I should see an email required validation error
 
  Scenario Outline: 4. Login with Valid and Invalid Credentials

  Given I navigate to the Demowebshop homepage
  When I click on the Login link
  And I login with email "<email>" and password "<password>"
  Then I should see the login status as "<status>"

Examples:
| email                     | password  | status   |
| invaliduser@wipro.com     | wrong123  | failure  |
| validuser@example.com     | valid123  | success  |

 
  Scenario: 5. Adding Multiple Products to Cart & Validating Cart Summary
    When I add "14.1-inch Laptop" to the cart
    And I add "Smartphone" to the cart
    And I navigate to the shopping cart
    Then the cart summary should display exactly 2 distinct items
 
  Scenario: 6. Perform Check-out with Coupon Verification
    When I add a product to the cart and navigate to the shopping cart
    And I apply a discount coupon "DISCOUNT20"
    Then the system should process the coupon code gracefully
 
  Scenario: 7. Logging Out and Verifying Session End
    When I click on the Login link
    And I login with valid credentials
    And I click the Logout link
    Then I should be redirected to the homepage and the Login link should be visible