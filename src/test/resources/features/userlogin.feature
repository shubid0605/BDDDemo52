Feature:User login function
This feature is to implement user login functionality.

#Scenario: Valid login
#Given User is on login page
#When User enters "standard_user" and "secret_sauce" credentials
#Then  Should display list page
	

#Scenario: InValid login
#Given User is on login page
#When User enters "standard_user" and "secret_sauce1" credentials
#Then  Should display error message

Scenario Outline: Valid login
Given User is on login page
When User enters "<username>" and "<password>" credentials
Then  Should display list page

Examples:
| username | password |
| standard_user | secret_sauce1 |
| visual_user | secret_sauce1 |