Feature: Shopping cart
  As a customer
  I want to add, remove and price items in my cart
  So that I can see an accurate total before checkout

  Background:
    Given an empty cart

  @smoke @regression
  Scenario: Adding a single item to the cart
    When the customer adds 1 "Pen" to the cart
    Then the cart should contain 1 "Pen"
    And the subtotal should be $2

  @smoke @regression
  Scenario: Adding the same item twice increases its quantity
    When the customer adds 2 "Notebook" to the cart
    And the customer adds 3 "Notebook" to the cart
    Then the cart should contain 5 "Notebook"
    And the subtotal should be $25

  @regression
  Scenario: Removing an item from the cart
    Given the customer has added 1 "Backpack" to the cart
    When the customer removes "Backpack" from the cart
    Then the cart should not contain "Backpack"

  @regression
  Scenario: Empty cart has a total of zero
    Then the total should be $0

  @regression
  Scenario: Subtotal of mixed items
    When the customer adds 2 "Pen" to the cart
    And the customer adds 1 "Notebook" to the cart
    And the customer adds 1 "Headphones" to the cart
    Then the subtotal should be $69

  @regression
  Scenario: Shipping is charged when subtotal is under $50
    When the customer adds 1 "Backpack" to the cart
    Then the shipping fee should be $5

  @regression
  Scenario: Shipping is free when subtotal is $50 or more
    When the customer adds 1 "Backpack" to the cart
    And the customer adds 1 "Headphones" to the cart
    Then the shipping fee should be $0

  @negative @regression
  Scenario: Adding zero quantity is rejected
    When the customer tries to add 0 "Pen" to the cart
    Then an error "Quantity must be at least 1" should be shown

  @negative @regression
  Scenario: Adding an eleventh unit of the same item is rejected
    Given the customer has added 10 "Notebook" to the cart
    When the customer tries to add 1 "Notebook" to the cart
    Then an error should be shown

  @negative @regression
  Scenario: A removed item does not reappear in the cart
    Given the customer has added 1 "Headphones" to the cart
    When the customer removes "Headphones" from the cart
    Then the cart should not contain "Headphones"

  @regression
  Scenario Outline: Discount codes affect the total
    When the customer adds 1 "Backpack" to the cart
    And the customer adds 1 "Headphones" to the cart
    And the customer applies discount code "<code>"
    Then the total should be $<total>

    Examples:
      | code   | total |
      | SAVE10 | 90    |
      | SAVE20 | 80    |

  @regression
  Scenario Outline: SAVE20 only applies above a $100 subtotal
    When the customer adds 1 "<item>" to the cart
    And the customer applies discount code "SAVE20"
    Then the total should be $<total>

    Examples:
      | item       | total |
      | Backpack   | 45    |
      | Headphones | 60    |

  @negative @regression
  Scenario: Invalid discount code shows an error
    When the customer tries to apply discount code "WRONG10"
    Then an error "Invalid code" should be shown

  @regression
  Scenario: Adding multiple items at once using a data table
    When the customer adds these items:
      | item     | quantity |
      | Pen      | 2        |
      | Notebook | 1        |
    Then the subtotal should be $9

  @smoke
  Scenario: Subtotal matches using the money parameter type
    When the customer adds 1 "Backpack" to the cart
    Then the subtotal amount should equal $40.00