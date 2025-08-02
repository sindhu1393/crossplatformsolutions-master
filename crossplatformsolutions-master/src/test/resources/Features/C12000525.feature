@sanityTest
Feature: RI Application test scripts

@WebAppMustPass 
Scenario: TC_MP_HI_013 - Verify employer should chat, email and share functionalities in plan
  When Switch to Browser
	Given I Navigate to RockEnterprise Page
	And I login RE with Platinum

@sanityTest
Scenario: TC_SAN_ADM_020 - Verify Admin able to create skill Under Technology Group

  When Switch to Browser
  Given I Navigates to RIAdmin Page
  And Admin added skill in TechnologyGroup 