@LoginFeature
Feature: Login Feature MyDemoApp

  @LoginPositive
  Scenario: Successful Login with Valid Credentials
    Given User is on the Login Page
    When User enters valid username "bod@example.com" and valid password "10203040"
    And User clicks on the Login button
    Then User should be redirected to the Product Page

#  @LoginInvalidCredentials
#  Scenario: Unsuccessful Login with Invalid Credentials
#    Given User is on the Login Page
#    When User enters invalid username "invaliduser" and invalid password "wrongpassword"
#    And User clicks on the Login button
#    Then An error message "Invalid username or password." should be displayed
#
#  @LoginEmptyCredentials
#  Scenario: Unsuccessful Login with Empty Credentials
#    Given User is on the Login Page
#    When User leaves the username and password fields empty
#    And User clicks on the Login button
#    Then An error message "Username and password cannot be empty." should be displayed