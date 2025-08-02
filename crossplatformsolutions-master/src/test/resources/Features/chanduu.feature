@mustapassTest
Feature: Adm scripts
@mustpassTest        
Scenario: TC_MP_E/A CHT_009 -	Verify Employer should able to block INT/JS
         Given I Navigate to RockEnterprise Page
         And I login RE with Platinum
         And I search for profile with Workday and Hyderabad
         And Employer send message to mobile user
         And Employer blocked the user
         And I launch the Rock Interview application
         And I Logged in with JS number 
         And I View Employer Blocked text in RI Chat