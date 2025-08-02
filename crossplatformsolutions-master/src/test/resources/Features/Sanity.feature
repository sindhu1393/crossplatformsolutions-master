@sanityTest
Feature: RI Application test scripts

  @sanityTest
  Scenario: TC_SAN_001 - Verify 'Quick Tour'
    Given I launch the Rock Interview application
    When I Verify img_TS1 is Exist then 1st tour screen display
    And I Click on Tourarrow button then Tourarrow_Field1
    And I Verify img_TS2 is Exist then 2nd tour screen display
    And I Click on Tourarrow button then Tourarrow_Field2
    And I Verify img_TS3&4 is Exist then 3rd tour screen display
    And I Click on Tourarrow button then Tourarrow_Field3
    And I Verify img_TS3&4 is Exist then 4th tour screen display
    And I Click on TourDone button then TourDone_Field1

  @sanityTest
  Scenario: TC_SAN_002 -  Verify 'Terms and Conditons' in login screen
    Given I launch the Rock Interview application
    When I Click on TourSkip button then TourSkip_Field1
    And I Click on Terms&Conditions button then Terms&Conditions_Field1
    And I validate Terms&Conditions value as Terms&Conditions_Field2 then Terms&Conditions_Field3
    And I Click on Terms&Conditions_Close button then Terms&Conditions_Close_Field1

  @sanityTest
  Scenario: TC_SAN_003 -  Verify user able to enter valid 'Mobile number' & 'SEND AND RESEND OTP ' functionality
    Given I Relaunch the Rock Interview application
    When I Enter txt_EnterMobileNumber as txt_EnterMobileNumber_Field1 then txt_EnterMobileNumber_Field2
    And I Click on btn_SendOTP button then btn_SendOTP_Field1
    And I Click on btn_SendOTP button then btn_SendOTP_Field1
    And I Click on btn_ReSendOTP button then btn_ReSendOTP_Field1

  @sanityTest
  Scenario: TC_SAN_005 -  Verify 'Change Mobile Number' functionality & after entering OTP user navigates to 'Select Role' screen
    Given I launch the Rock Interview application
    And I Click on TourSkip button then TourSkip_Field1
    And I Enter txt_EnterMobileNumber as txt_EnterMobileNumber_Field1 then txt_EnterMobileNumber_Field2
    And I Click on btn_SendOTP button then btn_SendOTP_Field1
    When I Click on btn_ChangeMobileNumber button then btn_ChangeMobileNumber_Field1
    And I Click on btn_SendOTP button then btn_SendOTP_Field1
    And I Enter static OTP as txt_EnterOTP_FIELD1
    When I validate txt_SelectrolePage value as txt_SelectrolePage_Field2 then txt_SelectrolePage_Field1

  @sanityTest
  Scenario: TC_SAN_008 -  Verify Js/Int able to 'submit profile' with all fields
    #JobSeeker
    Given I Relaunch the Rock Interview application
    And I validate txt_Jobseekerdesctext value as txt_Jobseekerdesctext_Field1 then txt_Jobseekerdesctext_Field2
    And I Click on clk_jobseekertab button then clk_jobseekertab_Field1
    When I Enter txt_SelectRole_NameField as txt_SelectRole_NameField_Field1 then txt_SelectRole_NameField_Field2
    And I Enter txt_SelectRole_EmailField as txt_SelectRole_EmailField_Field1 then txt_SelectRole_EmailField_Field2
    And I Click on txt_SelectRole_ExperienceYearsField button then txt_SelectRole_ExperienceYearsField_Field1
    And I Click on btn_PD_Experience_value button then btn_PD_Experience_value_Field1
    And I Click on btn_Experience_OK button then btn_Experience_OK_Field1
    And I Click on btn_SelectRole_EXPMonths button then btn_SelectRole_EXPMonths_Field1
    And I Click on btn_SelectRole_EXPvalues button then btn_SelectRole_EXPvalues_Field1
    And I Click on btn_Experience_OK button then btn_Experience_OK_Field1
    And I Click on clk_Selectrole_Technologies button then clk_Selectrole_Technologies_Field1
    And I Enter search_technologies as search_technologies_Field1 then search_technologies_Field2
    And I Click on chkbox_technolgies button then chkbox_technolgies_Field1
    And I Click on clk_technogies_select button then clk_technogies_select_Field1
    And I Click on clk_Additionaldetails_yes button then clk_Additionaldetails_yes_Field1
    And I validate text_additionaldetails_header value as text_additionaldetails_header_Field1 then text_additionaldetails_header_Field2
    And I Verify chk_additionaldetails_shareicon is Exist then pass
    And I Click on clk_additionaldetails_givetraining button then clk_additionaldetails_givetraining_Field1
    And I Click on clk_additionaldetails_takeTraining button then clk_additionaldetails_takeTraining_Field1
    And I Click on clk_additionaldetails_Freelancing button then clk_additionaldetails_Freelancing_Field1
    And I Click on clk_additionaldetails_Jobchange button then clk_additionaldetails_Jobchange_Field1
    And I Click on btn_jobchangeduration_immediate button then btn_jobchangeduration_immediate_Field1
    And I Click on btn_jobchangeduration_OK button then btn_jobchangeduration_OK_Field1
    And I Click on dropdwn_CurrentCTC button then dropdwn_CurrentCTC_Field1
    And I Click on btn_CurrentCTC_Value button then btn_CurrentCTC_Value_Field1
    And I Click on btn_jobchangeduration_OK button then btn_jobchangeduration_OK_Field1
    And I Click on dropdwn_ExpectedCTC button then dropdwn_ExpectedCTC_Field1
    And I Click on dropdwn_Expectedctc_Value button then dropdwn_Expectedctc_Value_Field1
    And I Click on btn_jobchangeduration_OK button then btn_jobchangeduration_OK_Field1
    And I Enter txt_additionaldetails_Qualfication as txt_additionaldetails_Qualfication_Field1 then txt_additionaldetails_Qualfication_Field2
    And I Enter txt_additionaldetails_PreviousCompany as txt_additionaldetails_PreviousCompany_Field1 then txt_additionaldetails_PreviousCompany_Field2
    And I Enter txt_additionaldetails_CurreComp as txt_additionaldetails_CurreComp_Field1 then txt_additionaldetails_CurreComp_Field2
    And I Enter txt_additionaldetails_CurrentLoca as txt_additionaldetails_CurrentLoca_Field1 then txt_additionaldetails_CurrentLoca_Field2
    And I Enter txt_additionaldetails_preferredComp as txt_additionaldetails_preferredComp_Field1 then txt_additionaldetails_preferredComp_Field2
    And I Enter txt_additionaldetails_preferredLoca as txt_additionaldetails_preferredLoca_Field1 then txt_additionaldetails_preferredLoca_Field2
    And I Enter txt_additionaldetails_Designation as txt_additionaldetails_Designation_Field1 then txt_additionaldetails_Designation_Field2
    And I Click on btn_additionaldetails_submit button then btn_additionaldetails_submit_Field1
    And I validate txt_setupmockinterviewpage value as txt_setupmockinterviewpage_Field1 then txt_setupmockinterviewpage_Field2

  @sanityTest
  Scenario: TC_SAN_009 -  Verify Menu - Jobseeker  & Interviewer 'Menu' as per new Req (and Functionality also)
    #JobSeeker
    Given I Relaunch the Rock Interview application
    When I Click on btn_Menu button then btn_Menu_Field1
    And I Click on btn_Dashboardmenu button then btn_Dashboardmenu_Field1
    And I Click on btn_Menu button then btn_Menu_Field1
    And I Click on btn_setupmockinterviewmenu button then btn_setupmockinterviewmenu_Field1
    And I Click on btn_Menu button then btn_Menu_Field1
    And I Click on btn_jobsmenu button then btn_jobsmenu_Field1
    And I Click on btn_Menu button then btn_Menu_Field1
    And I Click on btn_completedInterviewMenu button then btn_completedInterviewMenu_Field1
    And I Click on btn_Menu button then btn_Menu_Field1
    And I Click on btn_YourInterviewmenu button then btn_YourInterviewmenu_Field1
    And I Click on btn_Menu button then btn_Menu_Field1
    And I Click on btn_NotificationMenu button then btn_NotificationMenu_Field1
    And I Click on btn_Menu button then btn_Menu_Field1
    And I Click on btn_MyvideosMenu button then btn_MyvideosMenu_Field1
    And I Click on btn_Menu button then btn_Menu_Field1
    And I Click on btn_InvitefriendsMenu button then btn_InvitefriendsMenu_Field1
    And I Click on btn_Invitefriendsbackarrow button then btn_Invitefriendsbackarrow_Field1
    And I Click on btn_Menu button then btn_Menu_Field1
    And I Click from the btn_Faqmenu FAQ button then btn_Faqmenu_Field1
    And I Click on btn_Faqclose button then btn_Faqclose_Field1
    And I Click on btn_Menu button then btn_Menu_Field1
    And I Click on txt_settingsheader button then txt_settingsheader_Field1
    And I Click on btn_Menu button then btn_Menu_Field1
    And I Click on btn_logoutmenu button then btn_logoutmenu_Field1
    Then I validate btn_logoutmenu value as btn_logoutmenu_Field2 then btn_logoutmenu_Field3
    And I Click on btn_logout_cancel button then btn_logout_cancel_Field1
    And I Click on btn_Menu button then btn_Menu_Field1
    And I Click on btn_EditbuttonMenu button then btn_EditbuttonMenu_Field1
    Then I validate txt_Editpageheader value as txt_Editpageheader_Field1 then txt_Editpageheader_Field2

  @sanityTest
  Scenario: TC_SAN_010 - Verify Js/Int is able to 'Edit' and 'update' profile (Expect Mobile Number and Email Id)
    #JobSeeker
    Given I Relaunch the Rock Interview application
    When I Click on btn_Menu button then btn_Menu_Field1
    And I Click on btn_EditbuttonMenu button then btn_EditbuttonMenu_Field1
    Then I validate txt_Editpageheader value as txt_Editpageheader_Field1 then txt_Editpageheader_Field2
    And I Click on btn_SelectRole_EXPMonths button then btn_SelectRole_EXPMonths_Field1
    And I Click on btn_SelectRole_EXPchgvalues button then btn_SelectRole_EXPvalues_Field1
    And I Click on btn_Experience_OK button then btn_Experience_OK_Field1
    And I Click on clk_Additionaldetails_yes button then clk_Additionaldetails_yes_Field1
    And I Enter txt_additionaldetails_Qualfication as M.tech then txt_additionaldetails_Qualfication_Field2
    And I Enter txt_additionaldetails_PreviousCompany as Emphasis then txt_additionaldetails_PreviousCompany_Field2
    And I Enter txt_additionaldetails_CurreComp as LNT then txt_additionaldetails_CurreComp_Field2
    And I Enter txt_additionaldetails_CurrentLoca as Hyderabad then txt_additionaldetails_CurrentLoca_Field2
    And I Enter txt_additionaldetails_preferredComp as TCS then txt_additionaldetails_preferredComp_Field2
    And I Enter txt_additionaldetails_preferredLoca as Hyderabad then txt_additionaldetails_preferredLoca_Field2
    And I Click on btn_additionaldetails_submit button then btn_additionaldetails_submit_Field1
    And I validate txt_Dashboardheader value as txt_Dashboardheader_Field2 then txt_Dashboardheader_Field1

  @sanityTest
  Scenario: TC_SAN_013 -verify for free interview user can select  date & time and schedule Interview
    #JobSeeker
    Given I Relaunch the Rock Interview application
    And I Click on btn_Menu button then btn_Menu_Field1
    And I Click on clk_setupmockinterview button then clk_setupmockinterview_Field1
    And I Click on clk_SelectInterviewer button then clk_SelectInterviewer_Field1
    And I validate txt_FreevsPaidPopup value as txt_FreevsPaidPopup_Field2 then txt_FreevsPaidPopup_Field1
    And I Click on btn_popup_Free button then btn_popup_Free_Field1
    Then I validate txt_Date&Time value as txt_Date&Time_Field2 then txt_Date&Time_Field1
    When I Click on select_Date&Time button then select_Date&Time_Field1
    Then I validate txt_InterviewConfirmation_Header value as txt_InterviewConfirmation_Header_Field2 then txt_InterviewConfirmation_Header_Field1
    And I Verify txt_Free_Price is Exist then Price should display as 0
    And I Click on btn_Free_Confirm button then btn_Free_Confirm_Field1
    Then I validate txt_yourinterviewsheader value as txt_yourinterviewsheader_Field2 then txt_yourinterviewsheader_Field1

  @sanityTest
  Scenario: TC_SAN_015 -Verify Job seeker allowed to scheduled interview by choosing Paid option  by paying through  paytm or razor pay  option
    #JobSeeker
    Given I Relaunch the Rock Interview application
    And I Click on btn_Menu button then btn_Menu_Field1
    And I Click on clk_setupmockinterview button then clk_setupmockinterview_Field1
    And I Click on clk_SelectInterviewer button then clk_SelectInterviewer_Field1
    And I Click on btn_popup_Paid button then btn_popup_Paid_Field1
    Then I validate txt_InterviewerDetails value as txt_InterviewerDetails_Field2 then txt_InterviewerDetails_Field1
    And I Click on btn_ScheduleInterview button then btn_ScheduleInterview_Field1
    When I Click on select_Date&Time button then select_Date&Time_Field1
    Then I validate txt_InterviewConfirmation_Header value as txt_InterviewConfirmation_Header_Field2 then txt_InterviewConfirmation_Header_Field1
    And I Click on btn_Free_Confirm button then btn_Free_Confirm_Field2
    And I Click on btn_Payment_Razorpay button then btn_Payment_Razorpay_Field1
    And I Click on btn_Payment_NetBanking button then btn_Payment_NetBanking_Field1
    And I Click on btn_NetBanking_SBI button then btn_NetBanking_SBI_Field1
    And I Click on btn_NetBanking_Pay button then btn_NetBanking_Pay_Field1
    And I Click on btn_NetBanking_Success button then btn_NetBanking_Success_Field1
    Then I validate txt_yourinterviewsheader value as txt_yourinterviewsheader_Field2 then txt_yourinterviewsheader_Field1

  @sanityTest
  Scenario: TC_SAN_016 - Verify user able to scehdule interview from your interviews page after click on add interrview button
    #JobSeeker
    Given I Relaunch the Rock Interview application
    And I Click on btn_Menu button then btn_Menu_Field1
    And I Click on btn_YourInterviewTab button then btn_YourInterviewTab_Field1
    And I Click on btn_YourInterview_AddInterview button then btn_YourInterview_AddInterview_Field1
    And I Click on clk_SelectInterviewer button then clk_SelectInterviewer_Field1
    And I Click on btn_popup_Paid button then btn_popup_Paid_Field1
    Then I validate txt_InterviewerDetails value as txt_InterviewerDetails_Field2 then txt_InterviewerDetails_Field1
    And I Click on btn_ScheduleInterview button then btn_ScheduleInterview_Field1
    When I Click on select_Date&Time button then select_Date&Time_Field1
    Then I validate txt_InterviewConfirmation_Header value as txt_InterviewConfirmation_Header_Field2 then txt_InterviewConfirmation_Header_Field1
    And I Click on btn_Free_Confirm button then btn_Free_Confirm_Field2
    And I Click on btn_Payment_Razorpay button then btn_Payment_Razorpay_Field1
    And I Click on btn_Payment_NetBanking button then btn_Payment_NetBanking_Field1
    And I Click on btn_NetBanking_SBI button then btn_NetBanking_SBI_Field1
    And I Click on btn_NetBanking_Pay button then btn_NetBanking_Pay_Field1
    And I Click on btn_NetBanking_Success button then btn_NetBanking_Success_Field1
    Then I validate txt_yourinterviewsheader value as txt_yourinterviewsheader_Field2 then txt_yourinterviewsheader_Field1

  @sanityTest
  Scenario: TC_SAN_017 -verify user can take standard plan
    #JobSeeker
    Given I Relaunch the Rock Interview application
    And I Click on btn_Menu button then btn_Menu_Field1
    And I Click on clk_setupmockinterview button then clk_setupmockinterview_Field1
    And I Click on clk_SelectInterviewer button then clk_SelectInterviewer_Field1
    When I Click on btn_Popup_Getmembership button then btn_Popup_Getmembership_Field1
    And I Click on btn_StandardMembership button then btn_StandardMembership_Field1
    And I Click on btn_Membership_GetMem button then btn_Membership_GetMem_Field1
    And I Click on btn_Payment_Razorpay button then btn_Payment_Razorpay_Field1
    And I Click on btn_Payment_NetBanking button then btn_Payment_NetBanking_Field1
    And I Click on btn_NetBanking_SBI button then btn_NetBanking_SBI_Field1
    And I Click on btn_NetBanking_Pay button then btn_NetBanking_Pay_Field1
    And I Click on btn_NetBanking_Success button then btn_NetBanking_Success_Field1

  @sanityTest
  Scenario: TC_SAN_018 -verify user can update there Plan
    #JobSeeker
    Given I Relaunch the Rock Interview application
    And I Click on btn_Menu button then btn_Menu_Field1
    And I Click on btn_Dashboardmenu button then btn_Dashboardmenu_Field1
    When I Click on btn_Footer_MembershipTab button then btn_Footer_MembershipTab_Field1
    Then I validate txt_yourastandardmember value as txt_yourastandardmember_Field2 then txt_yourastandardmember_Field1
    And I Click on btn_PremiumMembership button then btn_PremiumMembership_Field1
    And I Click on btn_UpgradeMembership button then btn_UpgradeMembership_Field1
    And I Click on btn_Payment_Razorpay button then btn_Payment_Razorpay_Field1
    And I Click on btn_Payment_NetBanking button then btn_Payment_NetBanking_Field1
    And I Click on btn_NetBanking_SBI button then btn_NetBanking_SBI_Field1
    And I Click on btn_NetBanking_Pay button then btn_NetBanking_Pay_Field1
    And I Click on btn_NetBanking_Success button then btn_NetBanking_Success_Field1

  @sanityTest
  Scenario: TC_SAN_030 - verify Js can registered for the training
    #JobSeeker
    Given I Relaunch the Rock Interview application
    When I Click on btn_Footer_Training button then btn_Footer_Training_Field1
    And I Click on btn_training_list button then btn_training_list_Field1
    And I Click on btn_training_Pay button then btn_training_Pay_Field1
    And I Click on btn_Payment_Razorpay button then btn_Payment_Razorpay_Field1
    And I Click on btn_Payment_NetBanking button then btn_Payment_NetBanking_Field1
    And I Click on btn_NetBanking_SBI button then btn_NetBanking_SBI_Field1
    And I Click on btn_NetBanking_Pay button then btn_NetBanking_Pay_Field1
    And I Click on btn_NetBanking_Success button then btn_NetBanking_Success_Field1

  #
  @sanityTest
  Scenario: TC_SAN_031 - Verify JS able to view membership discount
    #JobSeeker
    Given I Relaunch the Rock Interview application
    When I Click on btn_Footer_Training button then btn_Footer_Training_Field1
    And I Verify txt_training_discount is Exist then Discounted price should display

  @sanityTest
  Scenario: TC_SAN_038 - Verify JS/INT can chat with admin
    #JobSeeker
    Given I Relaunch the Rock Interview application
    When I Click on btn_Chat_Footer button then btn_Chat_Footer_Field1
    And I Click on btn_chat_admin button then btn_chat_admin_Field1
    And I Enter btn_chat_textbar as btn_chat_textbar_Field1 then btn_chat_textbar_Field2
    And I Click on btn_chat_sendbutton button then btn_chat_sendbutton_Field1

  #
  @sanityTest
  Scenario: TC_SAN_039 - Verify 'Notifications' (Welcome, Interview Scheduled,training Suggestion , Training approval)
    #JobSeeker
    Given I Relaunch the Rock Interview application
    When I Click on btn_Menu button then btn_Menu_Field1
    And I Click on btn_NotificationMenu button then btn_NotificationMenu_Field1
    And I Verify btn_Notification_ScheduleIntervie is Exist then schedule Interview Notification should display

  @sanityTest
  Scenario: TC_SAN_041 - Verify JS/INT able to invite friend from hamburg menu
    #JobSeeker
    Given I Relaunch the Rock Interview application
    When I Click on btn_Menu button then btn_Menu_Field1
    And I Click on btn_InvitefriendsMenu button then btn_InvitefriendsMenu_Field1
    And I Click on btn_invitefriend button then btn_invitefriend_Field1
    And I Click on btn_trainingshare_gmail button then btn_trainingshare_gmail_Field1
    And I Enter txt_gmail_recipient as txt_gmail_recipient_Field1 then txt_gmail_recipient_Field2
    And I Click on btn_gmail_send button then btn_gmail_send_Field1
    And I Click on btn_Invitefriendsbackarrow button then btn_Invitefriendsbackarrow_Field1

  @sanityTest
  Scenario: TC_SAN_043 - Verify 'Help'
    #JobSeeker
    Given I Relaunch the Rock Interview application
    When I Click on btn_Help button then btn_Help_Field1
    And I Click on btn_Help_email button then btn_Help_email_Field1
    And I Enter txt_help_email as txt_help_email_Field1 then txt_help_email_Field2
    And I Click on btn_help_email_send button then btn_help_email_send_Field1

  @sanityTest
  Scenario: TC_SAN_044 - verify click on FAQ menu JS/INT should navigate to in app faq page
    #JobSeeker
    Given I Relaunch the Rock Interview application
    And I Click on btn_Menu button then btn_Menu_Field1
    And I Click from the btn_Faqmenu FAQ button then btn_Faqmenu_Field1
    When I validate txt_FAQheader value as txt_FAQheader_Field1 then txt_FAQheader_Field2
    And I validate txt_faq_JS value astxt_faq_JS_Field1 then txt_faq_JS_Field2
    And I Click on btn_Faqclose button then btn_Faqclose_Field1

  @sanityTest
  Scenario: TC_SAN_049 - Verify full time job details in job detail page
    #JobSeeker
    Given I Relaunch the Rock Interview application
    When I Click on btn_Menu button then btn_Menu_Field1
    And I Click on btn_jobsmenu button then btn_jobsmenu_Field1
    And I Click on btn_job_details button then btn_job_details_Field1
    And I validate btn_jobs_jobdescription value as btn_jobs_jobdescription_Field1 then btn_jobs_jobdescription_Field2
    And I validate txt_jobs_website value as txt_jobs_website_Field1 then txt_jobs_website_Field2
    And I validate txt_jobs_video value as txt_jobs_video_Field1 then txt_jobs_video_Field2
    And I validate txt_jobs_abouttheCompany value as txt_jobs_abouttheCompany_Field1 then txt_jobs_abouttheCompany_Field2
    And I Click on btn_jobs_jobdescription button then btn_jobs_jobdesc_Field1
    And I validate txt_jobs_Salary value as txt_jobs_Salary_Field1 then txt_jobs_Salary_Field2
    And I Click on btn_jobs_Apply button then btn_jobs_Apply_Field2

  @sanityTest
  Scenario: TC_SAN_052 - Verify User able to share the job from job list page
    #JobSeeker
    Given I Relaunch the Rock Interview application
    When I Click on btn_Menu button then btn_Menu_Field1
    And I Click on btn_jobsmenu button then btn_jobsmenu_Field1
    And I Click on btn_jobs_share button then btn_jobs_share_Field1
    And I Click on btn_trainingshare_gmail button then btn_trainingshare_gmail_Field1
    And I Enter txt_gmail_recipient as txt_gmail_recipient_Field1 then txt_gmail_recipient_Field2
    And I Click on btn_gmail_send button then btn_gmail_send_Field1

  @sanityTest
  Scenario: TC_SAN_055 - Verify JS/INT able to record ,play & delete videos in my videos page
    #JobSeeker
    Given I Relaunch the Rock Interview application
    And I Click on btn_Menu button then btn_Menu_Field1
    And I Click on btn_MyvideosMenu button then btn_MyvideosMenu_Field1
    When I Click on btn_Myvideo_Plus button then btn_Myvideo_Plus_Field1
    And I Click on btn_myvideos_options_camera button then btn_myvideos_options_camera_Field1
    And I Click on btn_camera_shutter button then btn_camera_shutter_Field1
    And I Click on btn_camera_shutter button then btn_camera_shutter_Field2
    And I Click on btn_cameravideo_Save button then btn_cameravideo_Save_Field1
    And I Enter txt_Videoname as txt_Videoname_Field1 then txt_Videoname_Field2
    And I Click on btn_video_Save button then btn_video_Save_Field1
    And I Click on btn_video_permission_Allow button then btn_video_permission_Allow_Field1
    And I Click on btn_video_play button then btn_video_play_Field1
    And I Click on btn_video_delete button then btn_video_delete_Field1
    And I Click on btn_video_delete_yes button then btn_video_delete_yes_Field1

  @sanityTest
  Scenario: TC_SAN_059 - Verify JS/INT is able to share training from training list page through social media
    #JobSeeker
    Given I Relaunch the Rock Interview application
    And I Click on btn_Menu button then btn_Menu_Field1
    And I Click on btn_Dashboardmenu button then btn_Dashboardmenu_Field1
    When I Click on btn_Footer_Training button then btn_Footer_Training_Field1
    And I Click on btn_training_share button then btn_training_share_Field1
    And I Click on btn_trainingshare_gmail button then btn_trainingshare_gmail_Field1
    And I Enter txt_gmail_recipient as txt_gmail_recipient_Field1 then txt_gmail_recipient_Field2
    And I Click on btn_gmail_send button then btn_gmail_send_Field1

  @sanityTest
  Scenario: TC_SAN_045 - Verify, by tapping on Rate Us menu js/int should naviagtes to play store
    #JobSeeker
    Given I Relaunch the Rock Interview application
    When I Click on btn_Menu button then btn_Menu_Field1
    And I Click on btn_Rateusmenu button then btn_Rateusmenu_Field1
    And I Verify txt_rateus_playstore is Exist then Google Play Text should display

  @sanityTest
  Scenario: TC_SAN_020 - Verify interviewer should display with assign interview (with interview details and jobseeker name)
    #Interviewer
    Given I launch the Rock Interview application
    And I Click on TourSkip button then TourSkip_Field1
    And I Enter txt_EnterMobileNumber as txt_EnterINTMobileNumber_Field1 then txt_EnterMobileNumber_Field2
    And I Click on btn_SendOTP button then btn_SendOTP_Field1
    And I Enter static OTP as txt_INT_EnterOTP_FIELD1
    And I Click on btn_Menu button then btn_Menu_Field1
    When I Click on btn_INT_Schedulednterview button then btn_INT_Schedulednterview_Field1
    Then I validate btn_INT_Schedulednterview_Name value as txt_SelectRole_NameField_Field1 then btn_INT_Schedulednterview_Name_Field1

  @sanityTest
  Scenario: TC_SAN_021 - Verify interviewer is able to download the  jobseeker's resume.
    #Interviewer
    Given I Relaunch the Rock Interview application
    And I Verify btn_INT_Schedulednterview_Resumedownload is Exist then Js resume should  be downloaded

  @sanityTest
  Scenario: TC_SAN_022 - Verify interviewer able to cancel assigned interview.
    #Interviewer
    Given I Relaunch the Rock Interview application
    When I Click on btn_INT_Schedulednterview_Cancel button then btn_INT_Schedulednterview_Cancel_Field1
    And I Click on txt_scheduleInterview_CancelInterview_Yes button then txt_scheduleInterview_CancelInterview_Yes_Field1

  @sanityTest
  Scenario: TC_SAN_023 - Verify interviewer able to update 'Bank Details'
    #Interviewer
    Given I Relaunch the Rock Interview application
    And I Click on btn_Menu button then btn_Menu_Field1
    When I Click on clk_bankdetailstab button then clk_bankdetailstab_Field1
    And I Click on clk_BankName button then clk_BankName_Field1
    #And I Enter txt_Enteryourbankdetails as txt_Enteryourbankdetails_Field1 then txt_Enteryourbankdetails_Field2
    And I Click on clk_BankRadiobutton button then clk_BankRadiobutton_Field1
    And I Click on clk_Bankselect_Checkmark button then clk_Bankselect_Checkmark_Field1
    And I Click on txt_Bank_AccNumber button then Pass
    And I Enter txt_Bank_AccNumber as 6146666676 then txt_Bank_AccNumber_Field2
    And I Click on txt_Bank_IFSCCode button then Pass
    And I Enter txt_Bank_IFSCCode as txt_Bank_IFSCCode_Field1 then txt_Bank_IFSCCode_Field2
    And I Click on txt_Bank_BranchName button then Pass
    And I Enter txt_Bank_BranchName as txt_Bank_BranchName_Field1 then txt_Bank_BranchName_Field2
    And I Click on txt_Bank_Submit button then txt_Bank_Submit_Field1

  @sanityTest
  Scenario: TC_SAN_025 - Verify interviewer can create training
    #Interviewer
    Given I Relaunch the Rock Interview application
    When I Click on btn_Footer_Training button then btn_Footer_Training_Field1
    And I Click on btn_training_Plusbutton button then btn_training_Plusbutton_Field1
    And I Enter txt_training_title as txt_training_title_Field1 then txt_training_title_Field2
    And I Click on clk_training_checkmark button then clk_training_checkmark_Field1
    And I Click on btn_training_Plusbutton button then btn_training_Plusbutton_Field2
    And I Enter txt_training_topic as txt_training_topic_Field2 then txt_training_topic_Field1
    And I Enter txt_training_time as txt_training_time_Field2 then txt_training_time_Field1
    And I Enter txt_training_price as txt_training_price_Field2 then txt_training_price_Field1
    And I Click on btn_training_Save>btn_training_Cancel buttons then btn_training_Save_Field1

  @sanityTest
  Scenario: TC_SAN_026 - verify int can Suggest training  one to one training from complete interview page after completing the training
    #Interviewer
    Given I Relaunch the Rock Interview application
    And I Click on btn_training_suggest button then btn_training_suggest_Field1
    And I Click on btn_training_Suggest_ok button then btn_training_Suggest_ok_Field1

  @sanityTest
  Scenario: TC_SAN_027 - verify int can view the training details after creating training
    #Interviewer
    Given I Relaunch the Rock Interview application
    Then I validate txt_training_titlename value as txt_training_titlename_Field2 then txt_training_titlename_Field1
