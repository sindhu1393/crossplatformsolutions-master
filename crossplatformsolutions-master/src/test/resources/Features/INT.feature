@sanityTest
Feature: RI application

@sanityTest
Scenario: TC_SAN_005 - Verify after entering OTP manually user navigates to 'Edit Profile ' page
    Given I launch the Rock Interview application 
    And I Click on txt_skip button then txt_skip_Field1
    And I Click on txt_enter button then number
    When I Enter txt_enter as 7794969383 then mobile number should display
    And I Click on btn_next button then otp verificationpage
    And I Enter static OTP as txt_EnterOTP_Field1
    And I Click on clk_Dashboard button then Dashboard page should display 
    
    #And I wait for next step 1000 milli seconds  
#@SanityTest
#Scenario: TC_SAN_08	Verify Js/Int is able to 'Edit' and 'update' profile (Except Mobile Number)
  #Given I launch the Rock Interview application 
    #And I Click on txt_skip button then txt_skip_Field1
    #And I Click on txt_enter button then number
    #When I Enter txt_enter as 7794969383 then mobile number should display
    #And I Click on btn_next button then otp verificationpage
    #And I Enter static OTP as txt_EnterOTP_Field1
#	And I Click on clk_Menu button then clk_Menu_Field1
#	And I Click on clk_editimage button then clk_editimage_Field1
#	And I Enter txt_Name as Divya then txt_Name_Field2
#	And I Enter txt_Email as sami.divya96@gmail.com then txt_Email_Field2
#	Years
#	And I Click on txt_Years button then popup should display
#	And I Click on clk_2yrs button then clk_2yrs_Field1
#	And I Click on clk_OK button then clk_OK_Field1
#	#	And I Click on clk_selectyears button then years should be selected
#	Months
#	And I Click on clk_ExpMonths button then Popup should display 
#	And I Click on select_2Months button then months should be selcted	
#	And I Click on clk_OK button then clk_OK_Field1
#	Technologies
#	And I Click on clk_Technologies button then popup should display
#	And I Click on select_AdvJava button then Skill should be selected
#	And I Click on tech_Confirm button then tech_Confirm_Field1
#	Checkboxes
#	And I Click on clk_Freelancing button then clk_checkbox_Field1
#	And I Click on clk_JAP button then clk_checkbox_Field1
#	And I Click on clk_Working button then clk_checkbox_Field1
#	Additional Details
#	And I Click on clk_Additional Details button then Additional details tab should display
#	And I Click on clk_JobChange button then clk_JobChange_Field1
#	And I Click on clk_Notice Period button then clk_Notice Period_Field1
#	And I Click on clk_1Month button then clk_1Month_Field1
#	And I Click on clk_OK button then clk_OK_Field1 	
#	And I Enter txt_CurrentCompany as txt_CurrentCompany_Field1 then txt_CurrentCompany_Field2
#	And I Enter txt_PreferredCompany as Rock then Entered text should reflect
#	
#	Current Location
#	And I Click on clk_CurrentLocation button then popup should dsplay
#	And I Click on clk_Bangalore button then clk_Bangalore_Field1
#	And I Click on clk_OK button then clk_OK_Field1
#	Preferred Location
#	And I Click on clk_PreferredLocation button then Popup shoul display
#	And I Click on clk_Chennai button then Location should be selected
#	And I Click on clk_OK button then clk_OK_Field1
#	And I Enter txt_Designation as Tester then Text should display
#   Current CTC
#	And I Click on clk_CCTC button then Popupshould display
#	And I Click on select_CCTC button then select_CCTC_Field1
#	And I Click on clk_OK button then clk_OK_Field1
#	Expected CTC
#	And I Click on clk_ECTC button then Popup should display
#	And I Click on Select_ECTC button then Selected value should display
#	And I Click on clk_OK button then clk_OK_Field1
#	And I Enter txt_Qualification as Btech then txt_Qualification_Field2
#	And I Enter txt_PreviousCompany as txt_CurrentCompany_Field1 then txt_CurrentCompany_Field2
#	And I Click on clk_Save button then clk_Save_Field1 
#	 

@sanityTest
Scenario: TC_SAN_017 - Verify after schedulding  interview JS/INT should navigate to schedule page and view interview details
  Given I launch the Rock Interview application
  When I Click on btn_Menu button then btn_Menu_Field1
  And I Click on btn_Interviews button then btn_Interviews_Field1
  And I Click on btn_Scheduled button then btn_Scheduled_Field1
  Then I validate txt_ScheduledinterviewPage value as txt_ScheduledinterviewPage_Field1 then txt_ScheduledinterviewPage_Field2 
@sanityTest
@sanityTest
Scenario: TC_SAN_018 & 019 - Verify js/int able to give feedback on completed interview
  Given I launch the Rock Interview application
  When I Click on btn_Menu button then btn_Menu_Field1
  And I Click on btn_Interviews button then btn_Interviews_Field1
  And I wait for next step 10000 milli seconds
  And I Click on btn_Scheduled button then btn_Scheduled_Field1
  And I Click on btn_Feedback button then btn_Feedback_Field1
  And I Click on btn_Your Feedback button then btn_Your Feedback_Field1
  And I Click on btn_Ratings button then btn_Ratings_Field1 
  And I Enter txt_enterFeedback as txt_enterFeedback_Field1 then txt_enterFeedback_Field2
  And I Click on btn_Submit button then btn_SUBMIT_Field1
 Then I validate txt_Feedback value as txt_Feedback_Field1 then txt_Feedback_Field2
@sanityTest
Scenario: TC_SAN_021 - verify js schedule interview with interviewer should display in interview taken tab
  Given I launch the Rock Interview application
  When I Click on btn_Menu button then btn_Menu_Field1
  And I Click on btn_Interviews button then btn_Interviews_Field1 
  And I Click on btn_Assignedmentor button then btn_Assignedmentor_Field1
  Then I validate txt_Scheduled value as txt_Scheduled_Field1 then txt_Scheduled_Field2
@sanityTest
Scenario: TC_SAN_028 - verify int able to create a training in post a training page
    Given I launch the Rock Interview application
    When I Click on btn_Menu button then btn_Menu_Field1
    And I Click on btn_dashboard_Trainings button then user navigates training details page
    And I Click on btn_training_AddTraining button then user navigated create training page
    And I Enter txt_training_Title as txt_training_title_Field1 then txt_training_title_Field2
    And I Click on txt_training_Skill button then Skills dropdown displayed
    And I Enter txt_training_skills_search as Selenium then user entered skill display
    And I Click on rad_training_skill_select button then User selected skill
    And I Click on btn_training_skill_confirm button then Confirm button selected
    And I Enter txt_training_description as txt_training_description_Field1 then txt_training_description_Field2
    And I Click on btn_training_next button then user navigated add topics page
    And I Click on btn_training_addTopic button then Add topic popup display
    And I Enter txt_training_Title as txt_training_topic_Field2 then txt_training_topic_Field1
    And I Enter txt_training_duration as txt_training_time_Field2 then txt_training_time_Field1
    And I Enter txt_training_price as txt_training_price_Field2 then txt_training_price_Field1
    And I Click on btn_training_add button then btn_training_Save_Field1
    And I Click on btn_training_next button then user navigated add attachments page
    And I Click on btn_training_backtolist button then user navigated My Trainings (Mentor) page
@sanityTest
Scenario: TC_SAN_029 - verify after post a training , training should display in my training page
    Given I launch the Rock Interview application
    When I Click on btn_Menu button then btn_Menu_Field1
    And I Click on btn_dashboard_Trainings button then user navigates training details page
    And I validate txt_training_created value as AutomationS then Created training display

@sanityTest
Scenario: TC_SAN_031 - verify after create the training int able to view the share to js/share to all buttons in my training page
    Given I launch the Rock Interview application
    When I Click on btn_Menu button then btn_Menu_Field1
    And I Click on btn_dashboard_Trainings button then user navigates training details page
    And I validate btn_training_shareToJs value as Share To JS then Share To JS button display
    And I validate btn_training_shareToAll value as Share To All then Share To All button display
@sanityTest
Scenario: TC_SAN_032 - verify int able to suggest training from my training tab (share to many )
    Given I launch the Rock Interview application
    When I Click on btn_Menu button then btn_Menu_Field1
    And I Click on btn_dashboard_Trainings button then user navigates training details page
    And I Click on btn_training_shareToAll button then btn_training_shareToAll_Field1
    And I Click on btn_training_share_ok button then btn_training_share_ok_Field1
    Then I validate txt_training_shared_toast value as txt_training_shared_toast_Field2 then txt_training_shared_toast_Field1
@sanityTest
Scenario: TC_SAN_036 - Verify  JS/INT should able to view interiewer and admin automatically shared trainings when user does not have  skills  in edit profile
    Given I launch the Rock Interview application
    When I Click on btn_Menu button then btn_Menu_Field1   
    And I Click on btn_dashboard_Trainings button then user navigates training details page
    And I Click on btn_training_suggetsedPage button then user navigated suggested training list page
    And I Verify btn_training_suggested_share is Exist then Training displayed
@sanityTest
Scenario: TC_SAN_038 - Verify JS/INT able to view & download interviewer uploaded attachment
    Given I launch the Rock Interview application
    When I Click on btn_Menu button then btn_Menu_Field1  
    And I Click on btn_dashboard_Trainings button then user navigates training details page
    And I Click on btn_training_suggetsedPage button then user navigated suggested training list page
    And I Click on btn_trainingSuggested_arrow button then user navigated suggested training detail page
    And I Click on btn_trainingSuggested_attachments button then Attachements displayed
    And I Click from the btn_trainingSuggested_attach_download download button then page scrolled
    And I Click on btn_trainingSuggested_attach_download button then Resume downloaded
@sanityTest
Scenario: TC_SAN_039 - verify JS/INT can registered   the training 
    Given I launch the Rock Interview application
    When I Click on btn_Menu button then btn_Menu_Field1  
    And I Click on btn_dashboard_Trainings button then user navigates training details page
    And I Click on btn_training_suggetsedPage button then user navigated suggested training list page
    And I Click on btn_trainingSuggested_arrow button then user navigated suggested training detail page
    And I Click on btn_training_book button then User navigated payment options page
    And I Click on btn_Payment_Razorpay button then User navigated payment proceed page
    And I Enter txt_payment_email as ss@ri.com then Entered email id display
    And I Click on btn_NetBanking_Pay button then User navigated payment selection page
    And I Click on btn_payment_UPI button then User navigated UPI payment page
    And I Enter txt_payment_upiID as 8179345235@sbi then Entered UPIid display
    And I Click on btn_NetBanking_Pay button then Payment succesfully done
@sanityTest
Scenario: TC_SAN_041 - verify JS/INT able to view interviewer details  in training interviewer/Admin shared training
    Given I launch the Rock Interview application
    When I Click on btn_Menu button then btn_Menu_Field1
    And I Click on btn_dashboard_Trainings button then user navigates training details page
    And I Click on btn_training_suggetsedPage button then user navigated suggested training list page
    And I Click on btn_trainingSuggested_arrow button then user navigated suggested training detail page
    And I Click on btn_trainingSuggested_trainerDetails button then Trainer Details displayed
    Then I validate txt_trainerDetails_Name value as Name then Trainer name field displayed
@sanityTest
Scenario: TC_SAN_042 - Verify JS/INT is able to share training from training list page through social media
    Given I launch the Rock Interview application
    When I Click on btn_Menu button then btn_Menu_Field1
    And I Click on btn_dashboard_Trainings button then user navigates training details page
    When I Click on btn_training_share button then btn_training_share_Field1
    And I Click on btn_trainingshare_gmail button then btn_trainingshare_gmail_Field1
    And I Enter txt_gmail_recipient as txt_gmail_recipient_Field1 then txt_gmail_recipient_Field2
    And I Click on btn_gmail_send button then btn_gmail_send_Field1
@sanityTest
Scenario: TC_SAN_044 - Verify interviewer able to update 'Bank Details'
    #Interviewer
    Given I launch the Rock Interview application
    And I Click on btn_Menu button then btn_Menu_Field1
    When I Click on clk_bankdetailstab button then clk_bankdetailstab_Field1
    And I Click on clk_BankName button then clk_BankName_Field1
    And I Enter txt_Enteryourbankdetails as txt_Enteryourbankdetails_Field1 then txt_Enteryourbankdetails_Field2
    And I Click on btn_bank_name_check button then clk_Bankselect_Checkmark_Field1
    And I Enter txt_Bank_AccNumber as 6146666676 then txt_Bank_AccNumber_Field2
    And I Enter txt_Bank_IFSCCode as txt_Bank_IFSCCode_Field1 then txt_Bank_IFSCCode_Field2
    And I Enter txt_Bank_BranchName as txt_Bank_BranchName_Field1 then txt_Bank_BranchName_Field2
    And I Click on txt_Bank_Submit button then txt_Bank_Submit_Field1
@sanityTest
Scenario: TC_SAN_045 - Verify JS/INT able to invite friend from hamburg menu
    Given I launch the Rock Interview application
    When I Click on btn_Menu button then btn_Menu_Field1
    And I Click on btn_InvitefriendsMenu button then btn_InvitefriendsMenu_Field1
    And I Click on btn_invitefriend button then btn_invitefriend_Field1
    And I Click on btn_trainingshare_gmail button then btn_trainingshare_gmail_Field1
    And I Enter txt_gmail_recipient as txt_gmail_recipient_Field1 then txt_gmail_recipient_Field2
    And I Click on btn_gmail_send button then btn_gmail_send_Field1
@sanityTest
Scenario: TC_SAN_047 - Verify Help
    Given I launch the Rock Interview application
    When I Click on btn_Help button then btn_Help_Field1
    And I Click on btn_Help_email button then btn_Help_email_Field1
    And I Enter txt_help_email as txt_help_email_Field1 then txt_help_email_Field2
    And I Click on btn_help_email_send button then btn_help_email_send_Field1
@sanityTest
Scenario: TC_SAN_048 - verify click on FAQ menu JS/INT should navigate to in app faq page '
    #Interviewer
    Given I launch the Rock Interview application
    And I Click on btn_Menu button then btn_Menu_Field1
    When I Click on btn_Faqmenu button then btn_Faqmenu_Field1
    Then I validate btn_FAQ_JS value as btn_FAQ_JS_Field1 then btn_FAQ_JS_Field2
    And I Click on btn_FAQ_Mentor button then btn_FAQ_Mentor_Field2
    And I validate btn_FAQ_Mentor value as btn_FAQ_Mentor_Field1 then btn_FAQ_Mentor_Field2
@sanityTest
Scenario: TC_SAN_049 - Verify, by tapping on Rate Us menu js/int should naviagtes to play store
    Given I Relaunch the Rock Interview application
    When I Click on btn_Menu button then btn_Menu_Field1
    And I Click on btn_Rateusmenu button then btn_Rateusmenu_Field1
    And I Verify txt_rateus_playstore is Exist then Google Play Text should display
@SanityTest
Scenario: TC_SAN_051 -	Verify user should view Groups tab & Employers tab from Chat home page
	Given I launch the Rock Interview application
 And I Verify clk_Chaticon is Exist then clk_Chaticon_Field1
 And I Click on clk_Chaticon button then clk_Chaticon_Field1 
 And I Verify clk_Employer is Exist then clk_Employer_Field1
 And I Click on clk_Employer button then clk_Employer_Field1
 And I Click on clk_Groups button then clk_Groups_Field1
@SanityTest
Scenario: TC_SAN_052 - Verify user should able to chat with other users & admin in group chat 
 Given I launch the Rock Interview application
 And I Verify clk_Chaticon is Exist then clk_Chaticon_Field1
 And I Click on clk_Chaticon button then clk_Chaticon_Field1 
 And I Click on clk_GroupName_App button then Group should open
 And I Click on clk_Textarea button then cursor should blink
 And I Enter clk_Textarea as test2 then Entered text should reflect
 And I Click on clk_Sendmesssagebtn button then Message should send
 And I Verify txt_Messagetext is Exist then clk_Chaticon_Field1
@SanityTest
Scenario: TC_SAN_054 -Verify User should able to download file from group chat
 Given I launch the Rock Interview application
  And I Verify clk_Chaticon is Exist then clk_Chaticon_Field1
  And I Click on clk_Chaticon button then clk_Chaticon_Field1 
  And I Verify clk_Employer is Exist then clk_Employer_Field1
  And I Click on clk_Employer button then clk_Employer_Field1
  And I Click on clk_AdminChat button then clk_AdminChat_Field1
  And I Click on clk_attachment button then toast should display
  And I Verify txt_toast is Exist then text should be Attachment downloaded successfully 
@SanityTest
Scenario: TC_SAN_055 - Verify user able to chat with admin  from employers tab
Given I launch the Rock Interview application
And I Verify clk_Chaticon is Exist then clk_Chaticon_Field1
And I Click on clk_Chaticon button then clk_Chaticon_Field1 
And I Verify clk_Employer is Exist then clk_Employer_Field1
And I Click on clk_Employer button then clk_Employer_Field1
And I Click on clk_AdminChat button then clk_AdminChat_Field1
And I Click on clk_Textarea button then cursor should blink
And I Enter clk_Textarea as Admin Chat then Entered text should reflect
And I Click on clk_MsgSendbtn button then Message should send
And I Verify txt_MsgAdmin_App is Exist then Message should display
@sanityTest
Scenario: TC_SAN_068 - Verify user should apply Fulltime/gig the job
     Given I launch the Rock Interview application
     When I Click on btn_Menu button then btn_menu_Field1
    And I Click on btn_menu_Jobs button then btn_menu_Jobs_Field1
    And I Click on btn_Jobs_Apply button then btn_Jobs_Apply_Field1
@sanityTest
Scenario: TC_SAN_070  - Verify User able to share the job from job list page
    Given I launch the Rock Interview application
    When I Click on img_Jobs_Share button then img_Jobs_Share _Field1
    And I Click on btn_trainingshare_gmail button then btn_trainingshare_gmail_Field1
    And I Enter txt_gmail_recipient as gandhamchandana@gmail.com then txt_gmail_recipient_to_Field2
    And I Click on btn_gmail_send button then btn_gmail_send_Field1
@sanityTest
Scenario: TC_SAN_071  - Verify JS/INT able to record 1min & 150mb video and upload video
   Given I launch the Rock Interview application
    When I Click on btn_Menu button then btn_menu_Field1
    And I Click on btn_VideoResume_Menu button then btn_VideoResume_Menu_Field1
    And I validate btn_VideoResume_Menu value as Video Resume then btn_VideoResume_Menu_Field2 
    And I Click on btn_VideoResume_Plus button then btn_VideoResume_Plus_Field1
    And I Click on btn_VideoResume_Camera button then btn_VideoResume_Camera_Field1
    And I Click on btn_VideoResume_Shutter button then btn_VideoResume_Shutter_Field1
    And I Click on btn_VideoResume_Shutter button then btn_VideoResume_Shutter_Field2
    And I Click on btn_VideoResume_Tickmark button then btn_VideoResume_Tickmark_Field2
    And I Enter txt_Video_Name as txt_Video_Name_Field1 then txt_Video_Name_Field2
    And I Click on btn_VideoResume_SAVE button then btn_VideoResume_SAVE_Field1


    
   
   