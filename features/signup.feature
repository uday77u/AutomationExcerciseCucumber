Feature: Signup and Account Management

  @signup
  Scenario: Register a new user
    Given User launches the browser
    When User navigates to url 'http://automationexercise.com'
    Then Verify that home page is visible successfully
    When User clicks on 'Signup / Login' button
    Then Verify 'New User Signup!' is visible
    When User enters name and email address
    And User clicks 'Signup' button
    Then Verify that 'ENTER ACCOUNT INFORMATION' is visible
    When User fills details: Title, Name, Email, Password, Date of birth
    And User selects checkbox 'Sign up for our newsletter!'
    And User selects checkbox 'Receive special offers from our partners!'
    And User fills details: First name, Last name, Company, Address, Address2, Country, State, City, Zipcode, Mobile Number
    And User clicks 'Create Account' button
    Then Verify that 'ACCOUNT CREATED!' is visible
    When User clicks 'Continue' button
    Then Verify that 'Logged in as username' is visible

  @delete
  Scenario: Delete an existing user account
    Given User is logged in as username
    When User clicks 'Delete Account' button
    Then Verify that 'ACCOUNT DELETED!' is visible
    And User clicks 'Continue' button
