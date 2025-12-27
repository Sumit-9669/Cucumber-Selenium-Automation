Feature: Checkout functionality

  Scenario: Successful order placement
    Given user is on the home page
    When user clicks on Add to Cart
    And user clicks on Checkout
    And user enters billing address details
    Then user clicks on Place Order