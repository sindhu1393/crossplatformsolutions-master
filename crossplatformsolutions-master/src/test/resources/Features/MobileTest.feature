@tag
Feature: GoogleTranslator First Automation Test script for Mobile Application

  @tag1
  Scenario: Launch Google Translator Application
  Given I launch the Google Translator application
  When I Click on GT_Finished>GT_Home>txt_DisabledSearchArea buttons
  And I Enter txt_SearchWord as SearchWord
  
  @tag2
  Scenario Outline: Launch Google Translator Application2 <Index>@<Scenario>
    Given I launch the Google Translator application
    When I Click on GT_Finished>GT_Home>txt_DisabledSearchArea buttons
    And I Enter txt_SearchWord as <SearchWord>

    Examples: 
      | Index | Scenario | SearchWord |
      |     1 | sword1   | sword1     |
      |     2 | sword2   | sword2     |
      |     3 | sword2   | HardCode   |
