@LoginFeature
Feature: Login Feature MyDemoApp

  @LoginPositive
  Scenario: Successful Login with Valid Credentials
    Given User is on the Login Page
    When User enters username "bod@example.com" and password "10203040"
    And User clicks on the Login button
    Then User should be redirected to the Product Page

  @LoginLockedUser
  Scenario: Unsuccessful Login with Locked User
    Given User is on the Login Page
    When User enters username "alice@example.com" and password "10203040"
    And User clicks on the Login button
    Then User should see an error message "Sorry this user has been locked out."

  @LoginEmptyFields
  Scenario: Unsuccessful Login with Empty Fields Credentials
    Given User is on the Login Page
    When User enters username "" and password ""
    And User clicks on the Login button
    Then User should see an error message "Username is required" on username field