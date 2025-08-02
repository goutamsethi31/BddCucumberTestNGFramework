Feature: login page Automation of saucedemo app



Scenario Outline: check login is successful with valid credential
Given User is in login page
When User enters "<username>" and "<password>"
And Clicks on Login Button
Then Close the browser

Examples:
| username | password |
| standard_user | secret_sauce |
| problem_user | secret_sauces |


