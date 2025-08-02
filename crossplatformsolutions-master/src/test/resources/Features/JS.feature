@sanityTest 
Feature: RI
Scenario: TC_SAN_002 - Verify 'Terms and Conditons' in login screen
    Given I launch the Rock Interview application
    Then I validate txt_Videoprofile value as Introducing Video Profile then image should display
    And I Click on txt_Next button then peer to peer screen
    And I Click on txt_Next button then jobsscreen
    And I Click on txt_Next button then mentorscreen
    And I Click on txt_Next button then chatscreen
    And I Click on txt_done button then txt_done_Field1
    And I Click on btn_Terms button then btn_Terms_Field1
    Then I validate txt_Terms value as Terms and Conditions then txt_Terms_Field1
    And I Click on txt_back button then login
    Then I validate txt_copyright value as Copyright @ 2020 Rock Interview. All Rights Reserved. then txt_copyright_Field2
@sanityTest
Scenario: TC_SAN_003 - Verify user able to enter valid 'Mobile number' & ' Next ' button functionality
    Given I launch the Rock Interview application 
    And I Click on txt_skip button then txt_skip_Field1
    And I Click on txt_enter button then txt_enter_Field1
    And I Enter txt_enter as 7794969383 then txt_enter_Field2
    And I Click on btn_next button then btn_next_field1
    Then I validate txt_editNumber value as txt_editNumber_Field1 then txt_editNumber_Field2
@sanityTest
Scenario: TC_SAN_004 - Verify ' Resend OTP ' & ' Edit Mobile Number ' functonality
    Given I launch the Rock Interview application 
    And I Click on txt_skip button then txt_skip_Field1
    And I Click on txt_enter button then txt_enter_Field1
    When I Enter txt_enter as 7794969383 then txt_enter_Field2
    And I Click on btn_next button then btn_next_field1
    Then I validate txt_editNumber value as txt_editNumber_Field1 then txt_editNumber_Field2
    And I Click on btn_resend button then loginpageshould display
    Then I validate txt_editNumber value as Edit Mobile Number then image should
    And I Click on btn_editNumber button then btn_editNumber_Field1
    Then I validate txt_copyright value as Copyright @ 2020 Rock Interview. All Rights Reserved. then txt_copyright_Field2
    When I Enter txt_enter as 8095283666 then txt_enter_Field1
    And I Click on btn_next button then btn_next_Field1
@sanityTest
 Scenario: TC_SAN_005 - Verify after entering OTP manually user navigates to 'Edit Profile ' page
    Given I launch the Rock Interview application 
    And I Click on txt_skip button then txt_skip_Field1
    And I Click on txt_enter button then number
    When I Enter txt_enter as 8095283666 then mobile number should display
    And I Click on btn_next button then otp verificationpage
    And I Enter static OTP as txt_INT_EnterOTP_Field1
    Then I validate txt_profile value as txt_profile_Field1 then txt_profile_Field2
@sanityTest 
Scenario: TC_SAN_06	- Verify Js/Int is able to register 
    Given I launch the Rock Interview application 
	  And I Click on btn_menu button then btn_Menu_Field1
	  And I Click on btn_edit button then btn_edit_Field1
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
  #Current CTC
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
@SanityTest 
Scenario: TC_SAN_07- Verify Menu,- Jobseeker 'Menu' as per new Req (and Functionality also)
  Given I Relaunch the Rock Interview application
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
	And I Click on clk_BecomeMentor button then User should navigate to become a mentor page 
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
 #	And I Click on clk_Menu button then clk_Menu_Field1
 #	And I Click on clk_RateUs button then clk_Rateus_Field1  
@SanityTest	
Scenario: TC_SAN_014 - Verify JS/INT should view free Vs paid popup
   Given I Relaunch the Rock Interview application 
   And I Click on btn_Menu button then btn_menu_Field1
   And I Click on clk_dash_setupinterview button then clk_dash_setupinterview_Field1
   And I validate txt_setupinterview_header value as txt_setupinterview_header_Field2 then txt_setupinterview_header_Field1
   And I Click on clk_Setupint_Tech button then clk_Setupint_Tech_Field1
   And I Click on select_AdvJava button then Skill should be selected
   And I Click on btn_Setupint_skill_confirm button then btn_Setupint_skill_confirm_Field1
   And I Click on clk_Setupint_Intlevel button then clk_Setupint_Intlevel_Field1
   And I Click on btn_Setupint_Intlevel_select button then btn_Setupint_Intlevel_select_Field1
   And I Click on btn_Setupint_Intlevel_ok button then btn_Setupint_Intlevel_ok_Field1
   And I Click on btn_Setupinterview_Next button then btn_Setupinterview_Next_Field1
   And I validate txt_FreevsPaidPopup value as Free Vs Paid then Free Vs Paid should display
@sanityTest
Scenario: TC_SAN_015 -Verify JS/INT allowed to scheduled first interview as free interview
    Given I Relaunch the Rock Interview application
    And I Click on btn_popup_Free button then btn_popup_Free_Field1 
    And I validate txt_Date&Time value as txt_Date&Time_Field2 then txt_Date&Time_Field1
     And I Click on select_Date&Time button then select_Date&Time_Field1
     And I Click on btn_Date&Time_Next button then btn_Date&Time_Next_Field1
     And I validate txt_InterviewConfirmation_Header value as txt_InterviewConfirmation_Header_Field2 then txt_InterviewConfirmation_Header_Field1
     And I Click on btn_InterviewConfirmation_ScheduleInterview button then btn_InterviewConfirmation_ScheduleInterview_Field1
     And I validate txt_Interviews value as txt_Interviews_Field2 then txt_Interviews_Field1
@sanityTest  
Scenario: TC_SAN_016  -Verify JS/INT allowed to scheduled 2nd interview  as Paid  by paying through  paytm or razor pay  option
     Given I Relaunch the Rock Interview application
     When I Click on btn_Menu button then btn_menu_Field1
     And I Click on clk_SetupInterview button then clk_Setup Interview_Field1 
     And I validate txt_setupinterview_header value as txt_setupinterview_header_Field2 then txt_setupinterview_header_Field1    #And I Click on clk_Setupint_Tech button then clk_Setupint_Tech_Field1
     And I Click on btn_Setupinterview_Next button then btn_Setupinterview_Next_Field1
     And I validate txt_InterviewerSelection_Header value as txt_InterviewerSelection_Header_Field2 then txt_InterviewerSelection_Header_Field1
     And I Click on clk_SelectInterviewer button then clk_SelectInterviewer_Field1
     And I Click on btn_InterviewerSelection_Next button then btn_InterviewerSelection_Next_Field1
     And I validate txt_Date&Time value as txt_Date&Time_Field2 then txt_Date&Time_Field1
     And I Click on select_NextDate&Time button then select_NextDate&Time_Field1
     And I Click on btn_Date&Time_Next button then btn_Date&Time_Next_Field1
     And I validate txt_InterviewConfirmation_Header value as txt_InterviewConfirmation_Header_Field2 then txt_InterviewConfirmation_Header_Field1
     And I Click on btn_InterviewConfirmation_ScheduleInterview button then btn_InterviewConfirmation_ScheduleInterview_Field2
     And I Click on btn_ScheduleInterview_Razorpay button then btn_ScheduleInterview_Razorpay_Field1
     And I Enter txt_ScheduleInterview_Razorpay_MailId as txt_ScheduleInterview_Razorpay_MailId_Field2 then txt_ScheduleInterview_Razorpay_MailId_Field1
     And I Click on btn_ScheduleInterview_Razorpay_Proceed button then btn_ScheduleInterview_Razorpay_Proceed_Field1
     And I Click on btn_ScheduleInterview_Razorpay_UPI button then btn_ScheduleInterview_Razorpay_UPI_Field1
     And I Enter txt_ScheduleInterview_Razorpay_UPIId as 7794969383@paytm then txt_ScheduleInterview_Razorpay_UPIId_Field1 
     And I Click on txt_ScheduleInterview_Razorpay_Pay button then txt_ScheduleInterview_Razorpay_Pay_Field1
     And I validate txt_Interviews value as txt_Interviews_Field2 then txt_Interviews_Field1
@sanityTest
Scenario: TC_SAN_026 -verify user can take standard plan
    Given I Relaunch the Rock Interview application
    And I Click on btn_Menu button then btn_Menu_Field1
    And I Click on btn_menu_membership button then btn_Footer_MembershipTab_Field1
    And I Click on btn_StandardMembership button then btn_StandardMembership_Field1
    And I Click on btn_Membership_GetMem button then btn_Membership_GetMem_Field1
    And I Click on btn_Payment_Razorpay button then User navigated payment proceed page
    And I Enter txt_payment_email as ss@ri.com then Entered email id display
    And I Click on btn_NetBanking_Pay button then User navigated payment selection page
    And I Click on btn_payment_UPI button then User navigated UPI payment page
    And I Enter txt_payment_upiID as 8179345235@sbi then Entered UPIid display
    And I Click on btn_NetBanking_Pay button then Payment succesfully done
@sanityTest
Scenario: TC_SAN_027 - verify user can update there Plan
    Given I Relaunch the Rock Interview application
    And I Click on btn_Menu button then btn_Menu_Field1
    And I Click on btn_menu_membership button then btn_Footer_MembershipTab_Field1
    And I Click on btn_PremiumMembership button then btn_PremiumMembership_Field1
    And I Click on btn_UpgradeMembership button then btn_UpgradeMembership_Field1  
    And I Click on btn_Payment_Razorpay button then User navigated payment proceed page
    And I Enter txt_payment_email as ss@ri.com then Entered email id display
    And I Click on btn_NetBanking_Pay button then User navigated payment selection page
    And I Click on btn_payment_UPI button then User navigated UPI payment page
    And I Enter txt_payment_upiID as 8179345235@sbi then Entered UPIid display
    And I Click on btn_NetBanking_Pay button then Payment succesfully done
@sanityTest
Scenario: TC_SAN_030 - verify after create the training int able to view/change the filter by vales in my training page
    Given I Relaunch the Rock Interview application
    When I Click on btn_Menu button then btn_Menu_Field1
    And I Click on btn_dashboard_Trainings button then user navigates training details page
    When I Click on btn_training_filter button then Training filters popup open
    And I Click on btn_training_suggestedForYou button then User selected suggested for you button
    And I Click on btn_Experience_OK button then one to one trainings displayed in suggested training page
    Then I validate txt_training_suggestedtraining value as by then Training displayed
