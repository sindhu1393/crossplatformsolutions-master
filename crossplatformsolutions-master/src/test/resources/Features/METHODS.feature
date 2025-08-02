@sanityTest
Feature: RI Application test scripts


	@sanityTest
Scenario: TC_SAN_WEB_05 - Verify user should able to scheduled interviews from web
	Given I Launch the WebApp Page
	And I close the how it helps popup
	And I Login with JS Number
	And I Setup webapp Mock Interview as Membership
	Given I open the RI Admin Page 
	And I search with JS number
	And I assign the interviewer for interview
	And I complete the interview
    
    
    
    
    
    
    