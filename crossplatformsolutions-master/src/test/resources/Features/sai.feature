@sanityTest 
Feature: RI
@RIAppMustpass
Scenario: TC_MP_AGC_008 - Verify user should view Admin added user in Group chat
     Given I open the RI Admin Page
     #And I select the group chat from admin
     #And I verify the file size toast message
@RIAppMustpass
Scenario: TC_Must_MB_001 - verify user able to take Standard plan
	Given I launch the Rock Interview application
	When I select the membership menu
	And I select the standard membership
@RIAppMustpass
Scenario: TC_Must_MB_002 - verify the Interview count in standard plan when free  interview is available
	Given I launch the Rock Interview application
	When I select the membership menu
	And I verify the interviews count when free interview is available	
@RIAppMustpass
Scenario: TC_Must_MB_010 - verify user can Upgrade plan when standard plan is available
	Given I launch the Rock Interview application
	When I select the membership menu
	And I select the upgrade membership
@RIAppMustpass
Scenario: TC_MP_BD_001 - verify INT able to enter Bank details 
	Given I launch the Rock Interview application
	When I select the bank details button from hamburger menu
	And I fill the bank details
@RIAppMustpass
Scenario: TC_MP_BD_002 - verify INT able to edit Bank details 
	Given I launch the Rock Interview application
	When I select the bank details button from hamburger menu
	And I update the bank details
@RIAppMustpass
Scenario: TC_MP_IF_001 TC_MP_IF_002 - verify user able to share through all social media  
	Given I launch the Rock Interview application
	When I select the invite friends button from hamburger menu
	And I invite the friends through gmail
@RIAppMustpass
Scenario: TC_MP_HP_001 - verify click on help icon admin number and info mail details should display 
	Given I launch the Rock Interview application
	Then I verify the help functionality
@RIAppMustpass8
Scenario: TC_MP_RU_001 - Click on the Rate US user should navigate to Play store 
	Given I launch the Rock Interview application
	When I select the rate us button from hamburger menu
@RIAppMustpass
Scenario: TC_Must_MB_003 - verify the Interview count in standard plan when free  interview is availed
	Given I launch the Rock Interview application
	When I select the membership menu
	And I verify the interviews count when free interview is availed
@RIAppMustpass
Scenario: TC_MS_ADM_CE_06 & TC_MS_ADM_CE_08 - Verify User should able to send multiple certificates to same user
	Given I open the RI Admin Page
	When I upload a Certificate for JS
	And I upload a Certificate for JS
	And I upload a Certificate for JS
@RIAppMustpass
Scenario: TC_MS_ADM_CE_07 - Verify User should send  certificate to multiple users
	Given I open the RI Admin Page
	When I upload a Certificate for JS
	And I upload a Certificate for INT	
@RIAppMustpass
Scenario: TC_MP_CER_004 - Verify click on download button in certifiacte tab , certificate should downloaded  from certifiacte page
	Given I launch the Rock Interview application
	And I select the certificates menu
	When I download the certificates multiple times
@RIAppMustpass
Scenario: TC_MP_MOTO_001 & TC_MP_MOTO_004 - Verify User should able to send text message,Emojies from  Mentor One to One chat detail page
	Given I launch the Rock Interview application
	And I select the mentors menu
	When I select the chat button from mentor menu
	And I send message to mentor
@RIAppMustpass
Scenario: TC_MS_ADM_NN_02 - verify admin should able to view installed user count in new notification page 
	Given I open the RI Admin Page
	When I select the new notifications tab from admin
	And I check the installed users count
@RIAppMustpass
Scenario: TC_MS_ADM_NN_03 - verify admin should able to view unstalled user count in new notification page  
	Given I open the RI Admin Page
	When I select the new notifications tab from admin
	And I check the un installed users count
@RIAppMustpass
Scenario: TC_MS_ADM_CE_04 - Verify Admin Should able to enter max  20 alphanumeric special chars in Jobs field from Certificate page
	Given I open the RI Admin Page
	When I verify the job title length from admin certificate for JS	
@RIAppMustpass 
Scenario: TC_MS_ADM_CE_09 - Verify User should send certificates to webapp loged in user
	Given I open the RI Admin Page
	And I upload a Certificate for JS
	When I Launch the WebApp Page
	And I close the how it helps popup
	And I Login with JS Number
	Then I verify the admin sent certificate from webapp	
@RIAppMustpass
Scenario: TC_RHID_001 - Verify User should navigates to Hiring ID page from all pages
	Given I launch the Rock Interview application
	When I select the dashboard menu
	And I select the rock hiring id menu
	And I select the setup interview menu
	And I select the rock hiring id menu
	And I select the interviews menu
	And I select the rock hiring id menu
	And I select the membership menu
	And I select the rock hiring id menu
	And I select the video resume menu
	And I select the rock hiring id menu
	And I select the certificates menu
	And I select the rock hiring id menu
	And I select the jobs button from hamburger menu
	And I select the rock hiring id menu
	And I select the trainings menu
	And I select the rock hiring id menu
	And I select the mentors menu
	And I select the rock hiring id menu
	And I select the become a mentor menu
	And I select the settings menu
	And I select the FAQ menu
	And I select the rock hiring id menu
	And I select the invite friends button from hamburger menu
	And I select the rock hiring id menu
@RIAppMustpass
Scenario: TC_MP_SI_003 - verify JS/INT2  can schedule interview by skip the interviewer list 
	Given I launch the Rock Interview application
	When I select the setup interview menu
	And I Setup Mock Interview as Paid
@RIAppMustpass
Scenario: TC_MP_MENT_001 - Verify user should navigates mentor page from dashboard & Hamburger menu
	Given I launch the Rock Interview application
	When I select the mentors menu
@RIAppMustpass
Scenario: TC_MP_CER_001 & TC_MP_CER_003	& TC_MS_ADM_CE_03 & TC_MS_ADM_CE_05 Verify Certifiacte name in certifiacate tab from certifiacate page
	Given I open the RI Admin Page
	And I upload a Certificate for JS
	Given I launch the Rock Interview application
	When I select the certificates menu
	Then I verify the certificate name
@RIAppMustpass
Scenario: TC_MP_HBMN_002 - Verify JS should navigates  from Hamburger menu to all pages
	Given I launch the Rock Interview application
	When I select the dashboard menu
	And I select the setup interview menu
	And I select the interviews menu
	And I select the membership menu
	And I select the video resume menu
	And I select the rock hiring id menu
	And I select the certificates menu
	And I select the jobs button from hamburger menu
	And I select the trainings menu
	And I select the mentors menu
	And I select the become a mentor menu
	And I select the settings menu
	And I select the FAQ menu
	And I select the invite friends button from hamburger menu
	And I select the rate us button from hamburger menu
@RIAppMustpass
Scenario: TC_MP_AGC_008 - Verify user should view Admin added user in Group chat
     Given I open the RI Admin Page
     And I create the admin chat group
     And I add new user in created group
	   And Switch to Mobile
     And I verify admin added new user message in mobile app
@RIAppMustpass
Scenario: TC_MP_AGC_009 - Verify Admin removed user message should display in group chat detail page
     Given I open the RI Admin Page
     And I remove the chat user from group
	   And Switch to Mobile
     And I verify admin removed user message in mobile app  
@RIAppMustpass
Scenario: TC_MP_HBMN_004 - Verify INT should navigates from Hamburger menu to all pages
	Given I launch the Rock Interview application
	When I select the dashboard menu
	And I select the setup interview menu
	And I select the interviews menu
	And I select the membership menu
	And I select the video resume menu
	And I select the rock hiring id menu
	And I select the certificates menu
	And I select the jobs button from hamburger menu
	And I select the create training menu
	And I select the trainings menu
	And I select the mentors menu
	And I select the settings menu
	And I select the bank details button from hamburger menu
	And I select the FAQ menu
	And I select the invite friends button from hamburger menu
	And I select the rate us button from hamburger menu	
     
      ##############################22-3-2021##############################

@RIAppMustpass
Scenario: TC_MP_AGC_008 - Verify user should view Admin added user in Group chat
     Given I open the RI Admin Page
     And I select the group chat from admin
     And I verify the file size toast message
@RIAppMustpass
Scenario: TC_MS_ADM_PP_01 - Verify Admin able to view Requested , Rejected & not requested user in Jobseeker page
     Given I open the RI Admin Page
     And I select the JS profile side menu from admin
     Then I verify the role type field in JS profile page
@RIAppMustpass
Scenario: TC_MP_MENT_003 & TC_MP_MENT_006 - Verify interviewer details in mentor page 
	Given I launch the Rock Interview application
	And I select the mentors menu
	When I enter the skill in mentor search field
	Then I verify the mentor name , skill , exp and rating in mentor page
	And I verify the mentor current , previous company names and chat button in mentor page
@RIAppMustpass
Scenario: TC_MP_ADM_TECG_001 - Verify admin able to create technology 
	Given I open the RI Admin Page
	When Admin create Technology
@RIAppMustpass
Scenario: TC_MP_ADM_TECG_002 - Verify admin able to add skills in technolog/y 
	Given I open the RI Admin Page
	When Admin added skill in Technology Group	
@RIAppMustpass
Scenario: TC_MP_ADM_TECG_003 - Verify admin able to add sub technology in technology
	Given I open the RI Admin Page
	When Admin add sub technolgy in Technology Group	
@RIAppMustpass
Scenario: TC_MP_ADM_TECG_004 - Verify admin able to expand and collpse technology
	Given I open the RI Admin Page
	When Admin to expand and collapse technolgy in Technology Group	
@RIAppMustpass
Scenario: TC_MP_ADM_TECG_006 - Verify admin should able to edit sub technology and technology
	Given I open the RI Admin Page
	When Admin edit the sub technolgy and skill in Technology Group	
@RIAppMustpass
Scenario: TC_MP_ADM_TECG_007 - Verify admin should able to delete skills in technology group
	Given I open the RI Admin Page
	When Admin delete the skill in Technology Group
@RIAppMustpass
Scenario: TC_MP_ADM_TECG_008 - Verify admin  should able to delete subtechnology in technology group
	Given I open the RI Admin Page
	When Admin delete the sub technolgy in Technology Group
@RIAppMustpass
Scenario: TC_MP_ADM_TECG_009 - Verify admin should able to delete technology group
	Given I open the RI Admin Page
	When Admin delete the technolgy in Technology Group
        ############################################################################
@RIAppMustpass
Scenario: TC_MP_ADM_CHTR_001 - Verify Admin should able to delete messages in group chat 
     Given I open the RI Admin Page
     And I select the group chat from admin
     When I delete the admin message
#@RIAppMustpass
#Scenario: TC_MP_AGC_008 - Verify user should view Admin added user in Group chat
     #Given I open the RI Admin Page
     #And I select the group chat from admin
     #And I verify the file size toast message
@RIAppMustpass
Scenario: TC_MP_ADM_AGC_013 - verify admin able to delete group chat 
     Given I open the RI Admin Page
     When I delete the chat group from admin
@RIAppMustpass     
Scenario: TC_MP_ADM_AGC_010 & TC_MP_ADM_AGC_012 - verify chat badge  if there are any unread message from JS/INT available in group chat 
     Given I open the RI Admin Page
     When I verify the chat badge icon from admin
@RIAppMustPass
Scenario: TC_MP_ADM_AGC_002 & TC_MP_ADM_AGC_003 - verify admin able to search user with name / NO / Email id in both the tab & verify admin able to chat with JS /INT 
	Given I launch the Rock Interview application
	And I select the chat icon button from mobile
	And I message to admin
	And I open the RI Admin Page
	When I select the chat menu from admin
	And I search the JS profile with number from admin chat
	Then I verify the user send message from admin
@RIAppMustpass
Scenario: TC_MP_ADM_AGC_005 - verify admin able to created multipule group chat 
     Given I open the RI Admin Page
     When I create the multiple chat groups from admin chat
@RIAppMustpass
Scenario: TC_MP_ADM_AGC_006 & TC_MP_ADM_AGC_007 - verify admin able to edit group chat by adding js or remove JS , rename group chat name & verify admin able to send message in group chat 
     Given I open the RI Admin Page
     And I select the chat menu from admin
     When I edit the admin created group
     And I send the message to users from admin
@RIAppMustpass
Scenario: TC_MP_ADM_AGC_009 - verify group chat last message should display in list page  
     Given I open the RI Admin Page
     And I select the chat menu from admin
     When I verify the group last message from admin  
@RIAppMustpass
Scenario: TC_MS_ADM_UP_01 - verify from menu and Dashboard admin able to navigatee all pages
    Given I open the RI Admin Page
    When I select the users menu from admin
    And I select the interviews menu from admin
    And I select the trainings menu from admin
    And I select the JS profile side menu from admin
    And I select the bank menu from admin
    And I select the technologies menu from admin
    And I select the interviewlevels menu from admin
    And I select the ratings menu from admin
    And I select the Job Description Templates menu from admin
    And I select the chat menu from admin
    And I select the new notifications tab from admin
    And I select the certificates menu from admin  
@RIAppMustpass
Scenario: TC_MS_ADM_UP_03 - verify admin able to delete JS / INT 
     Given I open the RI Admin Page
     When I select the users menu from admin
     And I delete the JS number from admin user list  
@RIAppMustpass
Scenario: TC_MS_ADM_UP_04 - Verify Admin able to view searched user after search with Registration start date & Registration end date
     Given I open the RI Admin Page
     When I select the users menu from admin
     And I search profile with Reg start date and Reg end date from admin        
@RIAppMustpass
Scenario: TC_MS_ADM_UP_05 - verify admin able to Download JS/INT resume 
     Given I open the RI Admin Page
     When I select the users menu from admin
     And I download the JS resume from admin user list         