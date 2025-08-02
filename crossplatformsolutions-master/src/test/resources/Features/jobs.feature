@tag
Feature: OCTscripts

@sanityTest
Scenario: TC_SAN_APP_067 - Verify full time job details in job detail page 

      When Switch to Browser
      Given I Navigate to RockEnterprise Page
      And I login RE with Platinum
      And I post the job from RE
      When Switch to Mobile
      And I validate job details
      
      
  @sanityTest    
 Scenario: TC_SAN_APP_079 - verify user able to share hring id through social media appliation 
 
           Given I launch the Rock Interview application
           And I share the Hiring id
           
           
     #@sanityTest    
 #Scenario: TC_SAN_APP_079 - verify user able to share hring id through social media appliation 
 #
           #Given I launch the Rock Interview application
           #And I copy the Hiring id
           #
           
      
      
      
      
  