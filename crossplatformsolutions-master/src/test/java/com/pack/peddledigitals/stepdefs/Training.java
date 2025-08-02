package com.pack.peddledigitals.stepdefs;

import java.io.IOException;
import java.util.List;

import org.openqa.selenium.WebElement;

import com.pack.peddledigitals.libraries.Library;
import com.pack.peddledigitals.utils.Reports;

import cucumber.api.java.en.When;

public class Training {
	
	@When("^I search for training with (.*)$")
	public void searchForTraining(String skill) throws Exception {
		try {
			
			Thread.sleep(5000);
			Library.click("lnk_Search_Training", "");
			Thread.sleep(2000);
			Library.enterText("clk_SearchSkill", skill, "");
			Library.click("clk_Dropdown_value", "");
			Library.click("btn_Search", "");

			Reports.pass("User searched "+skill+" trainings displayed");
		} catch (Exception e) {
			Reports.fail("Trainingss not displayed", e.getMessage());
		}
	}
	
	@When("^I register the admin training from webapp$")
	public void AdmintrainingRegistration() throws Throwable {
		try {
			Thread.sleep(2000);
			StepDefs.selectDropdownWthTxt("btn_jobsperpage_drpdwn","25");
			Thread.sleep(3000);
			Library.click("btn_webapp_admin_training", "");
			INTtrainingRegistration();
			
//			Reports.pass("Successfully registered admin training");
		}catch(Exception e) {
			Reports.fail("Unable to register admin training", e.getMessage());
		}
	}
	
	@When("^I register the int training from app$")
	public static void Inttrainingregistrtion() throws Throwable {
		try {
			
			Library.click("btn_Menu", "");
			Library.click("clk_Trainings", "");
			Library.click("btn_trainingSuggested_arrow ", "");
			Library.click("btn_training_book ", "");
//			INTtrainingRegistration();
			Access.payment();
			Thread.sleep(2000);
			Reports.pass("Successfully registered int training");
		}catch(Exception e) {
			Reports.fail("Unable to register int training", e.getMessage());
		}
	}
	
	

	@When("^I select INT suggested training from webapp$")
	public void searchForIntTraining() throws Throwable {
		try {
			Thread.sleep(2000);
			StepDefs.selectDropdownWthTxt("btn_jobsperpage_drpdwn", "25");
			Thread.sleep(1000);
			List<WebElement> pagination = Library.getElements("btn_webapp_pagination");
			aa: 
				for (int j = 2; j < pagination.size(); j++) {
				pagination.get(j).click();

				String trainingsharedby = "";
				List<WebElement> elements = Library.getElements("txt_Webtraining_bysuggested");
				for (int i = 0; i < elements.size(); i++) {
					trainingsharedby = elements.get(i).getText();
					if (trainingsharedby.contains("by Rock Interview")) {

					} else {
						String suggested = Library.getElement("btn_training_suggested").getText();
						if (suggested.equalsIgnoreCase("Suggested")) {

							elements.get(i).click();
							Thread.sleep(10000);
							break aa;
						}
					}
				}
			}
			Reports.pass("Successfully selected INT suggested training");
		} catch (Exception e) {
			Reports.fail("Unable to select INT suggested training", e.getMessage());
		}
	}
	
	
	@When("^I register the INT training from webapp$")
	public void INTtrainingRegistration() throws Throwable {
		try {
			Thread.sleep(2000);
			Library.click("btn_training_bk", "");
			Access.webPayment();
			Access.webtransactionSuccessorFail("Success");
			
			Reports.pass("Successfully registered training");
		}catch(Exception e) {
			Reports.fail("Unable to register training", e.getMessage());
		}
	}
	
	@When("^I Create the Int training$")
	public static void Createtrainingfrominterviewer() throws Throwable {
		try {
			
			Library.getElement("btn_Menu").click();
			Library.getElement("clk_Trainings").click();
			Library.click("btn_training_AddTraining ", "");
			Library.enterText("txt_training_Title", "Automation testing", "");
			Library.click("txt_training_Skill", "");
			Library.click("select_AdvJava", "");
			Library.click("btn_training_skill_confirm", "");
			Library.enterText("txt_training_description", "Automation training with skills", "");
			Library.click("btn_training_next", "");
			Library.click("btn_training_addTopic", "");
			Library.enterText("txt_training_Title", "Topic1", "");
			Library.enterText("txt_training_duration", "5", "");
			Library.enterText("txt_training_pricee", "5000", "");
			Library.click("btn_training_add", "");
			Library.click("btn_training_next", "");
			Library.click("btn_training_backtolist", "");
			
			Reports.pass("user should able to create the training");
		}
			
    catch (Exception e) {
			
			Reports.fail("Failed to create the training ", e.getMessage());
		}
	}
	
	@When("^admin able to view training details$")
	public void viewtrainingdetails() throws Throwable {
		try {
			
			Library.getElement("btn_RIAdmin_Training").click();
			Library.validateText("txt_Training_Interviewarname", "StaticInt", "StaticInt");
			Library.click("txt_Training_toipcsicon", "");
			Library.validateText("txt_Training_trainingtitle", "Automation testing", "Automation testing");
			Library.validateText("txt_Training_topicname", "topic1", "topic1");
			Library.validateText("txt_Training_hours", "5", "5");
			Library.validateText("txt_Training_price", "5000", "5000");
			Library.click("txt_Trainingcancel", "");
			Library.click("txt_Training_trainingdescription", "");
			Library.validateText("txt_Training_td", "Automation training with skills", "Automation training with skills");

			Reports.pass("Admin should able to view the training details");
		}catch(Exception e) {
			Reports.fail("Failed to view the training details", e.getMessage());
		}
	}
	
	@When("^admin able to view register training details$")
	public void registertrainingdetails() throws Throwable {
		try {
			
			Library.getElement("btn_RIAdmin_Training").click();
			Library.click("txt_Training_shareicon", "");
			Library.validateText("txt_TrainingJS", "StaticInt", "StaticInt");
			Library.validateText("txt_TrainingMB", "8095283666", "8095283666");
			Library.validateText("txt_TrainingREG", "Registered", "Registered");

			Reports.pass("Admin should able to view the reg training details");
		}catch(Exception e) {
			Reports.fail("Failed to view the reg training details", e.getMessage());
		}
	}
}
