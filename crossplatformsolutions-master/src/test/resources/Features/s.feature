@tag
Feature: OCTscripts

@sanityTest
Scenario: TC_SAN_WEB_05 - Verify user should able to scheduled interviews from web

	Given I Launch the WebApp Page
	And I close the how it helps popup
	And I Login with JS Number
	And I Setup webapp Mock Interview as Paid
	Given I open the RI Admin Page 
	And I search with JS number
	And I assign the interviewer for interview
	And I complete the interview
	
	@sanityTest 
Scenario: TC_SAN_WEB_06 - Verify user should able to give Feedback for Completed Interviews
	Given I Launch the WebApp Page
	And I close the how it helps popup
	And I Login with JS Number
	And I give INT feedback from webapp