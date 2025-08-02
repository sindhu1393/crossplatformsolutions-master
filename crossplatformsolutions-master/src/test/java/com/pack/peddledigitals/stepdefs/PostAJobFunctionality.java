package com.pack.peddledigitals.stepdefs;

import com.pack.peddledigitals.utils.Reports;

import aj.org.objectweb.asm.Type;

import org.openqa.selenium.Keys;

import com.pack.peddledigitals.stepdefs.Access;
import com.pack.peddledigitals.stepdefs.PostAJobFunctionality;
import com.pack.peddledigitals.stepdefs.StepDefs;
import com.pack.peddledigitals.libraries.Library;

import cucumber.api.java.en.Then;
import cucumber.api.java.en.When;

public class PostAJobFunctionality {

	@When("^I login RE with (.*)$")
	public void RELogin(String usertype) throws Exception {
		try {
//			Thread.sleep(2000);
//			StepDefs.jsclickOnObject("clk_HP_broucher_closebutton","", "");
//			Thread.sleep(2000);
			StepDefs.jsclickOnObject("clk_HP_RockIn","", "");
			if (usertype.equalsIgnoreCase("Platinum")) {

				Library.enterText("txt_SignIN_Username", "Sai.p@rockinterview.in", "");
				Library.enterText("txt_SignIN_Password", "Satyasai@123", "");

			} else if (usertype.equalsIgnoreCase("Silver")) {
				Library.enterText("txt_SignIN_Username", "nitin.m@rockinterview.in", "");
				Library.enterText("txt_SignIN_Password", "Nitin@1236", "");

			} else if (usertype.equalsIgnoreCase("Gold")) {
				Library.enterText("txt_SignIN_Username", "nitin.m@rockinterview.in", "");
				Library.enterText("txt_SignIN_Password", "Nitin@1236", "");

			}
			Library.click("clk_SignINButton", "");
			Thread.sleep(1000);
			Reports.pass("Successfully logged in " + usertype + " user");
		} catch (Exception e) {

			Reports.fail("Unable to login " + usertype + " user", e.getMessage());
		}

	}
	
	static String Job;
	@When("^I post the (.*) job from RE$")
	public void postAJob(String jobtype) throws Throwable {
		try {
			Job=jobtype;
			PostAJobFunctionality.FillpostAJobdetails();
			PostAJobFunctionality.planpopupscreen();
			PostAJobFunctionality.jobPreview();
			Thread.sleep(2000);
				Library.click("btn_PostAJob_Continue1", "");
				
//			if(Job.equalsIgnoreCase("Gig")) {
//				Library.click("btn_PostAJob_Continue1", "");
//				Thread.sleep(2000);
//				
//			}else if(Job.equalsIgnoreCase("Full Time")) {
//				
//				Library.click("btn_PostAJob_Continue1", "");
//				Thread.sleep(2000);
////				Library.click("btn_PostAJob_Continue", "");
////				Library.validateText("txt_PAJ_ToastMessage", "Job Posted successfully.", "");
//			}
			
			Reports.pass("Employer Job Posted successfully");
		} catch (Exception e) {
			Reports.fail("Employer unable to post a job", e.getMessage());
		}
	}
	@When("^I Fill the details from post the job page$")
	public static void FillpostAJobdetails() throws Exception {
		try {
			Library.click("clk_HP_PAJ_trynow", "");
			Library.click("clk_PostAJob_Skills", "");
			Library.enterText("clk_PostAJob_Skills", "UX / UI Designer", "");
			StepDefs.jsclickOnObject("clk_PostAJob_Skills_Dropdown","", "");
//			Library.click("clk_PostAJob_Skills_Dropdown", "");
//			Library.enterText("clk_PostAJob_JobTitle", "UX / UI Designer", "");
			Library.enterText1("clk_PostAJob_JobTitle", "UX / UI Designer");
			Library.getElement("clk_PostAJob_JobTitle").sendKeys(Keys.ENTER);
			Library.enterText1("clk_PostAJob_Experience", "Fresher");
			Library.enterText("clk_PostAJob_Location", "Bangalore", "");
			Library.click("clk_PostAJob_Location_Dropdown", "");
			
			
			if(Job.equalsIgnoreCase("Gig")) {		
				
				StepDefs.jsclickOnObject("select_Gig","", "");
				Library.getElement("txt_gig_fromdate").click();
				Library.getElement("txt_gig_fromdate_calandar").click();
				String fromdate=Library.getElement("txt_gig_fromdate").getAttribute("value");
				Library.getElement("txt_gig_todate").click();
				Library.getElement("btn_gig_calendar_next").click();
				Library.getElement("clk_Findprofiles_CalenderDate").click();
				String Todate=Library.getElement("txt_gig_todate").getAttribute("value");
				
					
				Library.enterText("txt_gig_hrs", "5", "");
				String Hours=Library.getElement("txt_gig_hrs").getAttribute("value");
				Library.enterText("txt_gig_rate", "1000", "");
				String Rate=Library.getElement("txt_gig_rate").getAttribute("value");
				
				Reports.pass("From date : "+fromdate +"\n"+" To date : "+Todate+"\n"+"Hours : "+Hours+"\n"+"Rate : "+Rate);
			}
			Library.enterText("txt_PostAJob_CompanyName", "RI", "");
			
			Library.enterText("txt_paj_website", "https://reqa.rockinterview.in/postajob", "");
			Library.enterText("txt_paj_videolink", "https://www.youtube.com/watch?v=Cud39QOR_Pk", "");
			
			Library.click("btn_PAJ_Plus", "");
			Library.enterText("txt_Editor", "Strong development skills and experience", "");
			Library.click("btn_PostAJob", "");
			
			
//			Library.validateText("txt_PostAJob_JobPreview", "Job Preview", "");
//			Library.click("btn_PostAJob_Continue", "");
//			Library.click("btn_PostAJob_Continue", "");
//			Library.validateText("txt_PAJ_ToastMessage", "Job Posted successfully.", "");
			
			Reports.pass("Employer filled all the details from Post A Job page");
		} catch (Exception e) {
			Reports.fail("Employer unable to fill post a job details", e.getMessage());
		}
	}
	@Then("^I Verify the job preview page$")
	public static void jobPreview() throws Exception {
		try {
			Library.validateText("txt_PostAJob_JobPreview", "Job Preview", "");
			Library.click("btn_PostAJob_Continue", "");
			
//			Library.click("btn_PostAJob_Continue", "");
//			Library.validateText("txt_PAJ_ToastMessage", "Job Posted successfully.", "");
			
			Reports.pass("Verified the job preview page");
		} catch (Exception e) {
			Reports.fail("Employer unable to verify the job preview page", e.getMessage());
		}
	}
	
	public static void planpopupscreen() throws Throwable {
		try {
			try {
			
			String popup=Library.getElement("txt_Pricing_popup_RE").getText();
			if(popup.contains("Pricing")) {
				Library.click("clk_HP_Pricing_Platinum", "");
				Thread.sleep(1000);
				Access.payment();
				Access.webtransactionSuccessorFail("Success");		
			}
			}catch(Exception ee) {
				try {
					Library.validateText("txt_PostAJob_JobPreview", "Job Preview", "");
				}catch(Exception exe) {
					
					Reports.fail("Failed to post a job ", null);
				}
			}
		
//			Reports.pass("Verified the job preview page");
		} catch (Exception e) {
			Reports.fail("Failed to post a job ", e.getMessage());
		}
	}
	
@Then("^I Verify Job Detailes$")
public static void TrainerDetails() throws Exception {
	try {
		Library.click("btn_PostAJob_Continue", "");
//		Library.validateText("txt_PostAJob_JobPreview", "Job Preview", "");
		Library.click("btn_PostAJob_Continue", "");
//		Library.click("btn_PostAJob_Continue", "");
//		Library.validateText("txt_PAJ_ToastMessage", "Job Posted successfully.", "");
		
		Reports.pass("Employer posted job successfully.");
	} catch (Exception e) {
		Reports.fail("Employer unable to post a job", e.getMessage());
	}
}
//**** Job Details verification in mobile ***
@Then("^I validate job details$")
public static void appverification() throws Exception {
	try {
		Library.getElement("btn_menu").click();
		Library.getElement("clk_Jobs").click();
		Library.validateText("txt_jobtitle", "automation test engineer","");
		Library.validateText("txt_jobtime", "Just now","");
		Library.validateText("txt_jobcompany", "Rock Interview","");
		Library.validateText("txt_jobskill", "Selenium","");
		Library.validateText("txt_jobexp", "7-10 Years","");
		Library.validateText("txt-joblocation", "Bangalore","");
		Library.click("btn_Jobs_Apply", "");
		Library.click("btn_applyjob", "");
		Thread.sleep(1000);
		
		
		Reports.pass("Job details validated and applyed successfully");
	} catch (Exception e) {
		Reports.fail("Employer unable to post a job", e.getMessage());
	}
}


}