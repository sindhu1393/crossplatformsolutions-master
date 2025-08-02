@mustapassTest
Feature: Rock Enterprise 
Scenario: TC_MS_HI_003 - Verify login user with gold membership click on Video profile  upgrade hint box should display
    Given I get the Hiring ID from Rock Interview application
    And I Navigate to RockEnterprise Page
    And I login RE with Gold
    And I Launch the Rock Hiring ID page
    When I verify the upgrade hint box for RE profile with Gold user
@mustapassTest
Scenario: TC_MS_HI_002 - Verify user without login click on Video profile , Schedule Interview , Click and hire ,resume download ,download Report  , chat ,share , mail &  Favorite symbol button , hint box should display
	Given I get the Hiring ID from Rock Interview application
	And Switch to Browser
  And I Launch the Rock Hiring ID page
	Then I verify the RE guest user Hiring profile toast messages	
@mustapassTest
Scenario: TC_MS_HI_004 - Verify login user with silver membership click on Video profile , Click & hire, Schedule Interview, upgrade hint box should display
    Given I get the Hiring ID from Rock Interview application
    And I Navigate to RockEnterprise Page
    And I login RE with Silver
    And I Launch the Rock Hiring ID page
    When I verify the upgrade hint box for RE profile with Silver user
@mustapassTest
Scenario: TC_MP_JB_001 - verify the job count display in hamburger menu
	Given I launch the Rock Interview application
	When I verify the jobs from hamburger menu
@mustapassTest
Scenario: TC_MP_JB_008 - verify JS/INT can view complete details of GIG jobs in job detail page and list page  
	Given I Navigate to RockEnterprise Page
	And I login RE with Platinum
	And I post the Gig job from RE
	Given I launch the Rock Interview application
	When I select the jobs button from hamburger menu
	And I verify the Gig job details from jobs page
@mustapassTest
Scenario: TC_MP_JB_020 - Verify when user click on the apply button for Gig Jobs , Confirmation Popup should display
	Given I launch the Rock Interview application
	When I select the jobs button from hamburger menu
	Then I verify the Gig job apply confirmation message
@mustapassTest
Scenario: TC_MP_JB_009 - verify JS/INT can view complete details of fulltime jobs in job detail page and list page 
	Given I Navigate to RockEnterprise Page
	And I login RE with Platinum
	And I post the Full Time job from RE
	Given I launch the Rock Interview application
	When I select the jobs button from hamburger menu
	And I verify the Full Time job details from jobs page
@mustapassTest
Scenario: TC_MP_JB_019 - Verify Click on the Apply button for Full jobs, Confirmation Dialog box should display
	Given I launch the Rock Interview application
	When I select the jobs button from hamburger menu
	Then I verify the Full Time job apply confirmation message
@mustapassTest
Scenario: TC_MP_JB_010 - Verify user click on the website link and video link , link should open in an app browser and youtube
	Given I launch the Rock Interview application
	When I select the jobs button from hamburger menu
	And I select the website link and video in app browser
@mustapassTest
Scenario: TC_MP_JB_022 & TC_MP_JB_023 - Verify Confirmation Dialog Box Fuctionality In Job list page 
	Given I launch the Rock Interview application
	When I select the jobs button from hamburger menu
	Then I verify the jobs confirmation functionality	
@mustapassTest            
Scenario: TC_MS_REINT _007,TC_MS_REINT _020 verify employer can view users updated details ,
                   Verify the Js Resume and app skills should display in Profile details 
                  Given I launch the Rock Interview application 
                  And I Logged in with JS number
                  And App user Updated Profile details
                  When I Navigate to RockEnterprise Page
                  And I close the RE broucher popup
                  And I login RE with Platinum
                  And I search for profile with AppTest and Bangalore
                  Then Employer can view Appusers updated details
@mustapassTest    
Scenario: TC_MS_REINT _019 Verify Js Freelaancer profile should display when employer search with js skill & freelancer 
                  Given I Navigate to RockEnterprise Page
                  And I close the RE broucher popup
                  And I login RE with Platinum
                  And I search for profile with Linux Development and Bangalore
                  And RE Viewed Js Freelaancer profile
@mustapassTest                  
Scenario: TC_MS_REINT _012 verify employer able to view Job applied details
                  Given I Navigate to RockEnterprise Page
                  And   I close the RE broucher popup
                  And   I login RE with Platinum
                  And   I post the Gig job from RE
                  When I launch the Rock Interview application 
                  And I Logged in with JS number
                  And I verify the Gig job details from jobs page
                  And I Apply job in app
                  Then I Navigate to RockEnterprise Page
                  And I close the RE broucher popup
                  And   I login RE with Platinum
                  And Employer able to view Job applied details
@mustapassTest
  Scenario: TC_MS_REINT_005&TC_MP_CHTA_001 - verify employer can download Resume/report/audio files 
    Given I Navigate to RockEnterprise Page
    When I login RE with Platinum
    And I search for profile with Manual Testing and Bangalore
    And I Click to clk_prasadprofile button then Profile displayed
    And I download the RE profile resume
    And I Click to btn_fav_InterviewsList button then Interviews list displayed
    And I Click to btn_RE_report button then Successfully downloaded reports
@mustapassTest
Scenario: TC_MS_REINT_004 - Verify Employer able to chat to JS / int
	Given I Navigate to RockEnterprise Page
	And I login RE with Platinum
	And I search for profile with Linux Development and Bangalore
	And Employer send message to App user
@mustapassTest
Scenario: TC_MS_REINT_003 & TC_MS_ADM_INT_01 & TC_MS_ADM_INT_04 -	verify Employer able to Schedule interview to JS 
	Given I Navigate to RockEnterprise Page 
	And I login RE with Platinum 
	And I search for profile with Linux Development and Bangalore 
	And I schedulee the interview 
	And I open the RI Admin Page 
	And I search with JS number 
	And I assign the interviewer for interview
	And I complete the interview 
@mustapassTest
Scenario: TC_MP_WEB_JB_03 - Verify with skill search in jobs, page related jobs should display
	Given I Launch the WebApp Page
	And I close the how it helps popup
	And I Login with JS Number
	And I search for job with UX / UI Designer and Bangalore
@mustapassTest
Scenario: TC_MP_WEB_JB_01 - Verify JS/Int in empty search in Search Jobs tab,user should able to view latest 200 Jobs posted in Jobs page
	Given I Launch the WebApp Page
	And I close the how it helps popup
	And I Login with JS Number
	And I verify the Job count with logged in user
@mustapassTest
Scenario: TC_MP_WEB_JB_02 - Verify JS/INT in empty search in Search trainingstab,user should able to view latest 200 trainings posted in Trainings page
	Given I Launch the WebApp Page
	And I close the how it helps popup
	And I Login with JS Number
	And I verify the Training count with logged in user
@mustapassTest
Scenario: TC_MP_WEB_GU_01 - Verify in empty search in Search Jobs tab, guest user should able to view latest 200 Jobs posted in Jobs page
	Given I Launch the WebApp Page
	And I close the how it helps popup
	And I verify the Job count
@mustapassTest
Scenario: TC_MP_WEB_GU_02&TC_MP_WEB_TR_001 - Verify in empty search in Search trainingstab,guest user should able to view latest 200 trainings posted in Trainings page
	Given I Launch the WebApp Page
	And I close the how it helps popup
	And I verify the Training count
@mustapassTest
Scenario: TC_MS_REINT _001 - verify all profiles should display in RE after registration search with resume/app skill in find profiles page
	Given I Navigate to RockEnterprise Page
	And I login RE with Platinum
	And I search for profile with Linux Development and Bangalore 
	And I verify RE profile 
@mustapassTest
Scenario: TC_MS_ADM_PP_01 - Verify Admin able to view Requested , Rejected & not requested user in Jobseeker page
     Given I open the RI Admin Page
     And I select the JS profile side menu from admin
     Then I verify the role type field in JS profile page
@mustapassTest
Scenario: TC_MP_MENT_003 & TC_MP_MENT_006 - Verify interviewer details in mentor page 
	Given I launch the Rock Interview application
	And I select the mentors menu
	When I enter the skill in mentor search field
	Then I verify the mentor name , skill , exp and rating in mentor page
	And I verify the mentor current , previous company names and chat button in mentor page
@mustapassTest
Scenario: TC_MP_WEB_TR_003&005&TC_MP_ADM_AT_07 - Verify Admin automatically shared training for all technologies should display in JS All tab page
             Given I open the RI Admin Page
             When I Create the training
             Then I share the admin created training
             When I Launch the WebApp Page
             Then I close the how it helps popup
             And  I Login with JS Number
             And User navigated to Trainings page from side menu
             And I verify Admin Automatically shared training in JS All Tab
             And I View Int details in Website under trainer details
@mustapassTest
Scenario: TC_MP_ADM_TECG_001&TC_MP_ADM_TEC_001 - Verify admin able to create technology 
	Given I open the RI Admin Page
	When Admin create Technology
@mustapassTest
Scenario: TC_MP_ADM_TECG_002 - Verify admin able to add skills in technolog/y 
	Given I open the RI Admin Page
	When Admin added skill in Technology Group	
@mustapassTest
Scenario: TC_MP_ADM_TECG_003 - Verify admin able to add sub technology in technology
	Given I open the RI Admin Page
	When Admin add sub technolgy in Technology Group	
@mustapassTest
Scenario: TC_MP_ADM_TECG_004 - Verify admin able to expand and collpse technology
	Given I open the RI Admin Page
	When Admin to expand and collapse technolgy in Technology Group	
@mustapassTest
Scenario: TC_MP_ADM_TECG_006 - Verify admin should able to edit sub technology and technology
	Given I open the RI Admin Page
	When Admin edit the sub technolgy and skill in Technology Group	
@mustapassTest
Scenario: TC_MP_ADM_TECG_007 - Verify admin should able to delete skills in technology group
	Given I open the RI Admin Page
	When Admin delete the skill in Technology Group
@mustapassTest
Scenario: TC_MP_ADM_TECG_008 - Verify admin  should able to delete subtechnology in technology group
	Given I open the RI Admin Page
	When Admin delete the sub technolgy in Technology Group
@mustapassTest
Scenario: TC_MP_ADM_TECG_009 - Verify admin should able to delete technology group
	Given I open the RI Admin Page
	When Admin delete the technolgy in Technology Group
@mustapassTest
Scenario: TC_MP_ADM_CHTR_001 - Verify Admin should able to delete messages in group chat 
     Given I open the RI Admin Page
     And I select the group chat from admin
     When I delete the admin message
@mustapassTest
Scenario: TC_MP_ADM_AGC_013 - verify admin able to delete group chat 
     Given I open the RI Admin Page
     When I delete the chat group from admin
@mustapassTest  
Scenario: TC_MP_ADM_AGC_010 & TC_MP_ADM_AGC_012 - verify chat badge  if there are any unread message from JS/INT available in group chat 
     Given I open the RI Admin Page
     When I verify the chat badge icon from admin
@mustapassTest
Scenario: TC_MP_ADM_AGC_005 - verify admin able to created multipule group chat 
     Given I open the RI Admin Page
     When I create the multiple chat groups from admin chat
@mustapassTest
Scenario: TC_MP_ADM_AGC_006 & TC_MP_ADM_AGC_007 - verify admin able to edit group chat by adding js or remove JS , rename group chat name & verify admin able to send message in group chat 
     Given I open the RI Admin Page
     And I select the chat menu from admin
     When I edit the admin created group
     And I send the message to users from admin
@mustapassTest
Scenario: TC_MP_ADM_AGC_009 - verify group chat last message should display in list page  
     Given I open the RI Admin Page
     And I select the chat menu from admin
     When I verify the group last message from admin  
@mustapassTest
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
@mustapassTest
Scenario: TC_MS_ADM_UP_04 - Verify Admin able to view searched user after search with Registration start date & Registration end date
     Given I open the RI Admin Page
     When I select the users menu from admin
     And I search profile with Reg start date and Reg end date from admin        
@mustapassTest
Scenario: TC_MS_ADM_UP_05 - verify admin able to Download JS/INT resume 
     Given I open the RI Admin Page
     When I select the users menu from admin
     And I download the JS resume from admin user list 
@mustapassTest
Scenario: TC_MP_ADM_AGC_002 & TC_MP_ADM_AGC_003 - verify admin able to search user with name / NO / Email id in both the tab & verify admin able to chat with JS /INT 
	Given I launch the Rock Interview application
	And I select the chat icon button from mobile
	And I message to admin
	And I open the RI Admin Page
	When I select the chat menu from admin
	And I search the JS profile with number from admin chat
	Then I verify the user send message from admin
@mustapassTest         
Scenario: TC_MS_ADM_PP_04&TC_MS_ADM_PP_06 - verify admin able to view and edit JS details&verify admin able to view and edit  int detail                                                           
               Given I open the RI Admin Page
               And Admin edit JS profile details
@mustapassTest        
Scenario: TC_MS_ADM_PP_06 - verify admin able to view and edit  int detail              
               Given I open the RI Admin Page
               And Admin edit INT profile details
@mustapassTest
Scenario: TC_MS_ADM_UP_03 - verify admin able to delete JS / INT 
     Given I open the RI Admin Page
     When I select the users menu from admin
     And I delete the JS number from admin user list
@mustapassTest
Scenario: TC_RESK_001 - Verify after login to app profile should dispslay as JS bydefault with Uploaded details in profile page
           Given I Navigate to RockEnterprise Page 
           And I login RE with Platinum 
           And I upload the details in reskilling page
           And I launch the Rock Interview application
           And I Logged in with JS number
           And I Enter static OTP as 890483
           And I validate the reskilling details in app profile page
@mustapassTest
Scenario: TC_RESK_005&006&TC_MS_ADM_INT_07 - verify user able to schedule free interview after employer schedule interview           
        Given I Navigate to RockEnterprise Page
        And I login RE with Platinum 
        And I upload the details in reskilling page
        And I Re scheduleee the interview
        And I launch the Rock Interview application
        And I Logged in with JS number
        And I Enter static OTP as 890483
        And I Setup Mock Interview as Free
        And I Logout from RI Application
        And I open the RI Admin Page
        And I search with JS number
        And I assign the interviewer for interview
        And I complete the interview 
        And I launch the Rock Interview application
        And I Logged in with INT number
        And I Enter static OTP as 385621
        And I submit the Feedback	
@mustapassTest
Scenario: TC_RESK_007&008 - verify int should able to suggest training to Employer's users 
                  Given I launch the Rock Interview application
                  And I Shared the one to one training
                  And I Logout from RI Application
                  And I open the RI Admin Page
                  And Admin Approve and Complete the training
                  And I launch the Rock Interview application
                  And I Logged in with JS number
                  And I Enter static OTP as 890483 
                  And I view INT One to One Trainings
                  And I register the int training from app
@mustapassTest
Scenario: TC_RESK_009 - verify int able to view employer user registration details  
                Given I Navigate to RockEnterprise Page 
                And I login RE with Platinum 
                And I verify the register details in reskilling page
@mustapassTest
Scenario: TC_RESK_002&003&004 - Verify Employer schedued interviews should display in interviews page 
           Given I Navigate to RockEnterprise Page 
           And I login RE with Platinum 
           And I upload the details in reskilling page
           And I Re scheduleee the interview
           When I open the RI Admin Page
           And I search with JS number
           And I assign the interviewer for interview
           Then I launch the Rock Interview application
           And I verify the Employer scedule interview details
           And I download the resume for employer scedule interview
@mustapassTest
Scenario: TC_RESK_002&003&004 - Verify Employer schedued interviews should display in interviews page 
          Given I launch the Rock Interview application
          And I cancel the employer scedule interview  	
@mustapassTest   
Scenario: TC_MP_MB_0012 - Verify user upgrade standard to premium plan , remaining interviews & days should add upgrade 
     Given I launch the Rock Interview application
     And I select the standard membership
     And I verify the interviews count for standardplan
     And I select the upgrade membership
     And I verify the interviews count for premiumplan