@mustapassTest
Feature: sin
Scenario: TC_MS_REINT _006 verify employer can view JS's interview 
                  When I launch the Rock Interview application 
                  And I Logged in with JS number
                  And I Setup Mock Interview as Paid
                  And I open the RI Admin Page
                  And I assign the interviewer for interview
                  And I complete the interview
                  When I Navigate to RockEnterprise Page
                  And I close the RE broucher popup
                  And I login RE with Platinum
                  And I search for profile with Linux Development and Bangalore
                  And Employer can view JS interview
@mustapassTest            
Scenario: TC_MS_REINT _007,TC_MS_REINT _020 verify employer can view users updated details ,
                   Verify the Js Resume and app skills should display in Profile details 
                  Given I launch the Rock Interview application 
                  And I Logged in with JS number
                  And App user Updated Profile details
                  When I Navigate to RockEnterprise Page
                  And I close the RE broucher popup
                  And I login RE with Platinum
                  And I search for profile with AppTest and Bangalore
                  Then Employer can view Appusers updated details
@mustapassTest    
Scenario: TC_MS_REINT _019 Verify Js Freelaancer profile should display when employer search with js skill & freelancer 
                  Given I Navigate to RockEnterprise Page
                  And I close the RE broucher popup
                  And I login RE with Platinum
                  And I search for profile with Linux Development and Bangalore
                  And RE Viewed Js Freelaancer profile
@mustapassTest                  
Scenario: TC_MS_REINT _012 verify employer able to view Job applied details
                  Given I Navigate to RockEnterprise Page
                  And   I close the RE broucher popup
                  And   I login RE with Platinum
                  And   I post the Gig job from RE
                  When I launch the Rock Interview application 
                  And I Logged in with JS number
                  And I verify the Gig job details from jobs page
                  And I Apply job in app
                  Then I Navigate to RockEnterprise Page
                  And I close the RE broucher popup
                  And   I login RE with Platinum
                  And Employer able to view Job applied details
         #############################################################################
#@mustapassTest
#Scenario: TC_MP_WEB_INT_01&02 - Verify the interviews cancelled, completed, scheduled shoud display in all field in interviews page&Verify int cancelled interviews in app should display in cancelled field in website
                  #Given I launch the Rock Interview application 
                  #And I Logged in with JS number
                  #And I Setup Mock Interview as Paid
                  #And I open the RI Admin Page
                  #And I assign the interviewer for interview
#Interview 2                 
                  #And I launch the Rock Interview application 
                  #And I Logged in with JS number
                  #And I Setup Mock Interview as Paid
                  #And I open the RI Admin Page
                  #And I assign the interviewer for interview
                  #And I complete the interview
#Interview 3
                  #And I launch the Rock Interview application 
                  #And I Logged in with JS number
                  #And I Setup Mock Interview as Paid
                  #And I open the RI Admin Page
                  #And I assign the interviewer for interview
#Web Integration                 
                  #Then I Launch the WebApp Page
#	                And I close the how it helps popup
#	                And I Login with INT Number
#	                And I Viewed Scheduled,Completed,Cancelled interviews in Interviews page
#@mustapassTest
#Scenario: TC_MP_WEB_INT_04 - Verify js/int submitted feedback in app, should reflect in website 
                  #Given I launch the Rock Interview application 
                  #And I Logged in with JS number
                  #And I give feedback to interviewer
                  #Then I Launch the WebApp Page
#	                And  I close the how it helps popup
#	                And  I Login with  Numberihetw
#	                And I veryfied JS App Feedback in web
@mustapassTest	                
Scenario: TC_MS_ADM_RE_02&05&06&07&04 - Verfiy admin Should able to Upload Pdf/Mpd/Doc/Word   file for Report/Resume/video field from Interviews page
                           Given I open the RI Admin Page
                           And I search with JS number
                           And Admin uploaded Pdf/Video files in Report files
                           #And Admin verified File Formats in Reports popup
                           #And Admin downloaded Pdf/Video files in Reports
#@mustapassTest                           
#Scenario: TC_MS_ADM_RE_03	- Verify Admin should upload report/Resume/Video file multiple times from interviews page
                           #Given I open the RI Admin Page
                           #And I search with JS number
                           #And Admin downloaded Pdf/Video files in Reports multiple times
          ###################################################################################
#@mustapassTest
#Scenario: TC_MS_ADM_NN_04&TC_MS_ADM_NN_05 - verify admin should able to send Image notification to All base on  filter from new notification page&verify admin should able to send Image notification to selected user from new notification page base on filter 
                    #Given I open the RI Admin Page
                    #And Admin send New Notification to All Users
                    #And Admin send New Notification to Selected Users
#@mustapassTest          
#Scenario: TC_MP_ADM_AT_04 - Verify when admin not added interviwer error message should display after click on save button in create training popup
                       #Given I open the RI Admin Page
                       #And Admin View Interviewer not Added Error toast message
           ############################################################################
#@mustapassTest
#Scenario: TC_MS_ADM_PP_02&TC_MS_PP_05&TC_MS_ADM_PP_07 - Verify Admin should able to Accept role change requested user
            #Verify admin should able to view role changed user in Interview profile page
            #verify admin able to Download JS/INT resume 
             #Given I open the RI Admin Page
             #And I upload the JS resume from admin page
             #And I launch the Rock Interview application
             #And I Logged in with JS number
             #And I request for Rolechange
             #Given I open the RI Admin Page
             #And I Aprove the Rolechange Request
#@mustapassTest        
#Scenario: TC_MS_ADM_PP_03 - Verify Admin should able to Reject role change requested user
            #Given I open the RI Admin Page
            #And I upload the JS resume from admin page
            #When I launch the Rock Interview application
            #And I Logged in with JS number
            #And I request for Rolechange
            #And I open the RI Admin Page
            #And I Reject the Rolechange Request
#@mustapassTest   
#Scenario: TC_MP_ADM_TEC_001 -	verify admin able to add new technology 
            #Given I open the RI Admin Page
            #Then Admin create Technology
#@mustapassTest         
#Scenario: TC_MS_ADM_PP_04&TC_MS_ADM_PP_06 - verify admin able to view and edit JS details 
             #verify admin able to view and edit  int detail                                                           
               #Given I open the RI Admin Page
               #And Admin edit JS profile details
#@mustapassTest        
#Scenario: TC_MS_ADM_PP_06 - verify admin able to view and edit  int detail              
               #Given I open the RI Admin Page
               #And Admin edit INT profile details
         #################################################################################
#@mustapassTest
#Scenario: TC_MP_WEB_TR_001 Verify in empty search in Search trainingstab, user should able to view latest 200 trainings posted in Trainings page
          #Given I Launch the WebApp Page
#	        And I close the how it helps popup
#	        And I verify the Training count
#@mustapassTest
#Scenario: TC_MP_WEB_TR_003&005 Verify Admin automatically  shared training for all technologies should display in JS All tab page
             #Given I open the RI Admin Page
             #When I Create the training
             #Then I share the admin created training
             #When I Launch the WebApp Page
             #Then I close the how it helps popup
             #And  I Login with JS Number
             #And User navigated to Trainings page from side menu
             #And I verify Admin Automatically shared training in JS All Tab
             #And I View Int details in Website under trainer details
#@mustapassTest
#Scenario: TC_MP_WEB_TR_002&008 - 'Verify INT shared to many training for all technologies  should display in JS All tab page
             #And I launch the Rock Interview application
             #And I Shared the one to many training
             #And I open the RI Admin Page
             #And Admin Approve and Complete the training
             #And I Logged in with JS number
             #And I Enter static OTP as 890483
             #And I register the int training from app
             #And I Launch the WebApp Page
             #And I Logged in with JS number
             #And I View App js registered training in webapp
             #And I View Int Shared Training in All tab
    ################################################################################
Scenario: TC_MP_LO_001 - verify user able to logout from all the pages
        Given I launch the Rock Interview application 
        And I Logout from All the pages
@mustpassTest  
Scenario: TC_MP_CT_003&TC_MP_CT_004- verify Js/Int can create training with 150 mb all type of 3 attachments
      Given I launch the Rock Interview application 
      And I Create the Int training
      And I View Trainings based on filter in suggested tab
#@mustpassTest  
#Scenario: TC_MP_ST_005 - verify Js/Int can create training with 150 mb all type of 3 attachments
      #Given I launch the Rock Interview application 
      #And I Create the Int training
      #And I View Trainings based on filter in suggested tab
#@mustpassTest  
#Scenario: TC_MP_ST_004 - verify JS/INT can view INT & Admin one to one suggested training in suggested page 
          #Given I launch the Rock Interview application 
          #And I Shared the one to one training
          #And I open the RI Admin Page
          #And Admin Approve and Complete the training
          #And I Create the training
          #And I Suggest Admin One to One Training to JS
          #And I Logged in with JS number
          #And I view INT One to One Trainings
          #And I view Admin One to One Trainings
#@mustpassTest        
#Scenario: TC_MP_E/A CHT_009	- Verify Employer should able to block INT/JS
         #Given I Navigate to RockEnterprise Page
         #And I login RE with Platinum
         #And I search for profile with Linux Development and Bangalore
         #And Employer send message to App user
         #And Employer blocked the user
         #And I launch the Rock Interview application
         #And I Logged in with JS number 
         #And I View Employer Blocked text in RI Chat
@mustpassTest        
Scenario: TC_MP_AGC_004 -  Verify Multiple group chat should display in Group chat tab after admin created
        Given I open the RI Admin Page
        And I create the multiple chat groups from admin chat
        Given I launch the Rock Interview application
        And I Verify Admin created multiple group chats in App Group chat
        ###########################################################
#@mustpassTest  
#Scenario: TC_MP_MB_005 & TC_MP_MB_006&07&08 Verify Interviews count in Premium plan  When free interview is available
      #Given I launch the Rock Interview application
      #When I select the premium membership
      #And I count Interviews in premium plan with free interview
      #And I Setup Mock Interview as Free
      #And I count Interviews in premium plan without free interview
      #And I Setup Mock Interview as Membership Interview
#@mustpassTest  
#Scenario: TC_MP_MB_011 Verify user should schedueled interview after upgarde the plan 
       #Given I launch the Rock Interview application
       #And I Setup Mock Interview as Membership Interview
#@mustpassTest  
#Scenario: TC_MP_MN_002 & TC_MP_MN_003 verify JS/INT2  scheduled interview with interviewer should display in Assigned(mentor) tab 
     #Given I launch the Rock Interview application
     #When I Setup Mock Interview as Membership Interview
     #And I open the RI Admin Page
     #And I search with JS number
     #And I assign the interviewer for interview
     #Then I launch the Rock Interview application
     #And I Logged in with INT number
     #And I Click on btn_Menu button then btn_Menu_Field1
     #And I Click on btn_Interviews button then btn_Interviews_Field1 
     #And I verify the scheduled interviews in app interviews page
@mustpassTest      
Scenario: TC_MP_MN_008 verify Int able to view JS/INT2 submited feedback in Assigned(mentor) tab 
     Given I launch the Rock Interview application
     When I Setup Mock Interview as Membership Interview
     And I open the RI Admin Page
     And I search with JS number
     And I assign the interviewer for interview
     And I complete the interview 
     And I launch the Rock Interview application
     And I give feedback to Interviewer
     And I Logout from RI Application
     Then I launch the Rock Interview application
     And I Logged in with INT number
     And I validate JS feedback 
