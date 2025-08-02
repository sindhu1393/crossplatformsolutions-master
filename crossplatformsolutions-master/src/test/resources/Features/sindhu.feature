@mustapassTest
Feature: RI - Mustpass
#Scenario: TC_MP_TS_002 - 'Verify skip button user will navigate to login page 
    #Given I launch the Rock Interview application
    #Then I validate txt_Videoprofile value as Introducing Video Profile then image should display
    #And I Click on txt_skip button then txt_skip_Field1
    #Then I validate txt_copyright value as Copyright @ 2020 Rock Interview. All Rights Reserved. then txt_copyright_Field2
#@mustpassTest
#Scenario: TC_MP_TS_002 - 'Verify skip button user will navigate to login page
    #Given I launch the Rock Interview application
    #And I Click on txt_Next button then peer to peer screen
    
    #And I Click on txt_skip button then txt_skip_Field1
    #Then I validate txt_copyright value as Copyright @ 2020 Rock Interview. All Rights Reserved. then txt_copyright_Field2
#@mustpassTest
#Scenario: TC_MP_TS_002 - 'Verify skip button user will navigate to login page    
    #Given I launch the RocInterview application
    #And I Click on txt_Next button then peer to peer screen
    #And I Click on txt_Next button then jobsscreen
    #And I Click on txt_skip button then txt_skip_Field1
   #Then I validate txt_copyright value as Copyright @ 2020 Rock Interview. All Rights Reserved. then txt_copyright_Field2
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
   #Technologies
	And I Click on clk_Technologies button then popup should display
	And I Click on select_AdvJava button then Skill should be selected
	And I Click on tech_Confirm button then tech_Confirm_Field1
  #	Checkboxes
	And I Click on clk_Freelancing button then clk_checkbox_Field1
	And I Click on clk_JAP button then clk_checkbox_Field1
	And I Click on clk_Working button then clk_checkbox_Field1
  	#Additional Details
	And I Click on clk_Additional Details button then Additional details tab should display
	And I Click on clk_JobChange button then clk_JobChange_Field1
	And I Click on clk_Notice Period button then clk_Notice Period_Field1
	And I Click on clk_1Month button then clk_1Month_Field1
	And I Click on clk_OK button then clk_OK_Field1 
	And I Enter txt_CurrentCompany as txt_CurrentCompany_Field1 then txt_CurrentCompany_Field2
	And I Enter txt_PreferredCompany as Rock then Entered text should reflect
  	#Current Location
	And I Click on clk_CurrentLocation button then popup should dsplay
	And I Click on clk_Bangalore button then clk_Bangalore_Field1
	And I Click on clk_OK button then clk_OK_Field1
  	#Preferred Location
	And I Click on clk_PreferredLocation button then Popup shoul display
	And I Click on clk_Chennai button then Location should be selected
	And I Click on clk_OK button then clk_OK_Field1
	And I Enter txt_Designation as Tester then Text should display
   #Current CTC
	And I Click on clk_CCTC button then Popupshould display
	And I Click on select_CCTC button then select_CCTC_Field1
	And I Click on clk_OK button then clk_OK_Field1
  	#Expected CTC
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
  	#Years
	And I Click on txt_Years button then popup should display
	And I Click on clk_2yrs button then clk_2yrs_Field1
	And I Click on clk_OK button then clk_OK_Field1
  	#Months
	And I Click on clk_ExpMonths button then Popup should display 
	And I Click on select_2Months button then months should be selcted	
	And I Click on clk_OK button then clk_OK_Field1
  	#Technologies
	And I Click on clk_Technologies button then popup should display
	And I Click on select_AdvJava button then Skill should be selected
	And I Click on tech_Confirm button then tech_Confirm_Field1
  	#Checkboxes
	And I Click on clk_Freelancing button then clk_checkbox_Field1
	And I Click on clk_JAP button then clk_checkbox_Field1
	And I Click on clk_Working button then clk_checkbox_Field1
  	#Additional Details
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
   #Preferred Location
	And I Click on clk_PreferredLocation button then Popup shoul display
	And I Click on clk_Chennai button then Location should be selected
	And I Click on clk_OK button then clk_OK_Field1
	And I Enter txt_Designation as Tester then Text should display
   #Current CTC
	And I Click on clk_CCTC button then Popupshould display
	And I Click on select_CCTC button then select_CCTC_Field1
	And I Click on clk_OK button then clk_OK_Field1
  	#Expected CTC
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
    And I validate clk_CompanyDetails value as clk_CompanyDetails_Field1 then clk_CompanyDetails_Field2
    And I Click on clk_JobDetails button then clk_JobDetails_Field1
    And I validate clk_JobDetails value as clk_JobDetails_Field1 then clk_JobDetails_Field2
@mustpassTest
Scenario: TC_MP_JB_017 -'Verify User should able to search job with Skills / Technology in Search bar in Job list page
    Given I launch the Rock Interview application 
    And I Click on clk_Jobs button then clk_Jobs_Field2
    And I Click on clk_Search button then clk_Search_Field1
    And I Enter clk_Search as Manual Testing then txt_ManualTesting_Field2
    And I Click on txt_Manual button then Skill should reflect in search
    And I validate txt_ManualTesting value as txt_ManualTesting_Field1 then txt_ManualTesting_Field2
@mustpassTest
Scenario: TC_MP_JB_013 -	'verify JS/INT can Apply to the both gig / fulltime jobs
  Given I Relaunch the Rock Interview application 
  And I Click on clk_Jobs button then clk_Jobs_Field1
  And I Click on clk_Apply button then clk_Apply_Field1
  And I validate txt_Toast_Jobs value as Job applied successfully
@mustpassTest 
Scenario: TC_MP_JB_014 -	'verify JS/INT can share gigs/full time jobs/ JOD jobs from job list through social media
  Given I launch the Rock Interview application 
	And I Click on clk_Jobs button then clk_Jobs_Field1
	And I Click on clk_Share button then clk_Share_Field1
	And I Click on clk_Gmail button then clk_Gmail_Field1
	And I Click on txt_Mail button then Cursor should display
	And I Enter txt_Mail as prabhavathi.v@rockinterview.in then txt_Mail_Field2
	And I Click on clk_Send button then clk_Send_Field1 	
@mustpassTest
Scenario: TC_Must_MB_001 - verify user able to take Standard plan
	Given I launch the Rock Interview application
	When I select the membership menu
	And I select the standard membership
@mustpassTest
Scenario: TC_Must_MB_002 - verify the Interview count in standard plan when free  interview is available
	Given I launch the Rock Interview application
	When I select the membership menu
	And I verify the interviews count when free interview is available	
@mustpassTest
Scenario: TC_Must_MB_010 - verify user can Upgrade plan when standard plan is available
	Given I launch the Rock Interview application
	When I select the membership menu
	And I select the upgrade membership
@mustpassTest
Scenario: TC_MP_IF_001 TC_MP_IF_002 - verify user able to share through all social media  
	Given I launch the Rock Interview application
	When I select the invite friends button from hamburger menu
	And I invite the friends through gmail
@mustpassTest
Scenario: TC_MP_HP_001 - verify click on help icon admin number and info mail details should display 
	Given I launch the Rock Interview application
	Then I verify the help functionality
@mustpassTest
Scenario: TC_MP_RU_001 - Click on the Rate US user should navigate to Play store 
	Given I launch the Rock Interview application
	When I select the rate us button from hamburger menu
@mustpassTest
Scenario: TC_Must_MB_003 - verify the Interview count in standard plan when free  interview is availed
	Given I launch the Rock Interview application
	When I select the membership menu
	And I verify the interviews count when free interview is availed


            ###########################INT###################################

@mustpassTest     
Scenario: TC_MP_MN_005 - 'verify Int able to cancel  JS/INT2  interview from Assigned(mentor) tab'
      Given I launch the Rock Interview application 
      And I Click on clk_Menu button then clk_Menu_Field1
      #And I Click on clk_SetupInterview button then clk_Setup Interview_Field1 
      #And I validate txt_setupinterview_header value as txt_setupinterview_header_Field2 then txt_setupinterview_header_Field1 
      #And I Click on clk_Setupint_Tech button then clk_Setupint_Tech_Field1
      #And I Click on select_AdvJava button then Skill should be selected
#		  And I Click on btn_Setupint_skill_confirm button then btn_Setupint_skill_confirm_Field1
#		  And I Click on clk_Setupint_Intlevel button then clk_Setupint_Intlevel_Field1
#		  And I Click on btn_Setupint_Intlevel_select button then btn_Setupint_Intlevel_select_Field1
#		  And I Click on btn_Setupint_Intlevel_ok button then btn_Setupint_Intlevel_ok_Field1
#		  And I Click on btn_Setupinterview_Next button then btn_Setupinterview_Next_Field1
#		  And I Click on btn_SetupInterview_Skip button then user should skip the Interviwer selction
#		  And I validate txt_Date&Time value as txt_Date&Time_Field2 then txt_Date&Time_Field1
#		  And I Click on select_Date&Time button then select_Date&Time_Field1
      #And I Click on btn_Date&Time_Next button then btn_Date&Time_Next_Field1
      #And I Click on btn_Date&Time_Next button then btn_Date&Time_Next_Field1
      #And I validate txt_InterviewConfirmation_Header value as txt_InterviewConfirmation_Header_Field2 then txt_InterviewConfirmation_Header_Field1
      #And I Click on btn_InterviewConfirmation_ScheduleInterview button then btn_InterviewConfirmation_ScheduleInterview_Field1terviewConfirmation_ScheduleInterview_Field1
      #And I validate txt_Interviews value as txt_Interviews_Field2 then txt_Interviews_Field1	erviews value as txt_Interviews_Field2 then txt_Interviews_Field1      
      And I Click on clk_Interviews button then clk_Interviews_Field1 
      And I Click on clk_CANCEL buttoon then popup should display
	    And I Click on clk_YES button then cancel popup should display
	    And I validate clk_Cancelled value as Cancelled then interview status changed should dispay as cancel
@MustPass
Scenario: TC_MP_MN_004	-'verify Int able to download js resume from Assigned(mentor) tab' 
    Given I launch the Rock Interview application
    When I Click on btn_Menu button then btn_menu_Field1
		And I Click on clk_Interviews button then clk_Interviews_Field1  
    And I Click on clk_Resume button then resume should download
	  And I Click on clk_Download button then the resume downloaded sucessfully messsage should dispay
	  And I Verify txt_Downloaded Sucessfully is Exist then text should display
@MustPass
Scenario: TC_MP_MN_007 -	'verify Int able to give feedback on completed interview'
    Given I launch the Rock Interview application 
		When I Click on btn_Menu button then btn_menu_Field1
		And I Click on clk_Interviews button then clk_Interviews_Field1 
		And I Click on clk_Feedback button then clk_Feedback_Field1
		And I Click on clk_Yourfeedback button then clk_Yourfeedback_Field1
		And I Click on rate_Analytical button then select_rating_Field1
	  And I Click on rate_Domain button then select_rating_Field1
		And I Click on rate_Technical button then select_rating_Field1
		And I Click on rate_Communication button then select_rating_Field1
		And I Click on rate_Attitude button then select_rating_Field1
		And I Enter txt_enterFeedback as txt_enterFeedback_Field1 then txt_enterFeedback_Field2
		And I Enter enter_Areasimproment as enter_Areasimproment_Field1 then enter_Areasimproment_Field2
		And I Click on clk_Submit button then clk_Submit_Field1 
		And I validate txt_feedbacktoast text value as Thank you for submitting feedback should display
	  And I validate txt_enterFeedback value as Good in basics. Improve more then Submitted feedback should display
	 Then I validate enter_Areasimproment value as Learn advanced concepts and improve communication then Submitted data should display
@mustpassTest 	 
Scenario: TC_MP_MB_004  - 'Verify Standard plan user should scheduled interview
      Given I launch the Rock Interview application 
	    And I Click on clk_Menu button then clk_Menu_Field1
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
      And I Click on btn_InterviewConfirmation_ScheduleInterview button then btn_InterviewConfirmation_ScheduleInterview_Field1terviewConfirmation_ScheduleInterview_Field1
      And I validate txt_Interviews value as txt_Interviews_Field2 then txt_Interviews_Field1	 
@mustpassTest     
Scenario: TC_MP_CT_002 - 'verify Js/Int can create training without attachments
    Given I launch the Rock Interview application 
    When I Click on btn_Menu button then btn_menu_Field1
    And I Click on clk_Trainings button then clk_Trainings_Field1
    And I Click on btn_training_AddTraining button then user navigated create training page
    And I Enter txt_training_Title as txt_training_title_Field1 then txt_training_title_Field2
    And I Click on txt_training_Skill button then Skills dropdown displayed
    And I Click on select_AdvJava button then User selected skill
    And I Click on btn_training_skill_confirm button then Confirm button selected
    And I Enter txt_training_description as txt_training_description_Field1 then txt_training_description_Field2
    And I Click on btn_training_next button then user navigated add topics page
    #Topic1
    And I Click on btn_training_addTopic button then Add topic popup display
    And I Enter txt_training_Title as txt_training_topic_Field2 then txt_training_topic_Field1
    And I Enter txt_training_duration as txt_training_time_Field2 then txt_training_time_Field1
    And I Enter txt_training_price as txt_training_price_Field2 then txt_training_price_Field1
    And I Click on btn_training_add button then btn_training_Save_Field1
    #Topic2
    And I Click on btn_training_addTopic button then Add topic popup display
    And I Enter txt_training_Title as Topic2 then txt_training_topic_Field1
    And I Enter txt_training_duration as txt_training_time_Field2 then txt_training_time_Field1
    And I Enter txt_training_price as txt_training_price_Field2 then txt_training_price_Field1
    And I Click on btn_training_add button then btn_training_Save_Field1
    And I Click on btn_training_next button then user navigated add attachments page
    And I Click on btn_training_backtolist button then user navigated My Trainings (Mentor) page
@mustpassTest
Scenario: TC_MP_MT_003 - 'verify  training details  in created training detail page as per post a training with attachments & topics
    Given I launch the Rock Interview application   
    When I Click on btn_Menu button then btn_menu_Field1
    And I Click on clk_Trainings button then clk_Trainings_Field1
    And I Click on filter_all button then Filter dropdwon should display
    And I Click on clk_created button then user should navigate to created traings list page
    And I Click on btn_Setupint_Intlevel_ok button then filter dropdown should close
    And I Click on btn_trainingSuggested_arrow button then user navigated suggested training detail page
    And I validate tr_topic value as Topic1 then Topic1 should display
    And I validate tr_hours value as 5 Hrs then 5 Hrs should display
@mustpassTest
Scenario: TC_MP_MT_008 - 'Verify Int able to suggest training to all after one to one share
    Given I launch the Rock Interview application
    When I Click on btn_Menu button then btn_menu_Field1
    And I Click on clk_Trainings button then clk_Trainings_Field1
    And I Click on btn_training_shareToAll button then btn_training_shareToAll_Field1
    And I Click on btn_training_share_ok button then btn_training_share_ok_Field1
@mustpassTest
Scenario: TC_MP_MT_004 - 'verify  training details  in created training detail page as per post a training without attachments & topics
    Given I launch the Rock Interview application
    When I Click on btn_Menu button then btn_menu_Field1
    And I Click on clk_Trainings button then clk_Trainings_Field1
    And I Click on btn_training_AddTraining button then user navigated create training page
    And I Enter txt_training_Title as No Details then txt_training_title_Field2
    And I Click on txt_training_Skill button then Skills dropdown displayed
    And I Click on select_AdvJava button then User selected skill
    And I Click on btn_training_skill_confirm button then Confirm button selected
    And I Enter txt_training_description as txt_training_description_Field1 then txt_training_description_Field2
    And I Click on btn_training_next button then user navigated add topics page
    And I Click on txt_back button then user should navigates to Traianing details page
    And I Click on btn_menu button then menu should display
    And I Click on btn_trainings button then user navigates training details page
    And I Click on filter_all button then Filter dropdwon should display
    And I Click on clk_created button then user should navigate to created traings list page
    And I Click on btn_Setupint_Intlevel_ok button then filter dropdown should close
    And I Click on btn_trainingSuggested_arrow button then user navigated suggested training detail page
    And I validate tr_notopics value as No Topics available then No Topics available should display
    And I Click on tr_attch button then attchments list should expnad
    And I validate tr_noattachements value as No Attachments available then No Attachments available should display
@mustpassTest
Scenario: TC_MP_MT_006 - 'verify int can edit training in My trainings page
    Given I launch the Rock Interview application 
    When I Click on btn_Menu button then btn_menu_Field1
    And I Click on clk_Trainings button then clk_Trainings_Field1
    And I Click on filter_all button then Filter dropdwon should display
    And I Click on clk_created button then user should navigate to created traings list page
    And I Click on btn_Setupint_Intlevel_ok button then filter dropdown should close
    And I Click on btn_trainingSuggested_arrow button then user navigated suggested training detail page
    And I Click on btn_tredit button then user navigates to edit training deatils page
    And I validate txt_edittrainings value as Edit Training then Edit Training text should display
    #Edit
    And I Enter txt_training_Title as AfterEdit then txt_training_title_Field2
    And I Enter txt_training_description as This is for automationpurpose after edit then This is for automationpurpose after edit should display
    And I Click on tr_update button then user navigated add topics page
    And I validate edit_toast value as Training updated successfully then Training updated successfully text should display 
@mustpassTest    
Scenario: TC_MP_MT_010 - 'Verify trainer details should display in training details page as per  INT updated  details 
    Given I launch the Rock Interview application
    And I Click on btn_dashboard_Trainings button then user navigates training details page
    And I Click on btn_training_suggetsedPage button then user navigated suggested training list page
    And I Click on btn_trainingSuggested_arrow button then user navigated suggested training detail page
    And I Click on btn_trainingSuggested_trainerDetails button then Trainer Details displayed
    Then I validate txt_trainerDetails_Name value as Name then Trainer name field displayed
@mustpassTest     
Scenario: TC_MP_TS_001 -'verify JS/INT is able to share training from training list page through social media
            Given I launch the Rock Interview application 
            When I Click on btn_Menu button then btn_menu_Field1
            And I Click on clk_Trainings button then clk_Trainings_Field1
            When I Click on btn_training_share button then btn_training_share_Field1
            And I Click on btn_trainingshare_gmail button then btn_trainingshare_gmail_Field1
            And I Enter txt_gmail_recipient as gandhamchandana@gmail.com then txt_gmail_recipient_Field2
            Then I Click on btn_gmail_send button then btn_gmail_send_Field1
@mustpassTest
Scenario: TC_MP_E/A CHT_002  -'verify JS/INT can chat with admin from Employers chat list page
           Given I launch the Rock Interview application 
           When I Click on clk_Chaticon button then clk_Chaticon_Field1
           And I Click on clk_Employer button then clk_Employer_Field1 
           And I Click on clk_AdminChat button then clk_AdminChat_Field1
           And I Enter txt_App_Admin_Textbox as Hi then txt_App_Admin_Textbox_Field1
           And I Click on btn_App_Admin_Enter button then btn_App_Admin_Enter_Field1
           Then I Click on btn_App_Admin_BackArrow button then btn_App_Admin_BackArrow_Field1
@mustpassTest
Scenario: TC_MP_E/A CHT_003  -'verify JS/INT can chat with Employers from Employers chat page
          Given I launch the Rock Interview application
          When I Click on clk_Chaticon button then clk_Chaticon_Field1
          And I Click on clk_Employer button then clk_Employer_Field1 
          And I Click on btn_App_EmployerchatTab button then btn_App_EmployerchatTab_Field1
          And I Enter txt_App_Admin_Textbox as Hi then txt_App_Admin_Textbox_Field1
          And I Click on btn_Employer_Enter button then btn_Employer_Enter_Field1
          Then I Click on btn_App_Admin_BackArrow button then btn_App_Admin_BackArrow_Field1 
@mustpassTest
Scenario: TC_MP_E/A CHT_004   -'Verify click on employer avatar in Employer chat list page employer detail popup should display
         Given I launch the Rock Interview application 
         And I Click on clk_Chaticon button then clk_Chaticon_Field1
         And I Click on clk_Employer button then clk_Employer_Field1 
         And I Click on btn_Employer_Avatar button then btn_Employer_Avatar_Field1
         And I Verify btn_Employer_Avatar_details is Exist then btn_Employer_Avatar_details_Field1
@mustpassTest
Scenario: TC_MP_E/A CHT_007  -'verify click on  website link/video link , link should open in inapp/video should display in youtube
         Given I launch the Rock Interview application 
         And I Click on clk_Chaticon button then clk_Chaticon_Field1
         And I Click on clk_Employer button then clk_Employer_Field1 
         And I Click on btn_Employer_Avatar button then btn_Employer_Avatar_Field1
         And I Click on btn_Avatar_Website_Link button then btn_Avatar_Website_Link_Field1
         And I Click on btn_Avatar_Website_Link_Close button then btn_Avatar_Website_Link_Close_Field1
         And I Click on btn_Avatar_Video_Link button then btn_Avatar_Video_Link_Field1
         Then I Click on btn_Avatar_Website_Link_Close button then btn_Avatar_Website_Link_Close_Field1
         And I Click on btn_Employer_Avatar button then pass
@mustpassTest
Scenario: TC_MP_E/A CHT_008  -  'Verify INT/JS should able to block Employer
        Given I launch the Rock Interview application 
        When I Click on clk_Chaticon button then clk_Chaticon_Field1
          And I Click on clk_Employer button then clk_Employer_Field1 
          And I Click on btn_App_EmployerchatTab button then btn_App_EmployerchatTab_Field1
        And I Click on btn_Employer_Block button then btn_Employer_Block_Field1
        And I Click on btn_Employer_Block_Confirm button then btn_Employer_Block_Confirm_Field1
        Then I Click on btn_App_Admin_BackArrow button then btn_App_Admin_BackArrow_Field1  
@mustpassTest
Scenario: TC_MP_AGC_001 - 'verify when user click on chat icon in any page user navigates to chat home page'
Given I launch the rock interview application
And I Click on clk_Dashboard button then clk_Dashboard_Field1
And I Click on clk_Chaticon button then clk_Chaticon_Field1
And I Click on btn_Menu button then btn_Menu_Field1
And I Click on clk_VideoResume button then clk_VideoResume_Field1 
And I Click on clk_Chaticon button then clk_Chaticon_Field1 
And I Click on btn_Menu button then btn_Menu_Field1
And I Click on clk_SetupInterview button then clk_Setup Interview_Field1
And I Click on clk_Chaticon button then clk_Chaticon_Field1  
And I Click on btn_Menu button then btn_Menu_Field1
And I Click on clk_Jobs button then clk_Jobs_Field1 
And I Click on clk_Chaticon button then clk_Chaticon_Field1 
And I Click on btn_Menu button then btn_Menu_Field1
And I Click on clk_Trainings button then clk_Trainings_Field1
And I Click on clk_Chaticon button then clk_Chaticon_Field1 
And I Click on btn_Menu button then btn_Menu_Field1
And I Click on clk_Interviews button then clk_Interviews_Field1 
And I Click on clk_Chaticon button then clk_Chaticon_Field1
And I Click on btn_Menu button then btn_Menu_Field1
And I Click on clk_Membership button then clk_Membership_Field1
And I Click on clk_Chaticon button then clk_Chaticon_Field1
And I Click on btn_Menu button then btn_Menu_Field1
And I Click on btn_Createtraining button then btn_Createtraining_field1
And I Click on clk_Chaticon button then clk_Chaticon_Field1
And I Click on btn_Menu button then btn_Menu_Field1 
And I Click on btn_Banks button then btn_Banks_Field1
And I Click on clk_Chaticon button then clk_Chaticon_Field1
And I Click on btn_Menu button then btn_Menu_Field1 
And I Click on clk_Settings button then clk_Settings_Field1
And I Click on clk_Chaticon button then clk_Chaticon_Field1
And I Click on btn_Menu button then btn_Menu_Field1 
And I Click on clk_FAQ button then clk_FAQ_Field1
And I Click on clk_Chaticon button then clk_Chaticon_Field1
And I Click on btn_Menu button then btn_Menu_Field1  
And I Click on clk_InviteFriend button then clk_InviteFriends_Field1 
And I Click on clk_Chaticon button then clk_Chaticon_Field1  
@mustpassTest
Scenario: TC_MP_BD_001 - verify INT able to enter Bank details 
	Given I launch the Rock Interview application
	When I select the bank details button from hamburger menu
	And I fill the bank details
@mustpassTest
Scenario: TC_MP_BD_002 - verify INT able to edit Bank details 
	Given I launch the Rock Interview application
	When I select the bank details button from hamburger menu
	And I update the bank details
     ####################Ent&Web#############################################

@mustpassTest	     
Scenario: TC_MS_HI_003 - Verify login user with gold membership click on Video profile  upgrade hint box should display
    Given I get the Hiring ID from Rock Interview application
    And I Navigate to RockEnterprise Page
    And I login RE with Gold
    And I Launch the Rock Hiring ID page
    When I verify the upgrade hint box for RE profile with Gold user
@mustpassTest
Scenario: TC_MS_HI_002 - Verify user without login click on Video profile , Schedule Interview , Click and hire ,resume download ,download Report  , chat ,share , mail &  Favorite symbol button , hint box should display
	Given I get the Hiring ID from Rock Interview application
	And Switch to Browser
    And I Launch the Rock Hiring ID page
	Then I verify the RE guest user Hiring profile toast messages	
@mustpassTest
Scenario: TC_MS_HI_004 - Verify login user with silver membership click on Video profile , Click & hire, Schedule Interview, upgrade hint box should display
    Given I get the Hiring ID from Rock Interview application
    And I Navigate to RockEnterprise Page
    And I login RE with Silver
    And I Launch the Rock Hiring ID page
    When I verify the upgrade hint box for RE profile with Silver user
@mustpassTest
Scenario: TC_MP_JB_001 - verify the job count display in hamburger menu
	Given I launch the Rock Interview application
	When I verify the jobs from hamburger menu
@mustpassTest
Scenario: TC_MP_JB_008 - verify JS/INT can view complete details of GIG jobs in job detail page and list page  
	Given I Navigate to RockEnterprise Page
	And I login RE with Platinum
	And I post the Gig job from RE
	Given I launch the Rock Interview application
	When I select the jobs button from hamburger menu
	And I verify the Gig job details from jobs page
@mustpassTest
Scenario: TC_MP_JB_020 - Verify When user click on the apply button for Gig Jobs , Confirmation Popup should display
	Given I launch the Rock Interview application
	When I select the jobs button from hamburger menu
	Then I verify the Gig job apply confirmation message
@mustpassTest
Scenario: TC_MP_JB_009 - verify JS/INT can view complete details of fulltime jobs in job detail page and list page 
	Given I Navigate to RockEnterprise Page
	And I login RE with Platinum
	And I post the Full Time job from RE
	Given I launch the Rock Interview application
	When I select the jobs button from hamburger menu
	And I verify the Full Time job details from jobs page
@mustpassTest
Scenario: TC_MP_JB_019 - Verify Click on the Apply button for Full jobs, Confirmation Dialog box should display
	Given I launch the Rock Interview application
	When I select the jobs button from hamburger menu
	Then I verify the Full Time job apply confirmation message
@mustpassTest
Scenario: TC_MP_JB_010 - Verify user click on the website link and video link , link should open in an app browser and youtube
	Given I launch the Rock Interview application
	When I select the jobs button from hamburger menu
	And I select the website link and video in app browser
@mustpassTest
Scenario: TC_MP_JB_022 & TC_MP_JB_023 - Verify Confirmation Dialog Box Fuctionality In Job list page 
	Given I launch the Rock Interview application
	When I select the jobs button from hamburger menu
	Then I verify the jobs confirmation functionality	
@mustpassTest
  Scenario: TC_MS_REINT _005 - verify employer can download Resume/report/audio files 
    Given I Navigate to RockEnterprise Page
    When I login RE with Platinum
    And I search for profile with Manual Testing and Bangalore
    And I Click to clk_prasadprofile button then Profile displayed
    And I download the RE profile resume
    And I Click to btn_fav_InterviewsList button then Interviews list displayed
    And I Click to btn_RE_report button then Successfully downloaded reports
@mustpassTest
Scenario: TC_MS_REINT_004 - Verify Employer able to chat to JS / int
	Given I Navigate to RockEnterprise Page
	And I login RE with Platinum
	And I search for profile with Linux Development and Bangalore
	And Employer send message to App user
@mustpassTest
Scenario: TC_MS_REINT_003	verify Employer able to Schedule interview to JS 
	Given I Navigate to RockEnterprise Page 
	And I login RE with Platinum 
	And I search for profile with Linux Development and Bangalore 
	And I schedulee the interview 
	And I open the RI Admin Page 
	And I search with JS number 
	And I assign the interviewer for JS interview 
	And I complete the interview 
@mustpassTest 
Scenario: TC_MP_WEB_JB_03 - Verify with skill search in jobs, page related jobs should display
	Given I Launch the WebApp Page
	And I close the how it helps popup
	And I Login with JS Number
	And I search for job with UX / UI Designer and Bangalore
@mustpassTest
Scenario: TC_MP_WEB_JB_01 - Verify JS/Int in empty search in Search Jobs tab,user should able to view latest 200 Jobs posted in Jobs page
	Given I Launch the WebApp Page
	And I close the how it helps popup
	And I Login with JS Number
	And I verify the Job count with logged in user
@mustpassTest
Scenario: TC_MP_WEB_JB_02 - Verify JS/INT in empty search in Search trainingstab,user should able to view latest 200 trainings posted in Trainings page
	Given I Launch the WebApp Page
	And I close the how it helps popup
	And I Login with JS Number
	And I verify the Training count with logged in user
@mustpassTest
Scenario: TC_MP_WEB_GU_01 - Verify in empty search in Search Jobs tab, guest user should able to view latest 200 Jobs posted in Jobs page
	Given I Launch the WebApp Page
	And I close the how it helps popup
	And I verify the Job count
@mustpassTest
Scenario: TC_MP_WEB_GU_02 - Verify in empty search in Search trainingstab,guest user should able to view latest 200 trainings posted in Trainings page
	Given I Launch the WebApp Page
	And I close the how it helps popup
	And I verify the Training count
@mustpassTest
Scenario: TC_MS_REINT _001 - verify all profiles should display in RE after registration search with resume/app skill in find profiles page
	Given I Navigate to RockEnterprise Page
	And I login RE with Platinum
	And I search for profile with Linux Development and Bangalore 
	And I verify RE profile     