@mustapassTest
Feature: Int  
#Scenario: TC_MP_AGC_008 - Verify user should view Admin added user in Group chat
     #Given I open the RI Admin Page
     #And I create the admin chat group
     #And I add new user in created group
#	   And Switch to Mobile
     #And I verify admin added new user message in mobile app
#@RIAppMustpass
#Scenario: TC_MP_AGC_009 - Verify Admin removed user message should display in group chat detail page
     #Given I open the RI Admin Page
     #And I remove the chat user from group
#	   Given I launch the Rock Interview application
     #And I verify admin removed user message in mobile app 
#@mustpassTest
#Scenario: TC_MP_CA_004&005 - Verify JS/INT/Admin should able to sent link in Chat detail page
  #Given I Navigate to RockEnterprise Page 
#	And I login RE with Platinum 
#	And I search for profile with Linux Development and Bangalore 
#	And Employer user send link to mobile user
#	When I open the RI Admin Page
  #And I create the admin chat group with add jobseeker
  #And Admin send link to mobile user
  #Then I launch the Rock Interview application
  #And app user send link in chat
@mustapassTest
Scenario: TC_MP_SCI_008&009 - verify JS/INT2  able to give feedback on completed interview 
         Given I launch the Rock Interview application
         And I Setup Mock Interview as Membership Interview
         When I open the RI Admin Page
         And I search with JS number
         And I assign the interviewer for interview
         And I complete the interview
         And I launch the Rock Interview application
         And I Logged in with INT number
         And I Enter static OTP as 385621
         And I submit the Feedback
         And I Logout from RI Application
         And I Logged in with JS number
         And I Enter static OTP as 890483
         And I submit the Jobseekar feedback
@mustpassTest
Scenario: TC_MP_AGC_013 - Verify when user left the gropup , User name has left the conversation message should dispaly in INT& Admin group chat details page
  Given I open the RI Admin Page
  And I create the admin chat group with add jobseeker
  Given I launch the Rock Interview application
  And I left the Groupchat
  Given I open the RI Admin Page
  Then I validate the user left in Adminchat               