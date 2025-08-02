@sanityTest 
Feature: Sanity
Scenario: TC_SAN_002 - Verify 'Terms and Conditons' in login screen
    Given I launch the Rock Interview application
    Then I validate txt_Videoprofile value as Introducing Video Profile then image should display
    And I Click on txt_Next button then peer to peer screencs
    And I Click on txt_Next button then jobsscreen
    And I Click on txt_Next button then mentorscreen
    And I Click on txt_Next button then chatscreen
    And I Click on txt_done button then txt_done_Field1
    Then I validate txt_copyright value as Copyright @ 2020 Rock Interview. All Rights Reserved. then Copyright @ 2020 Rock Interview. All Rights Reserved.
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
    And I wait for next step 3000 milli seconds
    And I Click on btn_resend button then loginpageshould display
    Then I validate txt_editNumber value as Edit Mobile Number then image should
    And I Click on btn_editNumber button then btn_editNumber_Field1
    Then I validate txt_copyright value as Copyright @ 2020 Rock Interview. All Rights Reserved. then txt_copyright_Field2
    When I Enter txt_enter as 8095283666 then txt_enter_Field1
    And I Click on btn_next button then btn_next_Field1
@sanityTest
 Scenario: TC_SAN_005 - Verify after entering OTP manually user navigates to 'Edit Profile ' page
  Given I launch the Rock Interview application 
	When I Click on TourSkip button then User should navigate to login page  
	And I Enter txt_EnterMobileNumber as 8095283666 then mobile number should display
	And I Click on btn_next button then otp verificationpage
	And I Enter static OTP as txt_INT_EnterOTP_Field1
	And I Verify txt_Profile is Exist then User should able to enter details
	And I validate txt_Profile value as Profile then Profile text should display
@sanityTest 
Scenario: TC_SAN_06	- Verify Js/Int is able to register 
    Given I launch the Rock Interview application 
	  And I have saved the details in profile page
@sanityTest
Scenario: TC_SAN_07	- 'Verify Menu Jobseeker Menu as per new Req and Functionality also'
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
@SanityTest	
Scenario: TC_SAN_014 - 'Verify JS/INT should view free Vs paid popup'
   Given I launch the Rock Interview application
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
    Given I launch the Rock Interview application
    And I Setup Mock Interview as Free
@sanityTest  
Scenario: TC_SAN_016  -Verify JS/INT allowed to scheduled 2nd interview  as Paid  by paying through  paytm or razor pay  option
      Given I launch the Rock Interview application
      And I Setup Mock Interview as Paid
@sanityTest
Scenario: TC_SAN_026 -verify user can take standard plan
    Given I launch the Rock Interview application
    And I select the standard membership
    And I wait for next step 3000 milli seconds  
@sanityTest
Scenario: TC_SAN_027 - verify user can update there Plan
    Given I launch the Rock Interview application
    And I select the upgrade membership
    And I wait for next step 3000 milli seconds  
@sanityTest
Scenario: TC_SAN_030 - verify after create the training int able to view change the filter by vales in my training page
    Given I launch the Rock Interview application
    And I Click on btn_Menu button then btn_Menu_Field1
    And I Click on btn_dashboard_Trainings button then user navigates training details page
    When I Click on btn_training_filter button then Training filters popup open
    And I Click on btn_training_suggestedForYou button then User selected suggested for you button
    And I Click on btn_Experience_OK button then one to one trainings displayed in suggested training page
    Then I validate txt_training_suggestedtraining value as by then Training displayed
@sanityTest
Scenario: TC_SAN_APP_020	verify  js/int able to view interviewer given feedback  
  Given I launch the Rock Interview application
  When I Click on btn_Menu button then btn_Menu_Field1
  And I validate the Interviewer given feedback   
@sanityTest
Scenario: TC_SAN_APP_84	verify user can navigate to all pages from Dashboard  
  Given I launch the Rock Interview application
  When I Click on btn_Menu button then btn_Menu_Field1
  And I navigate to All pages   