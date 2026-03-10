@PhaseTwo 
Feature: Contacts CRUD Management

@SmokeTest
Scenario: Create a new Contact
Given User is logged in
When User create a new contact

@RegressionTest
Scenario: View a Contact
Given User is logged in
When User view contact details

@SmokeTest
Scenario: Delete a Contact 
Given User is logged in
When User delete a contact
