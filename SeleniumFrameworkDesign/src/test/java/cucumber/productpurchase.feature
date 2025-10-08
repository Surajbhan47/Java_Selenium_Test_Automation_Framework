Feature: Purchase the order from website

  Background:
    Given User landed on the application page

  Scenario Outline: Positive test case of submitting the order
    Given user enters the <username> and <password>
    Then user add the product into the cart
    Then user verify the the added product and checkout
    Then user fill the address and press continue
    And user verify and click finish
    Then user get message confirmation message
    Examples:
      | username      | password     |
      | standard_user | secret_sauce |