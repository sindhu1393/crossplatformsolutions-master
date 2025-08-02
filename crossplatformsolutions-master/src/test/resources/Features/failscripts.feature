@RIAppMustpass
Feature: sai
@RIAppMustpass
Scenario: TC_MP_JB_010 - Verify user click on the website link and video link , link should open in an app browser and youtube
	Given I launch the Rock Interview application
	When I select the jobs button from hamburger menu
	And I select the website link and video in app browser
@RIAppMustpass
Scenario: TC_MP_JB_022 & TC_MP_JB_023 - Verify Confirmation Dialog Box Fuctionality In Job list page 
	Given I launch the Rock Interview application
	When I select the jobs button from hamburger menu
	Then I verify the jobs confirmation functionality	
@RIAppMustpass
Scenario: TC_MS_REINT_003	verify Employer able to Schedule interview to JS 
	Given I Navigate to RockEnterprise Page 
	And I login RE with Platinum 
	And I search for profile with Linux Development and Bangalore 
	And I schedulee the interview
	And I open the RI Admin Page 
	And I search with JS number 
	And I assign the interviewer for interview 
	And I complete the interview