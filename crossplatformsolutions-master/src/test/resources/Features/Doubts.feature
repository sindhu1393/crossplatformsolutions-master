@tag
Feature: RI

@sanityTest 
Scenario: TC_SAN_ADM_008 - verify employer able to schedule interview for the usser from hiring detail page 
	Given I get the Hiring ID from Rock Interview application
	And Switch to Browser
	And I Launch the Rock Hiring ID page
	And I schedule the interview

@sanityTest 
Scenario: TC_SAN_ADM_009 - verify employer able to role an offer for the hiring detail profile 
	Given I get the Hiring ID from Rock Interview application
	And Switch to Browser
	And I Launch the Rock Hiring ID page
	And I role an offer for the Hiring Profile
	
	@sanityTest 
Scenario: TC_SAN_WEB_01 - verify user should able to view/Rigister interviewer share trainings 
	Given I Launch the WebApp Page
	And I close the how it helps popup
	And I Login with JS Number
	And I search for training with ABAP
	And I select INT suggested training from webapp
	And I register the INT training from webapp
	
	@sanityTest 
Scenario: TC_SAN_WEB_02 - verify user should able to view/Register admin  shared trainings  
	Given I Launch the WebApp Page
	And I close the how it helps popup
	And I Login with JS Number
	And I search for training with ABAP
	And I register the admin training from webapp
	