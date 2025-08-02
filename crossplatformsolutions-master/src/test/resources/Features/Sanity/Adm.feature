@sanityTest
Feature: Adm scripts
Scenario: TC_SAN_ADM_002 & TC_SAN_ADM_003 & TC_SAN_ADM_004 - Verify After role change user should display in Interviewers  profiles list pages
    Given I launch the Rock Interview application
    And I request for Rolechange
    When Switch to Browser
    And I Navigates to RIAdmin Page
    And I Aprove the Rolechange Request
    When Switch to Mobile
    And I launch the Rock Interview application
    And I Click on btn_Menu button then btn_Menu_Field1
    And I Verify txt_badge is Exist then Mentor Badge should display  
@sanityTest
Scenario: TC_SAN_ADM_005 - Verify Admin should verified  and recommend 'Interviewer'
  When Switch to Browser
  Given I Navigates to RIAdmin Page
  And Admin Verify & Recomended
@sanityTest
Scenario: TC_SAN_ADM_018 - Verify Admin able to create Technology group/domin
  When Switch to Browser
  Given I Navigates to RIAdmin Page
  And Admin create Technology Group
@sanityTest
Scenario: TC_SAN_ADM_019 - Verify Admin able to create Sub Technology under technology group
  When Switch to Browser
  Given I Navigates to RIAdmin Page
  And Admin create Technologyy 
@sanityTest
Scenario: TC_SAN_ADM_020 - Verify Admin able to create skill Under Technology Group
  When Switch to Browser
  Given I Navigates to RIAdmin Page
  And Admin added skill in TechnologyGroupp 
  
  

  