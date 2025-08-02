package com.pack.peddledigitals.stepdefs;

import java.io.IOException;

import com.pack.peddledigitals.libraries.Library;
import com.pack.peddledigitals.utils.Reports;

import cucumber.api.java.en.When;
import io.appium.java_client.android.AndroidDriver;

public class Login {
	
	/*
	 * 
	 * Tour Screens 'Next' and 'Done'
	 * 
	 */

	@When("^I Select the tour 'Next' and 'Done' button$")
	public static void tourScreensNext() throws Throwable {

		try {
			for (int i = 1; i <= 5; i++) {
				if (i != 5) {
					Library.getElement("txt_Next").click();
				} else {
					Library.getElement("txt_done").click();
				}
			}
			Reports.pass("Tour screens displayed and navigated login page");

		} catch (Exception e3) {
			Reports.fail("Login page not displayed", "");
		}
	}
	
	/*
	 * 
	 * Terms and Conditions 
	 * 
	 */
	@When("^I Select the terms and condition link$")
	public static void termsAndConditionPage() throws Throwable {

		try {
			Library.getElement("btn_Terms").click();
			Library.validateText("txt_Terms", "Terms and Conditions", "");
			Reports.pass("Navigated Terms and Conditions page");
			
			
		} catch (Exception e3) {
			Reports.fail("Unable to open Terms and Conditions page", "");
		}
	}
	
	/*
	 * 
	 * Back arrow from the terms and conditions page
	 * 
	 */
	
	@When("^I Select the back button from terms and conditions page$")
	public static void selectBackArrowfromTC() throws Throwable {
		
		try {
			Library.getElement("txt_back").click();
			Library.verifyStaticObjectExist("btn_next", 60);
			Reports.pass("Navigated login page");
			
		} catch (Exception e3) {
			Reports.fail("Unable to navigate login  page", "");
		}
	}
	
	/*
	 * 
	 * Skip tour screens
	 * 
	 */
	
	@When("^I Select the skip button$")
	public static void SkipButton() throws IOException {
		
		try {
//			Library.getElement("txt_skip").click();
			Library.click("txt_skip","");
			Reports.pass("Navigated login page");
			
		} catch (Exception e3) {
			Reports.fail("Unable to navigate login  page", "");
		}
	}
	
	/*
	 * 
	 * Login with the JS / INT numbers 
	 * 
	 */
	
	@When("^I Login with (.*) number$")
	public static void mobilelogin(String user) throws Throwable {
		
		try {
			if(user.equalsIgnoreCase("JS")) {
				Library.getElement("txt_enter").sendKeys("8095283666");
			}else if(user.equalsIgnoreCase("INT")){
				Library.getElement("txt_enter").sendKeys("7794969383");
			}
			Library.getElement("btn_next").click();
			Reports.pass("Navigated OTP page");
			
		} catch (Exception e3) {
			Reports.fail("Unable to navigate OTP  page", "");
		}
	}
	
	/*
	 * 
	 * RESEND OTP FUNCTIONALITY
	 * 
	 */
	
	@When("^I click on the resend button$")
	public static void resendbutton() throws Throwable {
		
		try {
			Thread.sleep(30000);
			Library.getElement("btn_resend").click();
			Library.validateText("txt_editNumber", "Edit Mobile Number", "");
			Reports.pass("login page displayed");
			
		} catch (Exception e3) {
			Reports.fail("Unable to navigate OTP  page", "");
		}
	}
	
	/*
	 * 
	 * Edit Profiles Methods
	 * 
	 */
	
	@When("^I Enter the experience$")
	public static void profileExperience() throws Throwable {
		
		try {
			
			//Years 
			Library.getElement("txt_Years").click();
			Library.getElement("clk_2yrs").click();
			Library.getElement("clk_OK").click();
			
			String Expyears=Library.getElement("EP_ExperienceYears_text").getText();
			
			//Months
			Library.getElement("clk_ExpMonths").click();
			Library.getElement("select_2Months").click();
			Library.getElement("clk_OK").click();
			
			String Expmonths=Library.getElement("EP_ExperienceMonths_text").getText();
			
			Reports.pass("Entered profile experience as : "+Expyears+" , "+Expmonths);
			
		} catch (Exception e3) {
			Reports.fail("Unable to enter profile experience", "");
		}
	}
	
	/*
	 * 
	 * SELECT TECHNOLOGIES FROM THE EDIT PROFILE PAGE 
	 * 
	 */
	
	@When("^I Select the technogies$")
	public static void profileTechnologies() throws Throwable {
		
		try {
			
			//Technologies
			Library.getElement("clk_Technologies").click();
			Library.getElement("select_AdvJava").click();
			Library.getElement("tech_Confirm").click();
			
			String technogies=Library.getElement("EP_Tchnologies_text").getText();
			Reports.pass("Entered profile technologies as : "+technogies);
			
		} catch (Exception e3) {
			Reports.fail("Unable to enter profile technogies", "");
		}
	}
	
	/*
	 * 
	 * SELECT FREELANCING , JOB ASSURANCE PROGRAM AND WORKING
	 * 
	 */
	
	@When("^I Select the Freelancing , Job Assurance Program and working$")
	public static void profilefeatures() throws Throwable {

		try {

			// Technologies
			Library.getElement("clk_Freelancing").click();
			Library.getElement("clk_JAP").click();
			Library.getElement("clk_Working").click();

			Reports.pass("Selected Freelancing , Job Assurance Program and working");

		} catch (Exception e3) {
			Reports.fail("Unable to select Freelancing , Job Assurance Program and working", "");
		}
	}
	
	/*
	 * 
	 * ADDITIONAL DETAILS PAGE
	 * 
	 */
	
	@When("^I Select the additional details button$")
	public static void additionalDetails() throws Throwable {
		
		try {
			
			// Technologies
			Library.getElement("clk_AdditionalDetails").click();
			
			
			Reports.pass("Successfully navigated additional details page ");
			
		} catch (Exception e3) {
			Reports.fail("Unable to open additional details page", "");
		}
	}
	
	/*
	 * 
	 * SELECT JOB CHANGE
	 * 
	 */
	
	@When("^I Select the job change$")
	public static void jobChange() throws Throwable {
		
		try {
			
			
			Library.getElement("clk_JobChange").click();
			Thread.sleep(2000);
			Library.getElement("clk_1Month").click();
			Library.getElement("clk_OK").click();
			String JobChange=Library.getElement("EP_JobChange_text").getText();
			
			Reports.pass("Selected Job change option and notice period as : "+JobChange);
			
		} catch (Exception e3) {
			Reports.fail("Unable to select Job change option", "");
		}
	}
	
}
