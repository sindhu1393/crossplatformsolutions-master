@tag
Feature: Google

  @sanityTest
Scenario: TC_SAN_071  - Verify JS/INT able to record 1min & 150mb video and upload video
   Given I launch the Rock Interview application
    When I Click on btn_Menu button then btn_menu_Field1
    And I Click on btn_VideoResume_Menu button then btn_VideoResume_Menu_Field1
    And I validate btn_VideoResume_Menu value as Video Resume then btn_VideoResume_Menu_Field2 
    And I Click on btn_VideoResume_Plus button then btn_VideoResume_Plus_Field1
    And I Click on btn_VideoResume_Camera button then btn_VideoResume_Camera_Field1
    And I Click on btn_VideoResume_Shutter button then btn_VideoResume_Shutter_Field1
    And I wait for next step 4000 milli seconds  
    And I Click on btn_VideoResume_Shutter button then btn_VideoResume_Shutter_Field2
    And I Click on btn_VideoResume_Tickmark button then btn_VideoResume_Tickmark_Field2
    And I Enter txt_Video_Name as Automation then video should play
    And I Click on btn_VideoResume_SAVE button then video should save
    And I wait for next step 4000 milli seconds  
    