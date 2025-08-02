@mustapassTest
Feature: RI - Mustpass 
#Scenario: TC_MP_WEB_LU_01&02 - Verify JS/Int updated profile in app should display in website and vise versa
           #Given I Launch the WebApp Page
#	         And I close the how it helps popup
#	         And I Login with JS Number  
#	         And I verify the App details in webapp
#@mustapassTest
#Scenario: TC_MP_WEB_JB_04 -	Verify js applied job in app, applied should display for that job in web site and vise versa
           #Given I Launch the WebApp Page
#	         And I close the how it helps popup
#	         And I Login with JS Number  
#	         And I verify the job applied text in webapp
#@mustapassTest
#Scenario: TC_MS_ADM_INT_03 - verify admin can view interview details
        #Given I open the RI Admin Page
        #And I select the interviews menu from admin
        #And I search with JS number
        #And I verify the interview details in Admin
@mustapassTest
Scenario: TC_MS_ADM_INT_05 - Verify admin able to view & download pdf after INT & js  giving feedback
        Given I open the RI Admin Page
        And I select the interviews menu from admin
        And I search with JS number
        And I verify the short feedback in Admin
	      #########################################################################
#@mustapassTest   
#Scenario: TC_MP_AGMC_001&002 - Verify the Chat Icon UI in user list page and User Deatils page
            #Given I launch the Rock Interview application
            #And I verify the chat icon in group user details page      
#@mustapassTest
#Scenario: TC_RESK_001 - Verify after login to app profile should dispslay as JS bydefault with Uploaded details in profile page
           #Given I Navigate to RockEnterprise Page 
           #And I login RE with Platinum 
           #And I upload the details in reskilling page
           #And I launch the Rock Interview application
           #And I validate the reskilling details in app profile page
#@mustapassTest
#Scenario: TC_RESK_007&008 - verify int should able to suggest training to Employer's users 
                  #Given I launch the Rock Interview application
                  #And I Shared the one to one training
                  #And I open the RI Admin Page
                  #And Admin Approve and Complete the training
                  #And I Logout from RI Application
                  #And I Logged in with JS number
                  #And I Enter static OTP as 890483 
                  #And I view INT One to One Trainings
                  #And I register the int training from app
#@mustapassTest
#Scenario: TC_RESK_009 - verify int able to view employer user registration details  
                #Given I Navigate to RockEnterprise Page 
                #And I verify the register details in reskilling page 
#@mustapassTest
#Scenario: TC_MP_MOTO_003 - Verify user should able to send Request from Mentor one to one chat
          #Given I launch the Rock Interview application
          #And I edit the Int skill in edit profile
          #And I Logout from RI Application
          #And I Logged in with JS number
          #And I Enter static OTP as 890483
          #And I search with technology and send request
          #And I Logout from RI Application
#@mustapassTest 
#Scenario: TC_MP_MOTO_0010 - Verify chat blink should display in all pages when message/Attachment/Link  send in members chat
             #Given I launch the Rock Interview application
             #And I Logged in with INT number
             #And I Enter static OTP as 385621
             #And I verify the chat blink in all pages         
     ###############################################################################  
#@mustapassTest     
#Scenario: TC_MP_MEM_001 - Verify Click on Members tab from groups /Employers tab  user should navigates to Members tab
        #Given I launch the Rock Interview application
        #And User navigates to member chat page
#@mustapassTest
#Scenario: TC_MP_MEM_003 - Verify  user should navigates to  one to one chat detail page from Group chat detail page        
         #Given I launch the Rock Interview application
         #And User navigates to onetoone chat details page
#@mustapassTest
#Scenario: TC_MP_MEM_005&06&009&0010&0011&0014&TC_MP_MOTO_012&003&007&008&009&TC_MP_AGMC_004&005&007&008&009&0010&0011&0013 - Verify user should able to send Request from one to one chat
         #Given I launch the Rock Interview application
         #And User send request/msg/links to other user from group chat list page 
         #And I Logout from RI Application
         #And I Logged in with INT number
         #And I Enter static OTP as 385621    
         #And I verify the request/accept/block/unblock and from member chat details page  
#@mustapassTest
#Scenario: TC_MS_ADM_INTT_02 - verify admin able to  view training details 
        #Given I launch the Rock Interview application
        #And I Shared the one to one training
        #And I open the RI Admin Page
        #And admin able to view training details
#@mustapassTest
#Scenario: TC_MS_ADM_INTT_03 - Verify Admin can view Registered JS details 
        #Given I launch the Rock Interview application
        #And I Shared the one to one training
        #And I open the RI Admin Page
        #And Admin Approve and Complete the training
        #And I Logged in with JS number
        #And I Enter static OTP as 890483
        #And I register the int training from app
        #And I Logout from RI Application
        #And I open the RI Admin Page
        #And admin able to view register training details
#@mustapassTest
#Scenario: TC_RHID_002 - Verify Hring id should be unique for different users
        #Given I launch the Rock Interview application 
        #And I verify the rock hiring ids  
#@mustapassTest
#Scenario: TC_RHID_003 - Verify user can schedule free interview from Hiring Id page
         #Given I launch the Rock Interview application 
         #And I Select the Scedule Interview button from hiring id page
         #And I Scedule Interview from hiring id as Free
#@mustapassTest
#Scenario: TC_RHID_004&005 - Verify user can schedule  paid  interview from Hiring Id page
          #Given I launch the Rock Interview application 
          #And I Select the Scedule Interview button from hiring id page 
          #And I Scedule Interview from hiring id as Paid  
#@mustapassTest
#Scenario: TC_RHID_006 - Verify user can schedule  interview membership Interview from Hiring Id page
           #Given I launch the Rock Interview application 
           #And I Select the Scedule Interview button from hiring id page 
           #And I Scedule Interview from hiring id as Membership Interview
#@mustapassTest
#Scenario: TC_RHID_008 - Verify User should Share  Hiring ID by  any social media and after click on link user able to view user  profile in enterprise 
          #Given I launch the Rock Interview application
          #And I shared the hiring id from hiring id page   
         ####################################################################
#@mustapassTest
#Scenario: TC_MP_MB_0012 - Verify user upgrade standard to premium plan , remaining interviews & days should add upgrade 
     #Given I launch the Rock Interview application
     #And I select the standard membership
     #And I verify the interviews count for standardplan
     #And I select the upgrade membership
     #And I verify the interviews count for premiumplan
#@mustapassTest
#Scenario: TC_MP_JB_003&018 - verify jobs should display in job list page when skills are not present in jobs page 
    #Given I launch the Rock Interview application
    #And I verify the jobs count and job share from job list page
#@mustapassTest
#Scenario: TC_MP_MT_005 - verify JS/INT should able to  view trainings by change the filter vales in my training page
        #Given I launch the Rock Interview application
        #And I verify training filters from training list page
#@mustapassTest
#Scenario: TC_MP_MT_007 - verify int should able to suggest one to one training  
     #Given I launch the Rock Interview application
     #And I Shared the one to one training
#@mustapassTest
#Scenario: TC_MP_MT_009 - verify int able to suggest Training to all training
        #Given I launch the Rock Interview application
        #And I Shared the one to many training  
#@mustapassTest
#Scenario: TC_MP_MT_011 - verify int able to view registered user & training status in training detail page
       #Given I launch the Rock Interview application
       #And I Shared the one to many training 
       #And I verify the register users and training status
#@mustapassTest
#Scenario: TC_MP_MT_012 -  Verify when JS/INT click on the suggest to JS/ALL button from admin created training, u cant share this training toast message should display
     #Given I open the RI Admin Page
     #And I verify the toast message for admin shared training 
#@mustapassTest
#Scenario: TC_MP_MT_013 - verify JS/INT can suggest multipule trainings to multipule jobseekers
          #Given I launch the Rock Interview application
          #And I create the multiple trainings from app     
        #############################################################################
#@mustapassTest
#Scenario: TC_MP_CER_0010 - Verify user should able to download single certifiacte multiple times
       #Given I open the RI Admin Page
       #When I upload a Certificate for JS
       #And I launch the Rock Interview application
       #And I select the certificates menu
       #Then I download the single certificate multiple times
#@mustapassTest
#Scenario: TC_MP_CER_0011 - Verify User should able to downlaod multiple certifiactes mutliple times
       #Given I open the RI Admin Page
       #When I upload a Certificate for JS
       #And And I upload a Certificate for JS
       #And I upload a Certificate for JS
       #And I launch the Rock Interview application
       #And I select the certificates menu
       #Then I download the certificates multiple times
#@mustapassTest
#Scenario: TC_MP_SCI_008&009 - verify JS/INT2  able to give feedback on completed interview 
         #Given I launch the Rock Interview application
         #And I Setup Mock Interview as Membership Interview
         #When I open the RI Admin Page
         #And I search with JS number
         #And I assign the interviewer for interview
         #And I complete the interview
         #And I launch the Rock Interview application
         #And I Logged in with INT number
         #And I Enter static OTP as 385621
         #And I submit the Feedback
         #And I Logout from RI Application
         #And I Logged in with JS number
         #And I Enter static OTP as 890483
         #And I submit the Jobseekar feedback
         #And I verify the interviewer feedback 
#@mustapassTest
#Scenario: TC_MP_AGC_012 - Verify when JS left the gropup,  Group chat should deleted & Group chat deleted successfully toast message should dispaly
         #Given I open the RI Admin Page
         #And I create the admin chat group
         #And I launch the Rock Interview application
         #And I left the Groupchat
         #And I verify the user left group chat from group chat list page
@mustapassTest
Scenario: TC_MP_AGC_016 - Verify Join groups should display below Admin created Groups In Group chat list page
         Given I open the RI Admin Page
         And I create the admin chat group 
         And I launch the Rock Interview application
         And I verify the Join group from group chat list page
#@mustapassTest
#Scenario: TC_MP_SCI_004 - Verify JS/INT2 can view  Interviewer skipped Interview details Schedule tab
           #Given I launch the Rock Interview application
#	         When I select the setup interview menu
#	         And I Setup Mock Interview as Membership Interview
           #And I verify the scheduled interviews in app interviews page
#@mustapassTest
#Scenario: TC_MP_SCI_005 - verify JS/INT2  can view Membership interview in Schedule tab           
           #Given I launch the Rock Interview application
           #And I Setup Mock Interview as Membership Interview
           #And I verify the scheduled interviews in app interviews page
#@mustapassTest
#Scenario: TC_RESK_002&003&004 - Verify Employer schedued interviews should display in interviews page 
           #Given I Navigate to RockEnterprise Page 
           #And I login RE with Platinum 
           #And I upload the details in reskilling page
           #And I Re scheduleee the interview
           #When I open the RI Admin Page
           #And I search with JS number
           #And I assign the interviewer for interview
           #Then I launch the Rock Interview application
           #And I verify the Employer scedule interview details
           #And I download the resume for employer scedule interview
#@mustapassTest
#Scenario: TC_RESK_002&003&004 - Verify Employer schedued interviews should display in interviews page 
          #Given I launch the Rock Interview application
          #And I cancel the employer scedule interview        
#@mustapassTest  
#Scenario: TC_RESK_005&006 - verify user able to schedule free interview after employer schedule interview           
        #Given I Navigate to RockEnterprise Page
        #And I login RE with Platinum 
        #And I upload the details in reskilling page
        #And I Re scheduleee the interview
        #When I launch the Rock Interview application
        #And I Logged in with JS number
        #And I Enter static OTP as 890483
        #And I Setup Mock Interview as Free
        #And I Logout from RI Application
        #And I open the RI Admin Page
        #And I search with JS number
        #And I assign the interviewer for interview
        #And I complete the interview 
        #Then I launch the Rock Interview application
        #And I Logged in with INT number
       #And I Enter static OTP as 385621
       #And I submit the Feedback
#@mustapassTest
#Scenario: TC_MP_REP_002 - Verify Click on disabled report/AV buttons hint text should display in feedback tab from Interviews page
       #Given I launch the Rock Interview application
       #And I Setup Mock Interview as Membership Interview
       #And I open the RI Admin Page
       #And I search with JS number
       #And I assign the interviewer for interview
       #When I complete the interview 
       #And I launch the Rock Interview application
       #And I Logged in with INT number
       #And I Enter static OTP as 385621
       #And I submit the Feedback
       #And I Logout from RI Application
       #And I Logged in with JS number
       #And I Enter static OTP as 890483
       #Then I verify the hint text from feedback page
#@mustapassTest
#Scenario: TC_MP_AGC_007 - Verify User should able to chat with other users and admin from Group chat details page
       #Given I open the RI Admin Page
       #And I create the admin chat group
       #And I launch the Rock Interview application
       #And I send messages to other users
#@mustapassTest
#Scenario: TC_MP_AGC_010 - verify when new chat available chat blink should display in all pages
        #Given I open the RI Admin Page
        #And I create the admin chat group
        #And I launch the Rock Interview application
        #And I verify the chat blink in all pages
        #######################################################################
#@mustapassTest
#Scenario: TC_MP_SCI_006 - Veiry Employer scheduled interview details in scheduled tab
     #Given I Navigate to RockEnterprise Page
     #And I login RE with Platinum 
     #And I search for profile with Linux Development and Bangalore 
#	   And I schedulee the interview
#	   When I open the RI Admin Page 
#	   And I search with JS number 
#	   And I assign the interviewer for interview
#	   And I complete the interview 
#	   And I launch the Rock Interview application
#	   And I verify the Employer scedule interview details
#@mustapassTest
#Scenario: TC_MP_BAM_003&004 - Verify user can submit all details from verfication page
#Given I launch the Rock Interview application
#And I request for Rolechange
#Then I validate the edited profile details from Verification page
#@mustapassTest
#Scenario: TC_MP_SCI_002 - verify JS/INT2 can view free interview in Schedule tab 
#Given I launch the Rock Interview application
#And I Setup Mock Interview as Free
#And I verify the scheduled interviews in app interviews page
#@mustapassTest
#Scenario: TC_MP_SCI_003 - verify JS/INT2 can view paid interview in Schedule tab 
#Given I launch the Rock Interview application
#And I Setup Mock Interview as Paid
#And I verify the scheduled interviews in app interviews page
#@mustapassTest
#Scenario: TC_MP_AGC_018&019&020 - Verify User is able to Join the new group from Group chat list page
#Given I launch the Rock Interview application
#Then I join the Groupchat
#@mustapassTest
#Scenario: TC_MP_AGC_022 - Verify User is able to Search Skills in Group List page
    #Given I launch the Rock Interview application 
    #Then I search with skill in Groupchat page
#@mustapassTest
#Scenario: TC_MP_AGC_013 - Verify when user left the gropup , User name has left the conversation message should dispaly in INT& Admin group chat details page
  #Given I open the RI Admin Page
  #And I create the admin chat group with add jobseeker
  #When Switch to Mobile
  #Given I launch the Rock Interview application
  #And I left the Groupchat
  #Given I open the RI Admin Page
  #Then I validate the user left in Adminchat
#@mustapassTest
#Scenario: TC_MP_CA_004&005 - Verify JS/INT/Admin should able to sent link in Chat detail page
  #Given I Navigate to RockEnterprise Page 
#	And I login RE with Platinum 
#	And I search for profile with Linux Development and Bangalore 
#	And Employer user send link to mobile user
#	Given I open the RI Admin Page
  #And I create the admin chat group with add jobseeker
  #And Admin send link to mobile user
  #When Switch to Mobile
  #Given I launch the Rock Interview application
  #And app user send link in chat
#@mustapassTest
#Scenario: TC_MP_VR_002&003&005 - Verify after click on the + button options should open
    #Given I launch the Rock Interview application
    #And Admin should able to upload the video and play the video
  
  