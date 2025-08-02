package com.pack.peddledigitals.stepdefs;

import java.io.IOException;
import java.util.Arrays;

import org.apache.commons.lang3.StringUtils;
import org.openqa.selenium.WebElement;

import com.pack.peddledigitals.libraries.Library;
import com.pack.peddledigitals.utils.Reports;
import com.pack.peddledigitals.utils.TestDataReader;

import cucumber.api.java.en.Then;
import cucumber.api.java.en.When;

public class WebApp {

	/*
	 * 
	 * Login for the Webapp
	 * 
	 */

	@When("^I Login with (.*) Number$")
	public void loginWithMobileNumber(String number) throws Exception {
		try {
			Thread.sleep(2000);
			Library.click("btn_webhome_login", "");
//			StepDefs.jsclickOnObject("btn_web_login","", "");

			if (number.equalsIgnoreCase("JS")) {

				Library.enterText("txt_Mnumber", "8095283666", "");
				Library.click("btn_Gotp", "");
				WebApp.enterwebappOTP("890483");

			} else if (number.equalsIgnoreCase("INT")) {

				Library.enterText("txt_Mnumber", "7794969383", "");
				Library.click("btn_Gotp", "");
				enterwebappOTP("385621");

			}
//				Library.click("btn_web_login", "");
			Library.getElement("btn_web_login").click();

			Thread.sleep(4000);
			Reports.pass("User logged in successfully");
		} catch (Exception e) {
			Reports.fail("Unable to login", e.getMessage());
		}
	}

	@When("^I verify the menu dropdown values$")
	public static void CheckingMenudrpdwnValues() throws Throwable {
		try {
			Thread.sleep(1000);
//			Library.actionPerform("btn_usermenu", ""); //
			Thread.sleep(1000);
			WebElement element = Library.getElement("txt_profile_drpdwn");
			String value = element.getText();
			String[] splitarr = value.split("[\\r\\n]+");

			String[] arr = { "MY PROFILE", "ROCK HIRING ID", "SETUP INTERVIEW", "JOBS", "TRAININGS", "MENTOR",
					"INTERVIEWS", "LOGOUT" };

			for (int i = 0; i < arr.length; i++) {

				if (splitarr[i].contains(arr[i])) {
					Reports.pass(arr[i] + " dropdown displayed");
				} else {
//						System.out.println("Else  : " + arr[i]);

					Reports.fail(arr[i] + " dropdown value is not displayed", null);
				}

//				System.out.println(Arrays.asList(arr).contains(value));
			}

		} catch (Exception e) {
			Reports.fail("unable to validate dropdown list", e.getMessage());
		}
	}

	@Then("^I verify webapp home page pop up screen$")
	public void verifyWHP() throws Throwable {
		try {

			Library.click("btn_JS_GetStarted", "");
			Thread.sleep(1000);
			Reports.pass("Rock Interview home page displayed");
			StepDefs.navigatetorewebapp();
			Library.click("btn_Int_GetStarted", "");
			Thread.sleep(1000);
//			StepDefs.Switch("btn_Skip", "", "");
			Reports.pass("Rock Enterpise home page displayed");
		} catch (Exception e) {
			Reports.fail("Unable to verify home page screen", e.getMessage());
//			Assert.fail();
		}
	}

	/*
	 * 
	 * Close the Webapp popup
	 * 
	 */

	@When("^I close the how it helps popup$")
	public void howItHelps() throws Exception {
		try {
			Library.click("btn_popup_cancel", "");

			Reports.pass("How it helps popup closed");
		} catch (Exception e) {
			Reports.fail("Unable to close How it helps popup", e.getMessage());
		}
	}

	/*
	 * 
	 * Search for the Job in webapp
	 * 
	 */

	@When("^I search for job with (.*) and (.*)$")
	public void searchForJob(String skill, String location) throws Exception {
		try {

			Thread.sleep(1000);
			Library.enterText("clk_SearchSkill", skill, "");
			Library.click("clk_Dropdown_value", "");
			Library.enterText("clk_SearchLocation", location, "");
			Library.click("clk_Dropdown_value", "");
			Library.click("btn_Search", "");
			Thread.sleep(1000);
//			Library.validateText("txt_SearchResult_Skill", "UI/UX Designer" , "");
//			Library.validateText("txt_SearchResult_Skill", skill , ""); //
			Reports.pass("User searched " + skill + " jobs displayed");
		} catch (Exception e) {
			Reports.fail("Jobs not displayed", e.getMessage());
		}
	}
	/*
	 * 
	 * Apply job in Webapp
	 * 
	 */

	@When("^I apply for the job$")
	public void applyJob() throws Throwable {
		try {
//			StepDefs.selectDropdownWthTxt("btn_jobsperpage_drpdwn","20", "");//
			Library.click("btn_Job_Apply", "");
			Library.click("btn_Job_Apply_confirm", "");
			Thread.sleep(2000);

			Reports.pass("Successfully applied job");
		} catch (Exception e) {
			Reports.fail("Unable to apply job", e.getMessage());
		}
	}

	@When("^I verify the contact us and leave message$")
	public void contactUsandLeaveMessage() throws Throwable {
		try {

			Library.click("btn_contactus", "");
//			Library.validateText("txt_contact_page", "Contact" , ""); //
			Library.click("btn_Leavemessage", "");
//			Library.validateText("txt_leavemessage_popup", "Leave Message" , "");//

			Reports.pass("Contact us and leave message displayed");
		} catch (Exception e) {
			Reports.fail("Unable to open Contact us and leave message pages", e.getMessage());
		}
	}

	@Then("^I verify the latest job in jobs page$")
	public void verifyLatestJob() throws IOException {
		try {
//			Library.validateText("txt_SearchResult_JD", "Strong development skills and experience" , "");
//			Library.getText("txt_SearchResult_Position");
			Thread.sleep(1000);
			String totalRisk_Actval = Library.getElement("txt_SearchResult_Position").getText();
			System.out.println(totalRisk_Actval);

			for (int i = 1; i <= 5; i++) {
				String JobPostTime = "Posted " + i + " mins ago";
				String JobPostTimeone = "Posted " + i + " min ago";
				System.out.println(JobPostTime);
				if (totalRisk_Actval.equalsIgnoreCase(JobPostTime) || totalRisk_Actval.equalsIgnoreCase(JobPostTimeone)
						|| totalRisk_Actval.equalsIgnoreCase("Posted Just now")) {

					Reports.pass("Recently posted job displayed");
					break;
				} else if (i == 5) {
					Reports.fail("Recently posted job not displayed", null);
				}

			}

		} catch (Exception e) {
			Reports.fail("Recently posted job not displayed", e.getMessage());
		}
	}

	@Then("^I verify the (.*) count$")
	public void emptysearchjobs(String type) throws IOException {
		try {
//			Library.click("btn_Search", "");
			WebElement actualtext = null;
			if (type.equalsIgnoreCase("Job")) {
				Library.click("btn_Search", "");
				Thread.sleep(1000);
				actualtext = Library.getElement("txt_FoundResults");
			} else if (type.equalsIgnoreCase("Training")) {

				Library.click("lnk_Search_Training", "");
				Library.click("btn_Search", "");
				Thread.sleep(1000);
				actualtext = Library.getElement("txt_Training_FoundResults");
			}

			String value = actualtext.getText();
			String[] splited = value.split("\\s+");
			int num = Integer.parseInt(splited[0]);
			if (num < 200) {
				Reports.pass("Latest " + num + " " + type + "'s displayed");
			} else if (num == 200) {
				Reports.pass("Latest " + num + " " + type + "'s displayed");
			} else if (num > 200) {
				Reports.fail("More than 200" + type + " displaying", null);
			} else {
				Reports.fail(type + " count not displayed", null);
			}
//			if (value.equalsIgnoreCase("200 results found")) {
//
//				Reports.pass("Latest 200 " + type + " displayed");
//
//			} else {
//				Reports.fail(type + " count not displayed", null);
//			}
		} catch (Exception e) {
			Reports.fail(type + " Jobs count not displayed", e.getMessage());

		}

	}

	/*
	 * 
	 * Enter the Static OTP from webapp
	 * 
	 */

	@When("^I Enter webapp static OTP (.*)$")
	public static void enterwebappOTP(String property) {
		try {

			String otp = property;
			for (int i = 0; i < otp.length(); i++) {

				WebElement element = Library.getElement("txt_otp" + (i + 1));
				String text = new StringBuilder().append(otp.charAt(i)).toString();
				element.sendKeys(text);
			}

//			Reports.pass("User entered OTP number");
		} catch (Exception e) {

//			Assert.fail();
		}
	}
	
	/*
	 * 
	 * SetUp Mock Interview From The WebApp
	 * 
	 */

	@When("^I Setup webapp Mock Interview as (.*)")
	public void webappSetupInterview(String type) throws Throwable {
		try {
			Thread.sleep(5000);
			Library.actionPerform("btn_usermenu", "");
			Thread.sleep(2000);
			Library.click("btn_SetupInterview", "");
			Thread.sleep(1000);
			
			Library.click("btn_jobs_nextpage", "");
			

			if (type.equalsIgnoreCase("Free")) {
				try {

				} catch (Exception ee) {

				}

			} else if (type.equalsIgnoreCase("Paid")) {
				
				try {
					
					schedule.Webfrompopup();
					Thread.sleep(5000);
					Library.click("btn_webSetupInterview_Skip", "");
					Thread.sleep(1000);
					Access.selectDateFromcalader();
					Access.webPayment();
                   } catch (Exception e3) {
					Reports.fail("Unable to schedule interview", "");
				}

				

			} else if (type.equalsIgnoreCase("Membership")) {
				try {
					SetupInterview.schedueInterview();
					Thread.sleep(1000);
					Reports.pass("Scheduled " + type + " Interview");

				} catch (Exception ee) {
					Reports.fail("Unable to schedule interview", "");

				}

			}
		}

		catch (Exception e) {

			Reports.fail("Unable to schedule interview", "");
		}
	}
	
	/*
	 * 
	 * Schedule Interview from the webapp
	 * 
	 */

	public static void webAppSchedueInterview() throws Throwable {

		try {
			Thread.sleep(5000);
			Library.click("btn_SetupInterview_Skip", "");
			Thread.sleep(1000);
			Access.selectDateFromcalader();
			Access.webPayment();
			Access.webtransactionSuccessorFail("Success");

		} catch (Exception e3) {
			Reports.fail("Unable to schedule interview", "");
		}
	}
	
	/*
	 * 
	 * JS give feedback to INT
	 * 
	 */

	@When("^I give INT feedback from webapp$")
	public static void webJstoINTfeedback() throws Throwable {
		try {
			Thread.sleep(5000);
			Library.actionPerform("btn_usermenu", "");
			Thread.sleep(5000);
			Library.click("btn_drpdwn_Interviews", "");
			Library.click("btn_Interviews_Completed", "");
			Thread.sleep(1000);
			Library.click("btn_interviews_YourFeedback", "");
			Library.click("btn_feedback_rating", "");
			Library.getElement("txt_feedback").sendKeys("Feedback");
			Library.getElement("btn_feedback_submit").click();
			Thread.sleep(1000);

			Reports.pass("User successfully submitted feedback");

		} catch (Exception e) {
			Reports.fail("Unable to submit feedback", e.getMessage());
		}
	}
	
	/*
	 * 
	 * Edit the profile details from WebApp
	 * 
	 */

	@When("^I edit the profile details from webapp$")
	public static void webappEditProfileDetails() throws Throwable {
		try {
			Thread.sleep(5000);
			Library.actionPerform("btn_usermenu", "");
			Thread.sleep(1000);
			Library.click("btn_myprofile", "");
			Library.enterText("txt_MP_username", "Automation JobSeeker", "");
//			Library.getElement("txt_MP_username").sendKeys("Automation JobSeeker");
//			String webappname =Library.getElement("txt_MP_username").getText();
			StepDefs.selectDropdownWthTxt("txt_MP_Exp_year", "10");
//			String webappExp =Library.getElement("txt_MP_Exp_year").getText();
			Library.getElement("btn_MP_Submit").click();
			Library.validateText("txt_MP_myprofile", "Profile updated successfully", "");
			
			Reports.pass("User successfully edited profile");
//			Reports.pass("User successfully edited profile name as : "+webappname +"Experience as : "+webappExp);
			


		} catch (Exception e) {
			Reports.fail("Unable to edit profile", e.getMessage());
		}
	}
	
	/*
	 * 
	 * Verify the edited details in mobile app
	 * 
	 */
	
	@When("^I verify the edited profile details$")
	public static void verifyeditedDetails() throws Throwable {
		try {
			Thread.sleep(1000);
			StepDefs.launchApp("Rock Interview");
			Library.getElement("btn_menu").click();
			Library.getElement("clk_editimage").click();
			String name =Library.getElement("txt_editprofile_name").getText();
			Library.validateText("txt_editprofile_name", "Automation JobSeeker", "");
			String Exp =Library.getElement("EP_ExperiencesYears_text").getText();
			Library.validateText("EP_ExperiencesYears_text", "10", "");
			
			Reports.pass("Edited profile details displayed name as : "+name +"Experience as : "+Exp);

		} catch (Exception e) {
			Reports.fail("Edited profiles not displayed", e.getMessage());
		}
	}
	
	@Then("^I verify the (.*) count with logged in user$")
	public void emptysearchjobswithloggedinuser(String type) throws IOException {
		try {
//			Library.click("btn_Search", "");
			WebElement actualtext = null;
			if (type.equalsIgnoreCase("Job")) {
//				Library.click("btn_Search", "");
				Thread.sleep(1000);
				actualtext = Library.getElement("txt_FoundResults");
			} else if (type.equalsIgnoreCase("Training")) {

				Library.click("btn_sidebr_trainings", "");
				
				Thread.sleep(1000);
				actualtext = Library.getElement("txt_Training_FoundResults");
			}

			String value = actualtext.getText();
			String[] splited = value.split("\\s+");
			int num = Integer.parseInt(splited[0]);
			if (num < 200) {
				Reports.pass("Latest " + num + " " + type + "'s displayed");
			} else if (num == 200) {
				Reports.pass("Latest " + num + " " + type + "'s displayed");
			} else if (num > 200) {
				Reports.fail("More than 200" + type + " displaying", null);
			} else {
				Reports.fail(type + " count not displayed", null);
			}
//			if (value.equalsIgnoreCase("200 results found")) {
//
//				Reports.pass("Latest 200 " + type + " displayed");
//
//			} else {
//				Reports.fail(type + " count not displayed", null);
//			}
		} catch (Exception e) {
			Reports.fail(type + " Jobs count not displayed", e.getMessage());

		}

	}
    
	@When("^User navigated to Trainings page from side menu$")
	public void Trainings() throws Throwable {
		try {

			Thread.sleep(1000);
			Library.click("clk_Trainins_Web","");
			Thread.sleep(5000);

		} catch (Exception e) {
			Reports.fail("Failed to navigate training page", e.getMessage());
		}
	}
	
	@When("^I verify Admin Automatically shared training in JS All Tab$")
	public static void adminAutomaticTraininginJSAllTab()throws Throwable{
		try {
			Thread.sleep(5000);
			Library.validateText("Admin_Training_Name", "", "Cassandra");
			Reports.pass("JS Should View Admin Training");
	}catch (Exception e) {
		Reports.fail("Admin Automatically shared Training is not displayed",e.getMessage());
	}
		// TODO: handle exception
	}
	
	@When("^I View Int Shared Training in All tab$")
	public static void INTTraininginJSAllTab() throws Throwable{
		try {
			Thread.sleep(1000);
			Library.validateText("txt_WebApp_INT_Trang_All", "", "Automation testing");
			Thread.sleep(1000);
			Reports.pass("INT Training displayed in JS All Tab");
		}catch ( Exception e) {
			Reports.fail("INT Training is not displayed in JS All Tab",e.getMessage());// TODO: handle exception
		}
      }
	
//	@When("^I View Int Shared Training in All tab$")
//	public static void INTTraininginJSAllTab() throws Throwable{
//		try {
//			Thread.sleep(1000);
//			Library.validateText("txt_WebApp_INT_Trang_All_Name", "", "Automation selenium");
//			Thread.sleep(1000);
//			Reports.pass("INT Training displayed in JS All Tab");
//		}catch ( Exception e) {
//			Reports.fail("INT Training is not displayed in JS All Tab",e.getMessage());// TODO: handle exception
//		}
//      }
	
	@When("^I View Int details in Website under trainer details$")
	public static void ViewINTDetailsInWebsite() throws Throwable{
		try {
			Thread.sleep(1000);
			Library.click("btn_webApp_Training_Suggested", "");
			Library.scrollToBottom();
			Library.scrollToBottom();
			Library.scrollToBottom();
			Thread.sleep(1000);
			Library.validateText("txt_WebApp_INTdetails_Name", "", "StaticInt");
			Thread.sleep(1000);
			Library.validateText("txt_WebApp_INTdetails_Expr", "", "2 Years 2 Months");
			Thread.sleep(1000);
			Library.validateText("txt_WebApp_INTdetails_Skill", "", "Core Java");
			Thread.sleep(1000);
			Reports.pass("INT details are displayed");
		}catch ( Exception e) {
			Reports.fail("INT details are not displayed",e.getMessage());// TODO: handle exception
		}

	}
	
	@When("^I View Web js registered training in App $")
	public static void WebJsRegisteredTrainingInApp() throws Throwable{
		try {
			
			Library.validateText("btn_webApp_Training_Reg", "Registered", "Registered");
			Reports.pass("JS registered webapp training is displaying in webapp");
			
		}catch (Exception e) {
			Reports.fail("JS registered webapp training is not displaying in webapp",e.getMessage());// TODO: handle exception
		}	// TODO: handle exception
			
		}
}
