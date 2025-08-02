@sanityTest
Feature: INT
Scenario: TC_SAN_005 - Verify after entering OTP manually user navigates to 'Edit Profile ' page
    Given I launch the Rock Interview application 
    And I Click on txt_skip button then txt_skip_Field1
    And I Click on txt_enter button then number
    When I Enter txt_enter as 7794969383 then mobile number should display
    And I Click on btn_next button then otp verificationpage
    And I Enter static OTP as txt_EnterOTP_Field1
    And I Click on btn_menu button then btn_Menu_Field1
#	  And I Click on clk_editimage button then clk_editimage_Field1
	  Then I validate txt_profile value as txt_profile_Field1 then txt_profile_Field2
@SanityTest
Scenario: TC_SAN_08	Verify Js/Int is able to 'Edit' and 'update' profile (Except Mobile Number)
    Given I launch the Rock Interview application 
	  And I Edit the details in profile page  
@sanityTest
Scenario: TC_SAN_017 - Verify after schedulding  interview JS/INT should navigate to schedule page and view interview details
  Given I launch the Rock Interview application
  When I Click on btn_Menu button then btn_Menu_Field1
  And I Click on btn_Interviews button then btn_Interviews_Field1
  And I Click on btn_Scheduled button then btn_Scheduled_Field1
  Then I validate txt_Scheduled value as txt_Scheduled_Field1 then txt_Scheduled_Field2
@sanityTest
Scenario: TC_SAN_018 & 019 - Verify js/int able to give feedback on completed interview
  Given I launch the Rock Interview application
  When I Click on btn_Menu button then btn_Menu_Field1
  And I Click on btn_Interviews button then btn_Interviews_Field1
  And I wait for next step 10000 milli seconds
  And I Click on btn_Scheduled button then btn_Scheduled_Field1
  And I Click on btn_Feedback button then btn_Feedback_Field1
  And I Click on btn_YourFeedback button then btn_YourFeedback_Field1
  And I Click on btn_Ratings button then btn_Ratings_Field1 
  And I Enter txt_enterFeedback as txt_enterFeedback_Field1 then txt_enterFeedback_Field2
  And I Click on clk_Submit button then clk_Submit_Field1
 #Then I validate txt_feedbacktoast value as txt_feedbacktoast_Field1 then txt_feedbacktoast_Field2
 And I wait for next step 2000 milli seconds  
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
    And I Create the Int training
@sanityTest
Scenario: TC_SAN_029 - verify after post a training , training should display in my training page
    Given I launch the Rock Interview application
    When I Click on btn_Menu button then btn_Menu_Field1
    And I Click on btn_dashboard_Trainings button then user navigates training details page
    And I validate txt_training_created value as Automation test... then Created training display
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
    When I Click on btn_Menu button then btn_menu_Field1
    And I Click on clk_Trainings button then clk_Trainings_Field1
    And I Click on btn_training_shareToAll button then btn_training_shareToAll_Field1
    And I Click on btn_training_share_ok button then btn_training_share_ok_Field1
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
    And I wait for next step 2000 milli seconds 
    And I Click on btn_trainingSuggested_arrow button then user navigated suggested training detail page
    And I Click on btn_trainingSuggested_attachments button then Attachements display
    And I Click from the btn_trainingSuggested_attach_download download button then page should scrolled
@sanityTest
Scenario: TC_SAN_039 - verify JS/INT can registered the training 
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
    And I Enter txt_gmail_recipient as gandhamchandana@gmail.com then txt_gmail_recipient_Field2
    And I Click on btn_gmail_send button then btn_gmail_send_Field1
@sanityTest
Scenario: TC_SAN_044 - Verify interviewer able to update 'Bank Details'
     Given I launch the Rock Interview application
	   When I select the bank details button from hamburger menu
	   And I fill the bank details
@sanityTest
Scenario: TC_SAN_045 - Verify JS/INT able to invite friend from hamburg menu
    Given I launch the Rock Interview application
	  When I select the invite friends button from hamburger menu
	  And I invite the friends through gmail
@sanityTest
Scenario: TC_SAN_047 - Verify Help
    Given I launch the Rock Interview application
	  Then I verify the help functionality
@sanityTest
Scenario: TC_SAN_048 - verify click on FAQ menu JS/INT should navigate to in app faq page '
    #Interviewer
    Given I launch the Rock Interview application
    And I Click on btn_Menu button then btn_Menu_Field1
    When I Click on btn_Faqmenu button then btn_Faqmenu_Field1
    Then I validate btn_FAQ_JS value as btn_FAQ_JS_Field1 then btn_FAQ_JS_Field2
    And I Click on btn_FAQ_Mentor button then btn_FAQ_Mentor_Field2
@sanityTest
Scenario: TC_SAN_049 - Verify by tapping on Rate Us menu js/int should naviagtes to play store
    Given I launch the Rock Interview application
	  When I select the rate us button from hamburger menu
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
#@SanityTest
#Scenario: TC_SAN_054 -Verify User should able to download file from group chat
 #Given I launch the Rock Interview application
  #And I Verify clk_Chaticon is Exist then clk_Chaticon_Field1
  #And I Click on clk_Chaticon button then clk_Chaticon_Field1 
  #And I Verify clk_Employer is Exist then clk_Employer_Field1
  #And I Click on clk_Employer button then clk_Employer_Field1
  #And I Click on clk_AdminChat button then clk_AdminChat_Field1
  #And I Click on clk_resume button then page should scrolled
  #And I Verify txt_toast is Exist then text should be Attachment downloaded successfully 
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
Scenario: TC_SAN_APP_067 - Verify full time job details in job detail page 
    Given I Navigate to RockEnterprise Page
	  And I login RE with Platinum
	  And I post the Full Time job from RE
	  Given I launch the Rock Interview application
	  When I select the jobs button from hamburger menu
	 And I verify the Full Time job details from jobs page
@sanityTest
Scenario: TC_SAN_068 - Verify user should apply Fulltime/gig the job
     Given I launch the Rock Interview application
     When I Click on btn_Menu button then btn_menu_Field1
    And I Click on btn_menu_Jobs button then btn_menu_Jobs_Field1
    And I Click on btn_Jobs_Apply button then btn_Jobs_Apply_Field1
@sanityTest
Scenario: TC_SAN_070  - Verify User able to share the job from job list page
    Given I launch the Rock Interview application
    When I Click on btn_Menu button then btn_menu_Field1
    And I Click on btn_menu_Jobs button then btn_menu_Jobs_Field1
    When I Click on img_Jobs_Share button then img_Jobs_Share _Field1
    And I Click on btn_trainingshare_gmail button then btn_trainingshare_gmail_Field1
    And I Enter txt_gmail_recipient as gandhamchandana@gmail.com then txt_gmail_recipient_Field2
    And I Click on btn_gmail_send button then btn_gmail_send_Field1
#@sanityTest
#Scenario: TC_SAN_071  - Verify JS/INT able to record 1min & 150mb video and upload video
   #Given I launch the Rock Interview application
    #When I Click on btn_Menu button then btn_menu_Field1
    #And I Click on btn_VideoResume_Menu button then btn_VideoResume_Menu_Field1
    #And I validate btn_VideoResume_Menu value as Video Resume then btn_VideoResume_Menu_Field2 
    #And I Click on btn_VideoResume_Plus button then btn_VideoResume_Plus_Field1
    #And I Click on btn_VideoResume_Camera button then btn_VideoResume_Camera_Field1
    #And I Click on btn_VideoResume_Shutter button then btn_VideoResume_Shutter_Field1
    #And I wait for next step 4000 milli seconds  
    #And I Click on btn_VideoResume_Shutter button then btn_VideoResume_Shutter_Field2
    #And I Click on btn_VideoResume_Tickmark button then btn_VideoResume_Tickmark_Field2
    #And I Enter txt_Video_Name as Automation then video should play
    #And I Click on btn_VideoResume_SAVE button then video should save
    #And I wait for next step 4000 milli seconds  
#@sanityTest
#Scenario: TC_SAN_APP_073 && 074 - Verify INT/JS  play videos in my videos page && delete videos from my videos page
   #Given I launch the Rock Interview application 
   #And I play & Stop the video
   #And I delete the video
@sanityTest    
Scenario: TC_SAN_APP_079 - verify user able to share hring id through social media appliation 
           Given I launch the Rock Interview application
           And I share the Hiring id
@sanityTest
Scenario: TC_SAN_APP_022	verify int able to download js resume from interview taken tab  
  Given I launch the Rock Interview application
  When I Click on btn_Menu button then btn_Menu_Field1
  And I download the Resume
@sanityTest  
Scenario: TC_SAN_APP_024	verify int able to submit feedback from interview taken tab 
  Given I launch the Rock Interview application
  When I Click on btn_Menu button then btn_Menu_Field1
  And I submit the Feedback
@sanityTest
Scenario: TC_SAN_APP_023	verify int able to cancel interview  from interview taken tab   
  Given I launch the Rock Interview application
  When I Click on btn_Menu button then btn_Menu_Field1
  And I Cancel the Interview    
@sanityTest
Scenario: TC_SAN_APP_025	verify int able to view js submited feedback in interview taken tab 
  Given I launch the Rock Interview application
  When I Click on btn_Menu button then btn_Menu_Field1
  And I validate the JS feedback 

    