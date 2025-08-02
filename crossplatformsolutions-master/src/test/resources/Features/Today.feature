@mustapassTest
Feature: RI - 05
Scenario: TC_MP_TS_002 - 'Verify skip button user will navigate to login page 
    Given I launch the Rock Interview application
    Then I validate txt_Videoprofile value as Introducing Video Profile then image should display
    And I Click on txt_skip button then txt_skip_Field1
    Then I validate txt_copyright value as Copyright @ 2020 Rock Interview. All Rights Reserved. then txt_copyright_Field2
@mustpassTest
Scenario: TC_MP_TS_002 - 'Verify skip button user will navigate to login page
    Given I launch the Rock Interview application
    And I Click on txt_Next button then peer to peer screen
    And I Click on txt_skip button then txt_skip_Field1
    Then I validate txt_copyright value as Copyright @ 2020 Rock Interview. All Rights Reserved. then txt_copyright_Field2
@mustpassTest
Scenario: TC_MP_TS_002 - 'Verify skip button user will navigate to login page    
    Given I launch the RocInterview application
    And I Click on txt_Next button then peer to peer screen
    And I Click on txt_Next button then jobsscreen
    And I Click on txt_skip button then txt_skip_Field1
   Then I validate txt_copyright value as Copyright @ 2020 Rock Interview. All Rights Reserved. then txt_copyright_Field2
@mustpassTest
Scenario: TC_MP_TS_002 - 'Verify skip button user will navigate to login page    
    Given I launch the Rock Interview application
    Then I validate txt_Videoprofile value as Introducing Video Profile then image should display
    And I Click on txt_Next button then peer to peer screen
    And I Click on txt_Next button then jobsscreen
    And I Click on txt_Next button then mentorscreen
    And I Click on txt_Next button then chatscreen
    And I Click on txt_done button then txt_done_Field1
@mustpassTest
Scenario: TC_MP_TS_003 - 'verify click on Done buton user will navigate to Login page 
    Given I launch the Rock Interview application
    Then I validate txt_Videoprofile value as Introducing Video Profile then image should display
    And I Click on txt_Next button then peer to peer screen
    And I Click on txt_Next button then jobsscreen
    And I Click on txt_Next button then mentorscreen
    And I Click on txt_Next button then chatscreen
    And I Click on txt_done button then txt_done_Field1
   Then I validate txt_copyright value as Copyright @ 2020 Rock Interview. All Rights Reserved. then txt_copyright_Field2
@mustpassTest   
Scenario: TC_MP_LP_003&TC_MP_OTP_002 - 'verify term and condition  funtionality  in Login & OTP verification page
  Given I launch the Rock Interview application
  And I Click on clk_TourSkip button then navigates to login page
  And I Click on btn_Terms button then btn_Terms_Field1
  Then I validate txt_Terms value as Terms and Conditions then txt_Terms_Field1
  And I Click on clk_back buton then clk_back_Field1
  Given I Relaunch the Rock Interview application
  And I Enter txt_EnterMobileNumber as 8095283666 then mobile number should display
  And I Click on btn_next button then btn_next_field1
  And I wait for next step 3000 milli seconds
  And I Click on btn_Terms button then btn_Terms_Field1
  Then I validate txt_Terms value as Terms and Conditions then txt_Terms_Field1
@mustpassTest   
Scenario: TC_MP_LP_002 - 'verify Login page funtionality
    Given I launch the Rock Interview application
    And I Click on txt_skip button then txt_skip_Field1
    And I Click on txt_enter button then txt_enter_Field1
    When I Enter txt_enter as 779496938 then txt_enter_Field2
    And I Click on btn_next button then btn_next_field1
    Then I validate txt_validnumber value as txt_validnumber_Field1 then txt_validnumber_Field2
    When I Enter txt_enter as 4639921020 then txt_enter_Field2
    Then I validate txt_validnumber value as txt_validnumber_Field1 then txt_validnumber_Field2
    When I Enter txt_enter as ..../ then txt_enter_Field2
    Then I validate txt_validnumber value as txt_validnumber_Field1 then txt_validnumber_Field2
    When I Enter txt_enter as 46399210201 then user should not able to enter 11 numbers
    When I Enter txt_enter as 8095283666 then mobile number should display
    And I Click on btn_next button then otp verificationpage
    And I Enter static OTP as txt_INT_EnterOTP_Field1
    And I validate txt_dashboard_header value as Dashboard then txt_dashboard_header_Field1 
@MustPass 
Scenario: TC_MP_OTP_003 - 'Verify Resend OTP Functionality
   Given I launch the Rock Interview application
   And I Click on clk_TourSkip button then navigates to login page
   When I Enter txt_EnterMobileNumber as 8095283666 then mobile number should display
   And I Click on btn_next button then otp verificationpage
   And I wait for next step 3000 milli seconds
   And I Click on btn_resend button then btn_resend_Field1
@MustPass
Scenario: TC_MP_OTP_004	- 'verify Edit Mobile number funtionality
  Given I launch the Rock Interview application 
	When I Click on TourSkip button then User should navigate to login page 
	And I Enter txt_MobileNumber as 8095283666 then Entered number should reflect
	And I Click on btn_next button then otp verificationpage
	And I wait for next step 3000 milli seconds
	And I Click on btn_editNumber button then btn_editNumber_Field1
	And I Verify txt_MobileNumber is Exist then Previously entered mobile number should display	
@MustPass
Scenario: TC_MP_OTP_005	- 'verify error toast message should display when user enter wrong OTP
  Given I launch the Rock Interview application 
	When I Click on TourSkip button then User should navigate to login page  
	And I Enter txt_MobileNumber as 8095283666 then Entered number should reflect
	And I Click on btn_next button then otp verificationpage
	And I Enter static OTP as txt_EnterOTP_Field3
	And I Verify toast_InvalidOTP is Exist then toast should display	
@MustPass	
Scenario: TC_MP_OTP_006	- 'verify otp should be verified & navigated to Profile page'
  Given I launch the Rock Interview application 
	When I Click on TourSkip button then User should navigate to login page  
	And I Enter txt_MobileNumber as 8095283666 then Entered number should reflect
	And I Click on btn_next button then otp verificationpage
	And I Enter static OTP as txt_INT_EnterOTP_Field1
	And I Verify txt_Profile is Exist then User should able to enter details
	And I validate txt_Profile value as Profile then Profile text should display
@MustPass	
Scenario: TC_MP_OTP_007  - 'veriy after otp varification Old user navigate to Dashboard  page
    Given I launch the Rock Interview application 
    And I Click on txt_skip button then txt_skip_Field1
    And I Click on txt_enter button then number
    When I Enter txt_enter as 8095283666 then mobile number should display
    And I Click on btn_next button then otp verificationpage
    And I Enter static OTP as txt_INT_EnterOTP_Field1
   And I validate txt_dashboard_header value as Dashboard then txt_dashboard_header_Field1
@mustpassTest
Scenario: TC_MP_PP_002  - 'verify user should save details in Profile page
  Given I launch the Rock Interview application 
	And I Click on btn_menu button then btn_Menu_Field1
	And I Click on clk_editimage button then clk_editimage_Field1
	And I Enter txt_Name as Divya then txt_Name_Field2
	And I Enter txt_Email as sami.divya96@gmail.com then txt_Email_Field2
  #	Years
	And I Click on txt_Years button then popup should display
	And I Click on clk_2yrs button then clk_2yrs_Field1
	And I Click on clk_OK button then clk_OK_Field1
  And I Click on clk_ExpMonths button then Popup should display 
	And I Click on select_2Months button then months should be selcted	
	And I Click on clk_OK button then clk_OK_Field1
  # Technologies
	And I Click on clk_Technologies button then popup should display
	And I Click on select_AdvJava button then Skill should be selected
	And I Click on tech_Confirm button then tech_Confirm_Field1
  #	Checkboxes
	And I Click on clk_Freelancing button then clk_checkbox_Field1
	And I Click on clk_JAP button then clk_checkbox_Field1
	And I Click on clk_Working button then clk_checkbox_Field1
  #	Additional Details
	And I Click on clk_Additional Details button then Additional details tab should display
	And I Click on clk_JobChange button then clk_JobChange_Field1
	And I Click on clk_Notice Period button then clk_Notice Period_Field1
	And I Click on clk_1Month button then clk_1Month_Field1
	And I Click on clk_OK button then clk_OK_Field1 
	And I Enter txt_CurrentCompany as txt_CurrentCompany_Field1 then txt_CurrentCompany_Field2
	And I Enter txt_PreferredCompany as Rock then Entered text should reflect
  #	Current Location
	And I Click on clk_CurrentLocation button then popup should dsplay
	And I Click on clk_Bangalore button then clk_Bangalore_Field1
	And I Click on clk_OK button then clk_OK_Field1
  #	Preferred Location
	And I Click on clk_PreferredLocation button then Popup shoul display
	And I Click on clk_Chennai button then Location should be selected
	And I Click on clk_OK button then clk_OK_Field1
	And I Enter txt_Designation as Tester then Text should display
  # Current CTC
	And I Click on clk_CCTC button then Popupshould display
	And I Click on select_CCTC button then select_CCTC_Field1
	And I Click on clk_OK button then clk_OK_Field1
  #	Expected CTC
	And I Click on clk_ECTC button then Popup should display
	And I Click on Select_ECTC button then Selected value should display
	And I Click on clk_OK button then clk_OK_Field1
	And I Enter txt_Qualification as Btech then txt_Qualification_Field2
	And I Enter txt_PreviousCompany as txt_CurrentCompany_Field1 then txt_CurrentCompany_Field2
	And I Click on clk_Save button then clk_Save_Field1 
@mustpassTest
Scenario: TC_MP_PP_003  -  'verify user should edit details in Profile page
  Given I launch the Rock Interview application 
	And I Click on clk_Menu button then clk_Menu_Field1
	And I Click on clk_editimage button then clk_editimage_Field1
	And I Enter txt_Name as Divya then txt_Name_Field2
	And I Enter txt_Email as sami.divya96@gmail.com then txt_Email_Field2
  #	Years
	And I Click on txt_Years button then popup should display
	And I Click on clk_2yrs button then clk_2yrs_Field1
	And I Click on clk_OK button then clk_OK_Field1
  #	Months
	And I Click on clk_ExpMonths button then Popup should display 
	And I Click on select_2Months button then months should be selcted	
	And I Click on clk_OK button then clk_OK_Field1
  #	Technologies
	And I Click on clk_Technologies button then popup should display
	And I Click on select_AdvJava button then Skill should be selected
	And I Click on tech_Confirm button then tech_Confirm_Field1
  #	Checkboxes
	And I Click on clk_Freelancing button then clk_checkbox_Field1
	And I Click on clk_JAP button then clk_checkbox_Field1
	And I Click on clk_Working button then clk_checkbox_Field1
  #	Additional Details
	And I Click on clk_Additional Details button then Additional details tab should display
	And I Click on clk_JobChange button then clk_JobChange_Field1
	And I Click on clk_Notice Period button then clk_Notice Period_Field1
	And I Click on clk_1Month button then clk_1Month_Field1
	And I Click on clk_OK button then clk_OK_Field1 	
	And I Enter txt_CurrentCompany as txt_CurrentCompany_Field1 then txt_CurrentCompany_Field2
	And I Enter txt_PreferredCompany as Rock then Entered text should reflect
	#	Current Location
	And I Click on clk_CurrentLocation button then popup should dsplay
	And I Click on clk_Bangalore button then clk_Bangalore_Field1
	And I Click on clk_OK button then clk_OK_Field1
  # Preferred Location
	And I Click on clk_PreferredLocation button then Popup shoul display
	And I Click on clk_Chennai button then Location should be selected
	And I Click on clk_OK button then clk_OK_Field1
	And I Enter txt_Designation as Tester then Text should display
  # Current CTC
	And I Click on clk_CCTC button then Popupshould display
	And I Click on select_CCTC button then select_CCTC_Field1
	And I Click on clk_OK button then clk_OK_Field1
  #	Expected CTC
	And I Click on clk_ECTC button then Popup should display
	And I Click on Select_ECTC button then Selected value should display
	And I Click on clk_OK button then clk_OK_Field1
	And I Enter txt_Qualification as Btech then txt_Qualification_Field2
	And I Enter txt_PreviousCompany as txt_CurrentCompany_Field1 then txt_CurrentCompany_Field2
	And I Click on clk_Save button then clk_Save_Field1 
@mustpassTest     
Scenario: TC_MP_BAM_002 - 'Verify click on the apply button user navigate to Verification page
    Given I launch the Rock Interview application
    When I Click on btn_Menu button then btn_menu_Field1
    And I Click on clk_BecomeMentor button then User should navigate to become a mentor page
    And I Click on txt_apply button then txt_apply_Field1 
    And I Click on txt_Years button then popup should display
	  And I Click on clk_2yrs button then clk_2yrs_Field1
	  And I Click on clk_OK button then clk_OK_Field1
    And I Click on clk_ExpMonths button then Popup should display 
	  And I Click on select_2Months button then months should be selcted	
	  And I Click on clk_OK button then clk_OK_Field1
    And I Click on clk_Technologies button then popup should display
	  And I Click on select_AdvJava button then Skill should be selected
	  And I Click on tech_Confirm button then tech_Confirm_Field1
	  And I Click on btn_AvailableTime_Morning button then btn_AvailableTime_Morning_Field1
	  And I Click on btn_AvailableTime_Afternoon buttin then btn_AvailableTime_Afternoon_Field2
	  And I Enter txt_CurrentCompany as txt_CurrentCompany_Field1 then txt_CurrentCompany_Field2 
	  And I Enter txt_PreviousCmpy as txt_PreviousCmpy_Field1 then txt_PreviousCmpy_Field2
	  And I Click on clk_Save button then clk_Save_Field1
@mustpassTest     	
Scenario: TC_MP_DB_002 - 'verify user able to navigate to all the page 
  Given I launch the Rock Interview application
	Then I Click on clk_Menu button then clk_Menu_Field1 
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
@mustpassTest  	
Scenario: TC_MP_SI_001 - 'verify JS/INT2  can schedule free interview
      Given I launch the Rock Interview application
	    When I Click on btn_Menu button then btn_menu_Field1
     And I Click on clk_SetupInterview button then clk_Setup Interview_Field1 
     And I validate txt_setupinterview_header value as txt_setupinterview_header_Field2 then txt_setupinterview_header_Field1 
     And I Click on clk_Setupint_Tech button then clk_Setupint_Tech_Field1
     And I Click on select_AdvJava button then Skill should be selected
		  And I Click on btn_Setupint_skill_confirm button then btn_Setupint_skill_confirm_Field1
		  And I Click on clk_Setupint_Intlevel button then clk_Setupint_Intlevel_Field1
		  And I Click on btn_Setupint_Intlevel_select button then btn_Setupint_Intlevel_select_Field1
		  And I Click on btn_Setupint_Intlevel_ok button then btn_Setupint_Intlevel_ok_Field1
		  And I Click on btn_Setupinterview_Next button then btn_Setupinterview_Next_Field1
    And I Click on btn_popup_Free button then btn_popup_Free_Field1 
    And I validate txt_Date&Time value as txt_Date&Time_Field2 then txt_Date&Time_Field1
     And I Click on select_Date&Time button then select_Date&Time_Field1
     And I wait for next step 3000 milli seconds
     And I Click on btn_Date&Time_Next button then btn_Date&Time_Next_Field1
     And I validate txt_InterviewConfirmation_Header value as txt_InterviewConfirmation_Header_Field2 then txt_InterviewConfirmation_Header_Field1
     And I Click on btn_InterviewConfirmation_ScheduleInterview button then btn_InterviewConfirmation_ScheduleInterview_Field1
	   And I validate txt_Interviews value as txt_Interviews_Field2 then txt_Interviews_Field1
@mustpassTest  	     
Scenario: TC_MP_SI_002  - 'verify JS/INT2 can schedule paid interview'
      Given I launch the Rock Interview application 
	    When I Click on btn_Menu button then btn_menu_Field1
     And I Click on clk_SetupInterview button then clk_Setup Interview_Field1 
     And I validate txt_setupinterview_header value as txt_setupinterview_header_Field2 then txt_setupinterview_header_Field1 
     And I Click on clk_Setupint_Tech button then clk_Setupint_Tech_Field1
     And I Click on select_AdvJava button then Skill should be selected
		  And I Click on btn_Setupint_skill_confirm button then btn_Setupint_skill_confirm_Field1
		  And I Click on clk_Setupint_Intlevel button then clk_Setupint_Intlevel_Field1
		  And I Click on btn_Setupint_Intlevel_select button then btn_Setupint_Intlevel_select_Field1
		  And I Click on btn_Setupint_Intlevel_ok button then btn_Setupint_Intlevel_ok_Field1
		  And I Click on btn_Setupinterview_Next button then btn_Setupinterview_Next_Field1
		  And I Click on btn_SetupInterview_Skip button then user should skip the Interviwer selction
		  And I validate txt_Date&Time value as txt_Date&Time_Field2 then txt_Date&Time_Field1
		  And I Click on select_Date&Time button then select_Date&Time_Field1
      And I Click on btn_Date&Time_Next button then btn_Date&Time_Next_Field1
      And I validate txt_InterviewConfirmation_Header value as txt_InterviewConfirmation_Header_Field2 then txt_InterviewConfirmation_Header_Field1
      And I Click on btn_InterviewConfirmation_ScheduleInterview button then btn_InterviewConfirmation_ScheduleInterview_Field1
      And I Select the payment
       And I wait for next step 3000 milli seconds
     And I validate txt_Interviews value as txt_Interviews_Field2 then txt_Interviews_Field1     
@mustpassTest   
Scenario: TC_MP_JB_006 -'verify when user click on the drop down from job list page user navigates to job details 
    Given I launch the Rock Interview application 
    And I Click on clk_Menu button then clk_Menu_Field1
    And I Click on clk_Jobs button then clk_Jobs_Field2
    And I Click on clk_dropdown button then clk_dropdown_Field1
    #And I validate clk_CompanyDetails value as clk_CompanyDetails_Field1 then clk_CompanyDetails_Field2
    And I Click on clk_JobDetails button then clk_JobDetails_Field1
    #And I validate clk_JobDetails value as clk_JobDetails_Field1 then clk_JobDetails_Field2
@mustpassTest
Scenario: TC_MP_JB_017 -'Verify User should able to search job with Skills / Technology in Search bar in Job list page
    Given I launch the Rock Interview application 
    And I Click on clk_Jobs button then clk_Jobs_Field2
    And I Click on clk_Search button then clk_Search_Field1
    And I Enter clk_Search as Manual Testing then txt_ManualTesting_Field2
    And I Click on txt_Manual button then Skill should reflect in search
    And I validate txt_ManualTesting value as txt_ManualTesting_Field1 then txt_ManualTesting_Field2
#@mustpassTest
#Scenario: TC_MP_JB_013 -	'verify JS/INT can Apply to the both gig / fulltime jobs
  #Given I Relaunch the Rock Interview application 
  #And I Click on clk_Jobs button then clk_Jobs_Field1
  #And I Click on clk_Apply button then clk_Apply_Field1
  #And I validate txt_Toast_Jobs value as Job applied successfully
@mustpassTest 
Scenario: TC_MP_JB_014 -	'verify JS/INT can share gigs/full time jobs/ JOD jobs from job list through social media
  Given I launch the Rock Interview application 
	And I Click on clk_Jobs button then clk_Jobs_Field1
	And I Click on clk_Share button then clk_Share_Field1
	And I Click on clk_Gmail button then clk_Gmail_Field1
	And I Click on txt_Mail button then Cursor should display
	And I Enter txt_Mail as prabhavathi.v@rockinterview.in then txt_Mail_Field2
	And I Click on clk_Send button then clk_Send_Field1 	     
#	     