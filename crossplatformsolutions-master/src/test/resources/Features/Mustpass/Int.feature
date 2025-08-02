@mustapassTest
Feature: IN  
Scenario: TC_MP_HBMN_004 - Verify INT should navigates from Hamburger menu to all pages
	Given I launch the Rock Interview application
	And I select the dashboard menu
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
@mustapassTest
Scenario: TC_MP_MB_005 & TC_MP_MB_006&07&08 Verify Interviews count in Premium plan  When free interview is available
      Given I launch the Rock Interview application
      When I select the premium membership
      And I count Interviews in premium plan with free interview
      And I Setup Mock Interview as Membership Interview
      And I count Interviews in premium plan without free interview
      And I Setup Mock Interview as Membership Interview
@mustapassTest
Scenario: TC_MP_SI_003 - verify JS/INT2  can schedule interview by skip the interviewer list 
	    Given I launch the Rock Interview application
	    When I select the setup interview menu
	    And I Setup Mock Interview as Membership Interview
	    And I Logout from RI Application
@mustapassTest
Scenario: TC_MP_MN_002&TC_MP_MN_003 - 'verify JS/INT2 scheduled interview with interviewer should display in Assigned(mentor) tab 
     Given I launch the Rock Interview application
     And I Logged in with JS number
     And I Enter static OTP as 890483
     When I Setup Mock Interview as Membership Interview
     And I open the RI Admin Page
     And I search with JS number
     And I assign the interviewer for interview
     And I launch the Rock Interview application
     And I Logged in with INT number
     And I Enter static OTP as 385621
     And I Click on btn_Menu button then btn_Menu_Field1
     And I Click on btn_Interviews button then btn_Interviews_Field1 
     And I verify the scheduled interviews in app interviews page
@mustapassTest
Scenario: TC_MP_MN_004	-'verify Int able to download js resume from Assigned(mentor) tab' 
    Given I launch the Rock Interview application
    When I Click on btn_Menu button then btn_menu_Field1
		And I Click on clk_Interviews button then clk_Interviews_Field1  
    And I Click on clk_Resume button then resume should download    
@mustapassTest
Scenario: TC_MP_MN_005 - 'verify Int able to cancel  JS/INT2  interview from Assigned(mentor) tab'
      Given I launch the Rock Interview application 
      And I Click on clk_Menu button then clk_Menu_Field1
      And I Click on clk_Interviews button then clk_Interviews_Field1 
      And I Click on clk_CANCEL buttoon then popup should display
	    And I Click on clk_YES button then cancel popup should display
	    And I validate clk_Cancelled value as Cancelled then interview status changed should dispay as cancel
@mustapassTest
Scenario: TC_MP_MN_007 -	'verify Int able to give feedback on completed interview'
    Given I launch the Rock Interview application 
		And I submit the Feedback
@mustapassTest   
Scenario: TC_MP_CT_002 - 'verify Js/Int can create training without attachments
    Given I launch the Rock Interview application 
    And I Create the Int training
@mustapassTest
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
@mustapassTest
Scenario: TC_MP_MT_008 - 'Verify Int able to suggest training to all after one to one share
    Given I launch the Rock Interview application
    When I Click on btn_Menu button then btn_menu_Field1
    And I Click on clk_Trainings button then clk_Trainings_Field1
    And I Click on btn_training_shareToAll button then btn_training_shareToAll_Field1
    And I Click on btn_training_share_ok button then btn_training_share_ok_Field1
@mustapassTest
Scenario: TC_MP_MT_005&TC_MP_ST_009&TC_MP_ADM_AT_09&010 - verify JS/INT should able to  view trainings by change the filter vales in my training page
        Given I launch the Rock Interview application
        And I verify training filters from training list page
@mustapassTest
Scenario: TC_MP_MT_007&TC_MS_ADM_INTT_03 - verify int should able to suggest one to one training  
     Given I launch the Rock Interview application
     And I Shared the one to one training
     And I open the RI Admin Page
     And Admin Approve and Complete the training
     And I launch the Rock Interview application
     And I Logged in with JS number
     And I Enter static OTP as 890483
     And I register the int training from app
     And I Logout from RI Application 
     And I open the RI Admin Page
     And admin able to view register training details
@mustapassTest
Scenario: TC_MP_MT_009&011& - verify int able to suggest Training to all training
        Given I launch the Rock Interview application
        And I Shared the one to many training 
        And I verify the register users and training status
@mustapassTest
Scenario: TC_MP_MT_012 -  Verify when JS/INT click on the suggest to JS/ALL button from admin created training, u cant share this training toast message should display
     Given I open the RI Admin Page
     And I verify the toast message for admin shared training
@mustapassTest
Scenario: TC_MP_MT_013 - verify JS/INT can suggest multipule trainings to multipule jobseekers
          Given I launch the Rock Interview application
          And I create the multiple trainings from app  
@mustapassTest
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
@mustapassTest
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
@mustapassTest
Scenario: TC_MP_MT_010&TC_MP_ST_007 - 'Verify trainer details should display in training details page as per  INT updated  details 
    Given I launch the Rock Interview application 
    And I Click on btn_Menu button then btn_menu_Field1
    And I Click on clk_Trainings button then clk_Trainings_Field1
    And I Click on btn_training_suggetsedPage button then user navigated suggested training list page
    And I Click on btn_trainingSuggested_arrow button then user navigated suggested training detail page
    And I Click on btn_trainingSuggested_trainerDetails button then Trainer Details displayed
    Then I validate txt_trainerDetails_Name value as Name then Trainer name field displayed
@mustpassTest  
Scenario: TC_MP_ST_004&TC_MP_ADM_AT_06 - verify JS/INT can view INT & Admin one to one suggested training in suggested page 
          Given I launch the Rock Interview application 
          And I Shared the one to one training
          And I open the RI Admin Page
          And Admin Approve and Complete the training
          And I Create the training
          And I Suggest Admin One to One Training to JS
          And I launch the Rock Interview application
          And I Logged in with JS number
          And I view INT One to One Trainings
          #And I view Admin One to One Trainings     
@mustapassTest  
Scenario: TC_MP_ST_005 - verify Js/Int can create training with 150 mb all type of 3 attachments
      Given I launch the Rock Interview application 
      And I Create the Int training
      And I View Trainings based on filter in suggested tab
@mustapassTest    
Scenario: TC_MP_TS_001 -'verify JS/INT is able to share training from training list page through social media
            Given I launch the Rock Interview application 
            When I Click on btn_Menu button then btn_menu_Field1
            And I Click on clk_Trainings button then clk_Trainings_Field1
            When I Click on btn_training_share button then btn_training_share_Field1
            And I Click on btn_trainingshare_gmail button then btn_trainingshare_gmail_Field1
            And I Enter txt_gmail_recipient as gandhamchandana@gmail.com then txt_gmail_recipient_Field2
            Then I Click on btn_gmail_send button then btn_gmail_send_Field1
@mustapassTest
Scenario: TC_MS_ADM_INTT_02 - verify admin able to  view training details 
        Given I launch the Rock Interview application
        And I Shared the one to one training
        And I open the RI Admin Page
        And admin able to view training details
@mustapassTest
Scenario: TC_MP_WEB_TR_002&008 - 'Verify INT shared to many training for all technologies  should display in JS All tab page
             Given I launch the Rock Interview application
             And I Shared the one to many training
             And I open the RI Admin Page
             And Admin Approve and Complete the training
             And I Logged in with JS number
             And I Enter static OTP as 890483
             And I register the int training from app
             And I Launch the WebApp Page
             And I Logged in with JS number
             And I View App js registered training in webapp
             And I View Int Shared Training in All tab
@mustpassTest
Scenario: TC_MP_E/A CHT_002  -'verify JS/INT can chat with admin from Employers chat list page
           Given I launch the Rock Interview application 
           When I Click on clk_Chaticon button then clk_Chaticon_Field1
           And I Click on clk_Employer button then clk_Employer_Field1 
           And I Click on clk_AdminChat button then clk_AdminChat_Field1
           And I Enter txt_App_Admin_Textbox as Hi then txt_App_Admin_Textbox_Field1
           And I Click on btn_App_Admin_Enter button then btn_App_Admin_Enter_Field1
           Then I Click on btn_App_Admin_BackArrow button then btn_App_Admin_BackArrow_Field1
@mustapassTest
Scenario: TC_MP_E/A CHT_003  -'verify JS/INT can chat with Employers from Employers chat page
          Given I launch the Rock Interview application
          When I Click on clk_Chaticon button then clk_Chaticon_Field1
          And I Click on clk_Employer button then clk_Employer_Field1 
          And I Click on btn_App_EmployerchatTab button then btn_App_EmployerchatTab_Field1
          And I Enter txt_App_Admin_Textbox as Hi then txt_App_Admin_Textbox_Field1
          And I Click on btn_Employer_Enter button then btn_Employer_Enter_Field1
          Then I Click on btn_App_Admin_BackArrow button then btn_App_Admin_BackArrow_Field1 
@mustapassTest
Scenario: TC_MP_E/A CHT_004   -'Verify click on employer avatar in Employer chat list page employer detail popup should display
         Given I launch the Rock Interview application 
         And I Click on clk_Chaticon button then clk_Chaticon_Field1
         And I Click on clk_Employer button then clk_Employer_Field1 
         And I Click on btn_Employer_Avatar button then btn_Employer_Avatar_Field1
         And I Verify btn_Employer_Avatar_details is Exist then btn_Employer_Avatar_details_Field1
@mustapassTest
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
@mustapassTest
Scenario: TC_MP_E/A CHT_008  -  'Verify INT/JS should able to block Employer
        Given I launch the Rock Interview application 
        When I Click on clk_Chaticon button then clk_Chaticon_Field1
        And I Click on clk_Employer button then clk_Employer_Field1 
        And I Click on btn_App_EmployerchatTab button then btn_App_EmployerchatTab_Field1
        And I Click on btn_Employer_Block button then btn_Employer_Block_Field1
        And I Click on btn_Employer_Block_Confirm button then btn_Employer_Block_Confirm_Field1
        Then I Click on btn_App_Admin_BackArrow button then btn_App_Admin_BackArrow_Field1  
@mustapassTest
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
@mustapassTest
Scenario: TC_MP_BD_001 - verify INT able to enter Bank details 
	   Given I launch the Rock Interview application
	   When I select the bank details button from hamburger menu
	   And I fill the bank details
@mustapassTest
Scenario: TC_MP_BD_002 - verify INT able to edit Bank details 
	Given I launch the Rock Interview application
	When I select the bank details button from hamburger menu
	And I update the bank details
@mustapassTest
Scenario: TC_MP_AGC_008 - Verify user should view Admin added user in Group chat
     Given I open the RI Admin Page
     And I create the admin chat group
     And I add new user in created group
	   And I launch the Rock Interview application
     And I verify admin added new user message in mobile app
@mustapassTest
Scenario: TC_MP_AGC_009 - Verify Admin removed user message should display in group chat detail page
     Given I open the RI Admin Page
     And I remove the chat user from group
	   Given I launch the Rock Interview application
     And I verify admin removed user message in mobile app 
@mustapassTest
Scenario: TC_MP_AGMC_001&002 - Verify the Chat Icon UI in user list page and User Deatils page
            Given I launch the Rock Interview application
            And I verify the chat icon in group user details page 
@mustapassTest
Scenario: TC_MP_MEM_001 - Verify Click on Members tab from groups /Employers tab  user should navigates to Members tab
        Given I launch the Rock Interview application
        And User navigates to member chat page
@mustapassTest
Scenario: TC_MP_MEM_003 - Verify  user should navigates to  one to one chat detail page from Group chat detail page        
         Given I launch the Rock Interview application
         And User navigates to onetoone chat details page
         And I Logout from RI Application
@mustapassTest
Scenario: TC_MP_MEM_005&06&009&0010&0011&0014&TC_MP_MOTO_012&003&007&008&009&TC_MP_AGMC_004&005&007&008&009&0010&0011&0013 - Verify user should able to send Request from one to one chat
         Given I launch the Rock Interview application
         And I Logged in with JS number
         And I Enter static OTP as 890483
         And User send request/msg/links to other user from group chat list page 
         And I Logout from RI Application
         And I Logged in with INT number
         And I Enter static OTP as 385621    
         And I verify the request/accept/block/unblock and from member chat details page  
@mustapassTest
Scenario: TC_MP_AGC_018&019&020 - Verify User is able to Join the new group from Group chat list page
        Given I launch the Rock Interview application
        Then I join the Groupchat
@mustapassTest
Scenario: TC_MP_AGC_022 - Verify User is able to Search Skills in Group List page
    Given I launch the Rock Interview application 
    And I search with skill in Groupchat page
@mustapassTest
Scenario: TC_MP_CA_004&005 - Verify JS/INT/Admin should able to sent link in Chat detail page
  Given I Navigate to RockEnterprise Page 
	And I login RE with Platinum 
	And I search for profile with Linux Development and Bangalore 
	And Employer user send link to mobile user
	When I open the RI Admin Page
  And I create the admin chat group with add jobseeker
  And Admin send link to mobile user
  Then I launch the Rock Interview application
  And app user send link in chat 
@mustapassTest
Scenario: TC_MP_VR_002&003&005 - Verify after click on the + button options should open
    Given I launch the Rock Interview application
    And Admin should able to upload the video and play the video
@mustapassTest
Scenario: TC_MS_ADM_CE_06 & TC_MS_ADM_CE_08 - Verify User should able to send multiple certificates to same user
	Given I open the RI Admin Page
	When I upload a Certificate for JS
	And I upload a Certificate for JS
	And I upload a Certificate for JS
@mustapassTest
Scenario: TC_MS_ADM_CE_07 - Verify User should send  certificate to multiple users
	Given I open the RI Admin Page
	When I upload a Certificate for JS
	And I upload a Certificate for INT	
@mustapassTest
Scenario: TC_MP_CER_004 - Verify click on download button in certifiacte tab , certificate should downloaded  from certifiacte page
	Given I launch the Rock Interview application
	And I select the certificates menu
	When I download the certificates multiple times
@mustapassTest
Scenario: TC_MP_MOTO_001 & TC_MP_MOTO_004 - Verify User should able to send text message,Emojies from  Mentor One to One chat detail page
	Given I launch the Rock Interview application
	And I select the mentors menu
	When I select the chat button from mentor menu
	And I send message to mentor
@mustapassTest
Scenario: TC_MP_MOTO_003 - Verify user should able to send Request from Mentor one to one chat
          Given I launch the Rock Interview application
          And I edit the Int skill in edit profile
          And I Logout from RI Application
          And I Logged in with JS number
          And I Enter static OTP as 890483
          And I search with technology and send request
          And I Logout from RI Application
@mustapassTest
Scenario: TC_MS_ADM_NN_02 - verify admin should able to view installed user count in new notification page 
	Given I open the RI Admin Page
	When I select the new notifications tab from admin
	And I check the installed users count
@mustapassTest
Scenario: TC_MS_ADM_NN_03 - verify admin should able to view unstalled user count in new notification page  
	Given I open the RI Admin Page
	When I select the new notifications tab from admin
	And I check the un installed users count
@mustapassTest
Scenario: TC_MS_ADM_NN_04&TC_MS_ADM_NN_05 - verify admin should able to send Image notification to All base on  filter from new notification page&verify admin should able to send Image notification to selected user from new notification page base on filter 
                    Given I open the RI Admin Page
                    And Admin send New Notification to All Users
                    And Admin send New Notification to Selected Users
@mustapassTest          
Scenario: TC_MP_ADM_AT_04 - Verify when admin not added interviwer error message should display after click on save button in create training popup
                       Given I open the RI Admin Page
                       And Admin View Interviewer not Added Error toast message
@mustapassTest
Scenario: TC_MS_ADM_CE_04 - Verify Admin Should able to enter max  20 alphanumeric special chars in Jobs field from Certificate page
	Given I open the RI Admin Page
	When I verify the job title length from admin certificate for JS	
@mustapassTest
Scenario: TC_MS_ADM_CE_09 - Verify User should send certificates to webapp loged in user
	Given I open the RI Admin Page
	And I upload a Certificate for JS
	When I Launch the WebApp Page
	And I close the how it helps popup
	And I Login with JS Number
	Then I verify the admin sent certificate from webapp	
@mustapassTest
Scenario: TC_RHID_003 - Verify user can schedule free interview from Hiring Id page
         Given I launch the Rock Interview application 
         And I Select the Scedule Interview button from hiring id page
         And I Scedule Interview from hiring id as Fre
@mustapassTest
Scenario: TC_MS_ADM_PP_02&TC_MS_PP_05&TC_MS_ADM_PP_07 - Verify Admin should able to Accept role change requested user
             Given I open the RI Admin Page
             And I upload the JS resume from admin page
             And I launch the Rock Interview application
             And I Logged in with JS number
             And I request for Rolechange
             And I open the RI Admin Page
             And I Aprove the Rolechange Request