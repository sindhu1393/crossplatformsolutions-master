@sanityTest 
Feature: Enterprise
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