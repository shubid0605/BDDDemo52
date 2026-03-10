@PhaseOne

Feature: Tasks CRUD Management 

Background: User Login 
Given User is logged in



@SmokeTest  @RegressionTest 
Scenario: Create a new Tasks  
When User create a new Tasks

@RegressionTest
Scenario: View a Tasks
When User view Tasks details

Scenario: Delete a Tasks 
When User delete a Tasks
  
