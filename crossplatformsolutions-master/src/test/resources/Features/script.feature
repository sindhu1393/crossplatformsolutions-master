@sanityTest
Feature: RI Application test scripts

  @sanityTest 
Scenario: TC_SAN_WEB_02 - verify user should able to view/Register admin  shared trainings  
	Given I Launch the WebApp Page
	And I close the how it helps popup
	And I Login with JS Number
	And I search for training with ABAP
	And I register the admin training from webapp