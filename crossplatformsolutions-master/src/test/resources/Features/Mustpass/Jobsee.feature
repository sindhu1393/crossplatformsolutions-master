@mustapassTest
Feature: Mustpass
Scenario: TC_MP_TS_002 - 'Verify skip button user will navigate to login page    
    Given I launch the Rock Interview application
    Then I validate txt_Videoprofile value as Introducing Video Profile then image should display
    And I Click on txt_Next button then peer to peer screen
    And I Click on txt_Next button then jobsscreen
    And I Click on txt_Next button then mentorscreen
    And I Click on txt_Next button then chatscreen
    And I Click on txt_done button then txt_done_Field1
@mustapassTest
Scenario: TC_MP_TS_003 - 'verify click on Done buton user will navigate to Login page 
    Given I launch the Rock Interview application
    Then I validate txt_Videoprofile value as Introducing Video Profile then image should display
    And I Click on txt_Next button then peer to peer screen
    And I Click on txt_Next button then jobsscreen
    And I Click on txt_Next button then mentorscreen
    And I Click on txt_Next button then chatscreen
    And I Click on txt_done button then txt_done_Field1
   Then I validate txt_copyright value as Copyright @ 2020 Rock Interview. All Rights Reserved. then txt_copyright_Field2
@mustapassTest
Scenario: TC_MP_LP_003&TC_MP_OTP_002 - 'verify term and condition  funtionality in Login & OTP verification page
  Given I launch the Rock Interview application
  And I Click on clk_TourSkip button then navigates to login page
  And I Click on btn_Terms button then btn_Terms_Field1
  Then I validate txt_Terms value as Terms and Conditions then txt_Terms_Field1
  And I Click on clk_back buton then clk_back_Field1
  And I Enter txt_EnterMobileNumber as 8095283666 then mobile number should display
  And I Click on btn_next button then btn_next_field1
  And I wait for next step 3000 milli seconds
  And I Click on btn_Terms button then btn_Terms_Field1
  Then I validate txt_Terms value as Terms and Conditions then txt_Terms_Field1
@mustapassTest  
Scenario: TC_MP_LP_002 - 'verify Login page funtionality
    Given I launch the Rock Interview application
    And I Click on txt_skip button then txt_skip_Field1
    And I Click on txt_enter button then txt_enter_Field1
    When I Enter txt_EnterMobileNumber as 779496938 then mobile number should display
    And I Click on btn_next button then btn_next_field1
    Then I validate txt_validnumber value as txt_validnumber_Field1 then txt_validnumber_Field2
    When I Enter txt_EnterMobileNumber as 4639921020 then mobile number should display
    Then I validate txt_validnumber value as txt_validnumber_Field1 then txt_validnumber_Field2
    When I Enter txt_EnterMobileNumber as ..../ then mobile number should display
    Then I validate txt_validnumber value as txt_validnumber_Field1 then txt_validnumber_Field2
    When I Enter txt_EnterMobileNumber as 46399210201 then mobile number should display
    When I Enter txt_EnterMobileNumber as 8095283666 then mobile number should display
    And I Click on btn_next button then otp verificationpage
    And I Enter static OTP as txt_INT_EnterOTP_Field1 
@mustapassTest
Scenario: TC_MP_OTP_003 - 'Verify Resend OTP Functionality
   Given I launch the Rock Interview application
   And I Click on clk_TourSkip button then navigates to login page
   When I Enter txt_EnterMobileNumber as 8095283666 then mobile number should display
   And I Click on btn_next button then otp verificationpage
   And I wait for next step 3000 milli seconds
   And I Click on btn_resend button then btn_resend_Field1
@mustapassTest
Scenario: TC_MP_OTP_004	- 'verify Edit Mobile number funtionality
  Given I launch the Rock Interview application 
	When I Click on TourSkip button then User should navigate to login page 
	And I Enter txt_EnterMobileNumber as 8095283666 then mobile number should display
	And I Click on btn_next button then otp verificationpage
	And I wait for next step 3000 milli seconds
	And I Click on btn_editNumber button then btn_editNumber_Field1
	And I Verify txt_MobileNumber is Exist then Previously entered mobile number should display	
@mustapassTest
Scenario: TC_MP_OTP_005	- 'verify error toast message should display when user enter wrong OTP
  Given I launch the Rock Interview application 
	When I Click on TourSkip button then User should navigate to login page  
	And I Enter txt_EnterMobileNumber as 8095283666 then mobile number should display
	And I Click on btn_next button then otp verificationpage
	And I Enter static OTP as txt_EnterOTP_Field3
	And I Verify toast_InvalidOTP is Exist then toast should display	
@mustapassTest
Scenario: TC_MP_OTP_006	- 'verify otp should be verified & navigated to Profile page'
  Given I launch the Rock Interview application 
	When I Click on TourSkip button then User should navigate to login page  
	And I Enter txt_EnterMobileNumber as 8095283666 then mobile number should display
	And I Click on btn_next button then otp verificationpage
	And I Enter static OTP as txt_INT_EnterOTP_Field1
	And I Verify txt_Profile is Exist then User should able to enter details
	And I validate txt_Profile value as Profile then Profile text should display
@mustapassTest
Scenario: TC_MP_OTP_007  - 'veriy after otp varification Old user navigate to Dashboard  page
    Given I launch the Rock Interview application 
    And I Click on txt_skip button then txt_skip_Field1
    And I Click on txt_enter button then number
    When I Enter txt_EnterMobileNumber as 8095283666 then mobile number should display
    And I Click on btn_next button then otp verificationpage
    And I Enter static OTP as txt_INT_EnterOTP_Field1
   And I validate txt_dashboard_header value as Dashboard then txt_dashboard_header_Field1
@mustapassTest
Scenario: TC_MP_PP_002  - 'verify user should save details in Profile page
  Given I launch the Rock Interview application 
	And I have saved the details in profile page
	And I Edit the details in profile page 
@mustapassTest
Scenario: TC_MP_BAM_002&003&004&TC_MP_PP_004&TC_MP_WEB_LU_01&02 - Verify user can submit all details from verfication page
   Given I launch the Rock Interview application
   And I request for Rolechange
   And I validate the edited profile details from Verification page
   And I Launch the WebApp Page
	 And I close the how it helps popup
	 And I Login with JS Number  
	 And I verify the App details in webapp
@mustapassTest 	
Scenario: TC_MP_DB_002 - 'verify user able to navigate to all the page 
  Given I launch the Rock Interview application
	And I Click on clk_Menu button then clk_Menu_Field1 
	And I Click on clk_Dashboard button then Dashboard page should display 
	And I Click on clk_Menu button then clk_Menu_Field1 
	And I Click on clk_VideoResume button then clk_VideoResume_Field1 
	And I Click on clk_Menu button then clk_Menu_Field1 
	And I Click on clk_SetupInterview button then clk_Setup Interview_Field1 
	And I Click on clk_Menu button then clk_Menu_Field1 
	And I Click on clk_Jobs button then clk_Jobs_Field1 
	And I Click on clk_Menu button then clk_Menu_Field1
	And I Click on clk_Trainings button then clk_Trainings_Field1 
	And I Click on clk_Menu button then clk_Menu_Field1
	And I Click on clk_Interviews button then clk_Interviews_Field1 
	And I Click on clk_Menu button then clk_Menu_Field1
	And I Click on clk_Membership button then clk_Membership_Field1 
	And I Click on clk_Menu button then clk_Menu_Field1 
	And I Click on clk_Settings button then clk_Settings_Field1 
	And I Click on clk_Menu button then clk_Menu_Field1 
	And I Click on clk_FAQ button then clk_FAQ_Field1 
	And I Click on clk_Menu button then clk_Menu_Field1 
	And I Click on clk_InviteFriend button then clk_InviteFriends_Field1 
	And I Click on clk_Menu button then clk_Menu_Field1 
	And I Click on clk_VideoImage button then clk_VideoImage_Field1 
	And I Click on clk_Menu button then clk_Menu_Field1
	And I Click on clk_editimage button then clk_editimage_Field1 
@mustapassTest 	
Scenario: TC_MP_SI_001&TC_MP_SCI_002&TC_MS_ADM_INT_03 - 'verify JS/INT2  can schedule free interview
   Given I launch the Rock Interview application
   And I Setup Mock Interview as Free
   And I verify the scheduled interviews in app interviews page
   And I open the RI Admin Page
   And I select the interviews menu from admin
   And I search with JS number
   And I verify the interview details in Admin
@mustapassTest 	     
Scenario: TC_MP_SI_002&TC_MP_SCI_003&TC_MS_REINT _006 - 'verify JS/INT2 can schedule paid interview'
      Given I launch the Rock Interview application
      And I Setup Mock Interview as Paid
      And I verify the scheduled interviews in app interviews page 
      And I open the RI Admin Page
      And I assign the interviewer for interview
      And I complete the interview
      And I Navigate to RockEnterprise Page
      And I close the RE broucher popup
      And I login RE with Platinum
      And I search for profile with Linux Development and Bangalore
      And Employer can view JS interview
@mustapassTest
Scenario: TC_MP_SCI_004 - Verify JS/INT2 can view  Interviewer skipped Interview details Schedule tab
           Given I launch the Rock Interview application
	         And I Setup Mock Interview as Paid
           And I verify the scheduled interviews in app interviews page
@mustapassTest
Scenario: TC_RHID_004&005 - Verify user can schedule paid interview from Hiring Id page
          Given I launch the Rock Interview application 
          And I Select the Scedule Interview button from hiring id page 
          And I Scedule Interview from hiring id as Paid
@mustapassTest  
Scenario: TC_MP_JB_006 -'verify when user click on the drop down from job list page user navigates to job details 
    Given I launch the Rock Interview application
    And I verify the jobs drop down from job list page
@mustapassTest
Scenario: TC_MP_JB_017 -'Verify User should able to search job with Skills / Technology in Search bar in Job list page
    Given I launch the Rock Interview application 
    And I Click on clk_Jobs button then clk_Jobs_Field2
    And I Click on clk_Search button then clk_Search_Field1
    And I Enter clk_Search as Manual Testing then txt_ManualTesting_Field2
    And I Click on txt_Manual button then Skill should reflect in search
    And I validate txt_ManualTesting value as txt_ManualTesting_Field1 then txt_ManualTesting_Field2
@mustapassTest
Scenario: TC_MP_JB_013&TC_MP_WEB_JB_04 -	'verify JS/INT can Apply to the both gig / fulltime jobs
  Given I launch the Rock Interview application
  And I Click on clk_Jobs button then clk_Jobs_Field2
  And I verify the jobs confirmation functionality
  And I Launch the WebApp Page
	And I close the how it helps popup
	And I Login with JS Number  
	And I verify the job applied text in webapp
@mustapassTest
Scenario: TC_MP_JB_014 -	'verify JS/INT can share gigs/full time jobs/ JOD jobs from job list through social media
  Given I launch the Rock Interview application 
	And I Click on clk_Jobs button then clk_Jobs_Field1
	And I Click on clk_Share button then clk_Share_Field1
	And I Click on clk_Gmail button then clk_Gmail_Field1
	And I Enter txt_gmail_recipient as Sai.p@rockinterview.in then txt_gmail_recipient_Field2
	And I Click on clk_Send button then clk_Send_Field1 
@mustapassTest
Scenario: TC_MP_IF_001 TC_MP_IF_002 - verify user able to share through all social media  
	Given I launch the Rock Interview application
	When I select the invite friends button from hamburger menu
	And I invite the friends through gmail
@mustapassTest
Scenario: TC_MP_HP_001 - verify click on help icon admin number and info mail details should display 
	Given I launch the Rock Interview application
	Then I verify the help functionality
@mustapassTest
Scenario: TC_MP_RU_001 - Click on the Rate US user should navigate to Play store 
	Given I launch the Rock Interview application
	When I select the rate us button from hamburger menu
@mustapassTest
Scenario: TC_MP_AGC_012 - Verify when user left the gropup , User name has left the conversation message should dispaly in INT& Admin group chat details page
  Given I open the RI Admin Page
  And I create the admin chat group with add jobseeker
  Given I launch the Rock Interview application
  And I left the Groupchat
  Given I open the RI Admin Page
  Then I validate the user left in Adminchat  
@mustapassTest
Scenario: TC_RHID_001 - Verify User should navigates to Hiring ID page from all pages
	Given I launch the Rock Interview application
	And I select the dashboard menu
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
@mustapassTest
Scenario: TC_MP_MENT_001 - Verify user should navigates mentor page from dashboard & Hamburger menu
	Given I launch the Rock Interview application
	And I select the mentors menu
@mustapassTest
Scenario: TC_MP_CER_001&003&TC_MS_ADM_CE_03&05 Verify Certifiacte name in certifiacate tab from certifiacate page
	Given I open the RI Admin Page
	And I upload a Certificate for JS
	Given I launch the Rock Interview application
	And  I select the certificates menu
	And I verify the certificate name
@mustapassTest
Scenario: TC_MP_HBMN_002 - Verify JS should navigates from Hamburger menu to all pages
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
@mustapassTest
Scenario: TC_Must_MB_001 - verify user able to take Standard plan
	Given I launch the Rock Interview application
	When I select the membership menu
	And I select the standard membership
@mustapassTest
Scenario: TC_Must_MB_002 - verify the Interview count in standard plan when free  interview is available
	Given I launch the Rock Interview application
	When I select the membership menu
	And I verify the interviews count when free interview is available
@mustapassTest
Scenario: TC_Must_MB_003&04 - verify the Interview count in standard plan when free  interview is availed
	Given I launch the Rock Interview application
	When I select the membership menu
	And I Setup Mock Interview as Membership Interview
	And I verify the interviews count when free interview is availed
	And I Setup Mock Interview as Membership Interview
@mustapassTest
Scenario: TC_Must_MB_010&TC_MP_MB_011 - verify user can Upgrade plan when standard plan is available
	   Given I launch the Rock Interview application
	   When I select the membership menu
	   And I select the upgrade membership
     And I Setup Mock Interview as Membership Interview
@mustapassTest
Scenario: TC_MP_SCI_005 - verify JS/INT2  can view Membership interview in Schedule tab           
           Given I launch the Rock Interview application
           And I Setup Mock Interview as Membership Interview
           And I verify the scheduled interviews in app interviews page
@mustapassTest
Scenario: TC_RHID_006 - Verify user can schedule  interview membership Interview from Hiring Id page
           Given I launch the Rock Interview application 
           And I Select the Scedule Interview button from hiring id page 
           And I Scedule Interview from hiring id as Membership Interview 
@mustapassTest 
Scenario: TC_MP_SCI_006 - Veiry Employer scheduled interview details in scheduled tab
     Given I Navigate to RockEnterprise Page
     And I login RE with Platinum 
     And I search for profile with Linux Development and Bangalore 
	   And I schedulee the interview
	   When I open the RI Admin Page 
	   And I search with JS number 
	   And I assign the interviewer for interview
	   And I complete the interview 
	   And I launch the Rock Interview application
	   And I verify the Employer scedule interview details   
@mustapassTest
Scenario: TC_MP_SCI_008&009&TC_MP_REP_002&TC_MS_ADM_INT_05&TC_MS_ADM_INT_08 - verify JS/INT2  able to give feedback on completed interview 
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
         And I verify the hint text from feedback page
         And I open the RI Admin Page
         And I select the interviews menu from admin
         And I search with JS number
         And I verify the short feedback in Admin
@mustapassTest
Scenario: TC_MP_CER_0010 - Verify user should able to download single certifiacte multiple times
       Given I open the RI Admin Page
       When I upload a Certificate for JS
       And I launch the Rock Interview application
       And I select the certificates menu
       Then I download the certificates multiple times
@mustapassTest
Scenario: TC_MP_CER_0011 - Verify User should able to downlaod multiple certifiactes mutliple times
       Given I open the RI Admin Page
       When I upload a Certificate for JS
       And I upload a Certificate for JS
       And I upload a Certificate for JS
       And I launch the Rock Interview application
       And I select the certificates menu
       Then I download the certificates multiple times
@mustapassTest
Scenario: TC_MP_AGC_007&010 - Verify User should able to chat with other users and admin from Group chat details page
       Given I open the RI Admin Page
       And I create the admin chat group
       And I launch the Rock Interview application
       And I send messages to other users
@mustapassTest
Scenario: TC_MP_JB_003&018 - verify jobs should display in job list page when skills are not present in jobs page 
    Given I launch the Rock Interview application
    And I verify the jobs count and job share from job list page
@mustapassTest     
Scenario: TC_MP_E/A CHT_009	- Verify Employer should able to block INT/JS
         Given I Navigate to RockEnterprise Page
         And I login RE with Platinum
         And I search for profile with Linux Development and Bangalore
         And Employer send message to mobile user
         And Employer blocked the user
         And I launch the Rock Interview application
         And I Logged in with JS number 
         And I View Employer Blocked text in RI Chat
@mustapassTest
Scenario: TC_RHID_008 - Verify User should Share  Hiring ID by  any social media and after click on link user able to view user  profile in enterprise 
          Given I launch the Rock Interview application
          And I shared the hiring id from hiring id page   
@mustapassTest 
Scenario: TC_MP_MOTO_0010 - Verify chat blink should display in all pages when message/Attachment/Link  send in members chat
             Given I launch the Rock Interview application
             And I verify the chat blink in all pages 
@mustapassTest        
Scenario: TC_MS_ADM_PP_03 - Verify Admin should able to Reject role change requested user
            Given I open the RI Admin Page
            And I upload the JS resume from admin page
            And I launch the Rock Interview application
            And I request for Rolechange
            And I open the RI Admin Page
            And I Reject the Rolechange Request
@mustapassTest
Scenario: TC_RHID_002 - Verify Hring id should be unique for different users
        Given I launch the Rock Interview application 
        And I verify the rock hiring ids 