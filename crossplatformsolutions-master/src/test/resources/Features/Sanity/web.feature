@sanityTest
Feature: Web 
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
#@sanityTest
#Scenario: TC_SAN_WEB_03 - Verify user should able to apply job from Web
#	Given I Launch the WebApp Page
#	And I close the how it helps popup
#	And I Login with JS Number
#	When I search for job with UX / UI Designer and Bangalore
#	And I apply for the job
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
@sanityTest 
Scenario: TC_SAN_WEB_004 - Verify User should able to Edit the details in Myprofile and Edited details should reflect in App
	Given I Launch the WebApp Page
	And I close the how it helps popup
	And I Login with JS Number
	And I edit the profile details from webapp
#	And I verify the edited profile details