@tag
Feature: OCTscripts

#@sanityTest
  #Scenario: TC_SAN_ADM_002 & TC_SAN_ADM_003 & TC_SAN_ADM_004 - Verify After role change user should display in Interviewers  profiles list pages
 #
    #Given I launch the Rock Interview application
    #And I request for Rolechange
    #When Switch to Browser
    #Given I Navigates to RIAdmin Page
    #And I Aprove the Rolechange Request
    #When Switch to Mobile
    #Given I launch the Rock Interview application
    #And I Click on btn_Menu button then btn_Menu_Field1
    #And I Verify txt_badge is Exist then Mentor Badge should display
     
 #@sanityTest
  #Scenario: TC_SAN_ADM_001 - Verify After role change user should display in Interviewers  profiles list pages
      #When Switch to Browser
      #Given I Navigates to RIAdmin Page
      #And I search for jobseeker by registration
      
   @sanityTest
  Scenario: TC_SAN_APP_061 - Verify User should able to give one to one reply in group chat
 
    When Switch to Browser
    Given I Navigates to RIAdmin Page
    And I Create the Group
    When Switch to Mobile
    And I Reply from Groups tab
    
    
    
      
      
    
    