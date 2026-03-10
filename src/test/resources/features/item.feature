

Feature: Item Management Feature
This feature is to add new items to cart.

 Scenario: Add an item
Given User is on login page
And User enters credentials
| standard_user | secret_sauce |
When User add item
| Sauce Labs Backpack |
Then item should be added to cart