@Mustpass 
Feature: Nov

@Mustpass  
Scenario: TC_MP_PP_002 - verify user should save details in Profile page

	Given I launch the Rock Interview application
  And I Logged in with JS number
  And I have saved the details in profile page
  
@Mustpass 
 Scenario: TC_MP_PP_003 - verify user should edit details in Profile page
  
  Given I launch the Rock Interview application
	And I Edit the details in profile page
	
@Mustpass 
 Scenario: TC_MP_PP_004 - Verify Become  A Mentor Verification page details should reflect in profile page after apply for Role change
 
  Given I launch the Rock Interview application
  And I request for Rolechange
  
 @Mustpass 
 Scenario: TC_RHID_001 - Verify User should navigates to Hiring ID page from all pages
         
    Given I launch the Rock Interview application
    And I Navigate to all pages from RockHiring Id page
    
 
 

  
  
  
  
  
	
	
	
