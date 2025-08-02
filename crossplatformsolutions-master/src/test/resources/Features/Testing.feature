@tag
Feature: RI

@sanityTest 
Scenario: TC_SAN_ENT_007 - Verify employer able to view profile id details on click on hiring id link 

	Given I get the Hiring ID from Rock Interview application
	And Switch to Browser
	And I Launch the Rock Hiring ID page
	And I verify the hiring profile details from RE
	
	
@sanityTest 
Scenario: TC_SAN_ENT_008 - verify employer able to schedule interview for the usser from hiring detail page 

	Given I get the Hiring ID from Rock Interview application
	And Switch to Browser
	And I Launch the Rock Hiring ID page
	And I schedule the interview
	
	@sanityTest 
Scenario: TC_SAN_ENT_009 - verify employer able to role an offer for the hiring detail profile 

	Given I get the Hiring ID from Rock Interview application
	And Switch to Browser
	And I Launch the Rock Hiring ID page
	And I role an offer for the Hiring Profile
	
	
@sanityTest 
Scenario: TC_SAN_ENT_010 - verify employer able to chat with the hiring id profile user 

	Given I get the Hiring ID from Rock Interview application
	And Switch to Browser
	And I Launch the Rock Hiring ID page
	And Employer send message to hiring profile
	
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
	
	
	@sanityTest
Scenario: TC_SAN_WEB_03 - Verify user should able to apply job from Web
	Given I Launch the WebApp Page
	And I close the how it helps popup
	And I Login with JS Number
	When I search for job with UX / UI Designer and Bangalore
	And I apply for the job
	
	@sanityTest 
Scenario: TC_SAN_WEB_004 - Verify User should able to Edit the details in Myprofile and Edited details should reflect in App
	Given I Launch the WebApp Page
	And I close the how it helps popup
	And I Login with JS Number
	And I edit the profile details from webapp
	And I verify the edited profile details
	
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
	
	@sanityTest 
Scenario: TC_SAN_WEB_06 - Verify user should able to give Feedback for Completed Interviews
	Given I Launch the WebApp Page
	And I close the how it helps popup
	And I Login with JS Number
	And I give INT feedback from webapp
	
	
	@mustpass  
Scenario: TC_MP_MB_004  - Verify Standard plan user should scheduled interview
     Given I launch the Rock Interview application
     And I Setup Mock Interview as Membership Interview
     
     
     
     
     @mustpass  
Scenario: TC_MP_SCI_003_004 - Verify JS/INT2  can view paid interview details
     Given I launch the Rock Interview application
     And I Setup Mock Interview as Paid
     And I verify the scheduled interviews in app interviews page
     
     @mustpass  
Scenario: TC_MP_SCI_005  - verify JS/INT2  can view Membership interview in Schedule tab
     Given I launch the Rock Interview application
     And I Setup Mock Interview as Membership Interview
     And I verify the scheduled interviews in app interviews page
     
     @mustpass  
Scenario: TC_MP_VR_002_003_005  - Verify user should able to play upload video
     Given I launch the Rock Interview application
     And I upload my profile video name as MyProfileVideo
     And I play the recorded video
     
     
     
     @mustpass  
Scenario: TC_MP_AGC_007_010 - TC_MP_CR_001  - Verify User should able to chat with other users and admin from Group chat details page
     Given I open the RI Admin Page
     And I create the admin chat group
     And Admin send message to mobile user
     And Admin send message to mobile user
     And I delete the admin message
     And Switch to Mobile
     And I verify chat count in mobile app
     And I verify the admin deleted message in mobile
     And I send message to other users
     
     @mustpass  
Scenario: TC_MP_AGC_008 - Verify user should view Admin added user in Group chat
     Given I open the RI Admin Page
     And I add new user in created group
	 And Switch to Mobile
     And I verify admin added new user message in mobile app