@MustpassTest  
Feature: Vansh - 05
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