@DemoE2E
Feature: Demo Web Shop User Functionalities

  Background:
    Given User is on DemoWebShop home page

  @PlaceOrder
  Scenario: User places an order successfully
    When User navigates to items page
    And User selects items
    And User adds the items to cart
    And User proceeds to checkout
    And User enters billing and shipping details
    And User completes the payment
    Then Order should be placed successfully

  @AddAddress
  Scenario: User adds a new address
    When User navigates to My Account page
    And User navigates to Address section
    And User edits the address details
    And User saves the updated address
    Then Address should be updated successfully

  @WishList
  Scenario: User adds wishlist items to cart
    When User navigates to Apparel & Shoes page
    And User selects a shoe and adds it to wishlist
    And User navigates to Gift Cards page
    And User adds a gift card to wishlist
    And User navigates to wishlist page
    And User selects an item from wishlist
    And User moves the item to cart
    Then Item should be moved from wishlist to cart successfully

  @ChangePswd
  Scenario: User changes account password
    When User navigates to My Account page
    And User navigates to Change Password section
    And User enters old password
    And User enters new password
    And User confirms the new password
    Then Password should be changed successfully
    And User logs out from the application
    When User logs in with the new password
    Then User should be able to login successfully
