package com.pack.peddledigitals.stepdefs;

import java.io.IOException;

import org.openqa.selenium.Keys;

import com.pack.peddledigitals.libraries.Library;
import com.pack.peddledigitals.utils.Reports;

import cucumber.api.java.en.Then;
import cucumber.api.java.en.When;

@SuppressWarnings("unused")
public class Mentor {

	@When("^I enter the skill in mentor search field")
	public static void enterSkillInMentorPage() throws IOException {
		try {

			Thread.sleep(1000);
			Library.click("txt_mentor_skill_enter", "");
			Thread.sleep(1000);
			Library.enterText("txt_mentor_skill_enter", "Selenium", "");
			Library.click("btn_mentor_skill_select", "");

			Reports.pass("User entered skill as : Selenium");

		}

		catch (Exception e) {

			Reports.fail("Failed to enter skill in mentor page", e.getMessage());
		}
	}
	
	
	@Then("^I verify the mentor name , skill , exp and rating in mentor page")
	public static void verifyTheEnterSkillInMentorPage() throws IOException {
		try {
			
			Thread.sleep(1000);
			String Mentor_name=Library.getElement("txt_mentor_name").getText();
			String Mentor_Skill=Library.getElement("txt_mentor_skill_name").getText();
//			String Mentor_Rating=Library.getElement("txt_mentor_rating").getText();
			String Mentor_Exp=Library.getElement("txt_mentor_exp").getText();
//			Library.validate("txt_mentor_skill_name", "Selenium", "");
			
			Reports.pass("Mentor name displayed as : " + Mentor_name );
			Reports.pass("Mentor skill displayed as : " + Mentor_Skill);
//			Reports.pass("Mentor rating displayed as : "+Mentor_Rating);
			Reports.pass("Mentor Experience displayed as : "+Mentor_Exp);
		}
		
		catch (Exception e) {
			
			Reports.fail("Failed to verify the mentor name , skill , exp and rating", e.getMessage());
		}
	}
	
	@Then("^I verify the mentor current , previous company names and chat button in mentor page")
	public static void verifyTheCurrentAndPrevCompInMentorPage() throws IOException {
		try {
			
			Thread.sleep(1000);
			String Mentor_Curret_comp=Library.getElement("txt_mentor_current_comp").getText();
			String Mentor_Previous_comp=Library.getElement("txt_mentor_previous_comp").getText();
			
			Reports.pass("Mentor current company name displayed as : " + Mentor_Curret_comp);
			Reports.pass("Mentor previous company name displayed as : " + Mentor_Previous_comp);
			Library.verifyStaticObjectExist("btn_mentor_chat",60);
			Reports.pass("Chat button displayed");
		}
		
		catch (Exception e) {
			
			Reports.fail("Failed to verify the mentor current , previous company names and chat button", e.getMessage());
		}
	}

}
