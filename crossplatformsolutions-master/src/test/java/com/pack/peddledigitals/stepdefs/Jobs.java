package com.pack.peddledigitals.stepdefs;

import java.io.IOException;

import com.pack.peddledigitals.libraries.Library;
import com.pack.peddledigitals.utils.Reports;

import cucumber.api.java.en.Then;
import cucumber.api.java.en.When;

public class Jobs {
	
	@When("^I select the jobs button from hamburger menu")
	public static void selectJobsmenufromhamburger() throws IOException {
		try {
			Library.click("btn_Menu", "");
			Library.click("btn_jobsmenu", "");
			
			Reports.pass("Successfully navigated jobs page");

		}

		catch (Exception e) {

			Reports.fail("Failed to navigate jobs page", e.getMessage());
		}
	}
	
	@When("^I verify the jobs from hamburger menu")
	public static void verifyJobscountfromhamburger() throws IOException {
		try {
			Library.click("btn_Menu", "");
			
//			StepDefs.VerifyObjectPresent("");
			String jobsCount=Library.getElement("txt_jobs_count_app").getText();
			
			Reports.pass("Jobs count text displayed as : "+jobsCount);
			
		}
		
		catch (Exception e) {
			
			Reports.fail("Jobs count is not displaying", e.getMessage());
		}
	}
	
	
	@Then("^I verify the (.*) job details from jobs page")
	public static void verifyJobsdetailsfromhamburger(String job) throws IOException {
		try {
			
			Library.click("btn_jobs_details_arrow", "");
			Library.click("btn_jobs_jobdetails_tab", "");
			
			if(job.equalsIgnoreCase("Gig")) {
				
				Library.validateText("txt_job_rateperhr", "1000", "");
				Library.validateText("txt_job_hours", "5", "");
				Library.validateText("txt_jobs_description", "Strong development skills and experience", "");
//				Reports.pass("Rate/hr , hours , description displayed as per the employer posted a job");
				
			}else if(job.equalsIgnoreCase("Full Time")) {
				Library.validateText("txt_jobs_description", "Strong development skills and experience", "");
				
			}
			
			Reports.pass("Job details displayed as per the employer posted a job");
			

			
		}
		
		catch (Exception e) {
			
			Reports.fail("Job details is not displaying as per the employer posted a job", e.getMessage());
		}
	}
	
	
	@Then("^I select the website link and video in app browser")
	public static void verifylinksopeninappbrowser() throws IOException {
		try {
			Library.click("btn_jobs_details_arrow", "");			
			Thread.sleep(1000);
			Library.click("btn_jobs_websitelink", "");
			Thread.sleep(1000);
			StepDefs.VerifyObjectPresent("btn_inappbrowser_close");
			Thread.sleep(20000);
			Library.validateText("txt_PAJ_enterYourJD", "Enter your Job Details", "");
			Library.click("btn_inappbrowser_close", "");
			Thread.sleep(1000);
			
			Reports.pass("Website link opened in in-app browser");
			
			Library.click("btn_jobs_video", "");
			Thread.sleep(1000);
			StepDefs.VerifyObjectPresent("btn_inappbrowser_close");
			Thread.sleep(10000);
			Library.validateText("txt_jobs_video_name", "Download the Rock Interview app", "");
			Library.click("btn_inappbrowser_close", "");
			Thread.sleep(1000);
			
			Reports.pass("Video opened in in-app browser");
			
		}
		
		catch (Exception e) {
			
			Reports.fail("Website or video links are not opening in in-app browser", e.getMessage());
		}
	}
	
	
	@Then("^I verify the (.*) job apply confirmation message")
	public static void verifyJobConfirmationMessage(String Jobtype) throws IOException {
		try {
		
			
			Library.click("btn_jobs_Main_apply", "");
			Library.click("btn_jobs_skip", "");
			Library.validateText("txt_jobs_ApplyJob_header", "Apply Job", "");
			Library.validateText("txt_jobs_confirmation_apply", "Are you sure you want to apply for this Job?","");
			Thread.sleep(1000);
			
			Reports.pass(Jobtype+" job confirmation popup displayed");
			
		}
		
		catch (Exception e) {
			
			Reports.fail(Jobtype+" job confirmation popup is not displaying", e.getMessage());
		}
	}
	
	@When("^I verify the jobs confirmation functionality")
	public static void verifyJobsConfirmationFunc() throws IOException {
		try {
			Library.click("btn_jobs_Main_apply", "");
			Library.click("btn_jobs_skip", "");
			Library.click("btn_jobs_cancel", "");
			Thread.sleep(1000);
			
			
			Reports.pass("User selected 'Cancel' button from popup , user navigated jobs list page");
			
			
			Library.click("btn_jobs_Main_apply", "");
			Library.click("btn_jobs_skip", "");
			Library.click("btn_jobs_popup_apply", "");
			Thread.sleep(1000);
			
			
			Reports.pass("Job applied successfully");
			
		}
		
		catch (Exception e) {
			
			Reports.fail("Unable to verify jobs confirmation functionality", e.getMessage());
		}
	}
	
	@When("^I verify the jobs count and job share from job list page$")
	public static void jobsfromjoblist() throws Throwable {
		try {
           
			Library.click("btn_Menu", "");
			Library.click("clk_editimage", "");
			Library.validateText("txt_tech_empty", "", "");
			Library.click("btn_Menu", "");
			Library.click("btn_jobsmenu", "");
			Library.click("clk_Search", "");
			Library.click("clk_Manual", "");
//			Library.enterText("txt_munual", "Manual Testing", "Manual Testing");
//			Library.click("clk_Manual", "");
			Library.validateText("txt_ManualTesting", "Manual Testing", "Manual Testing");
			Library.getElement("clk_Share").click();
			Library.getElement("clk_Gmail ").click();
		    StepDefs.enterText("txt_gmail_recipient", "Sai.p@rockinterview.in","");
		    Library.getElement("btn_gmail_send").click();
			
			Reports.pass("Job displayed and share successfully");
		
		}
			
    catch (Exception e) {
			
			Reports.fail("Failed to display jobs in job list page'", e.getMessage());
		}
	}
	
	@When("^I verify the jobs drop down from job list page$")
	public static void jobpagedropdown() throws Throwable {
		try {
           
			Library.click("clk_Menu", "");
			Library.click("clk_Jobs", "");
			Library.click("clk_dropdown", "");
			Library.validateText("clk_CompanyDetails ", "Company Details", "Company Details");
			Library.click("clk_JobDetails", "");
			Library.validateText("clk_JobDetails ", "Job Details", "Job Details");
			Reports.pass("Job tabs displayed successfully");
		
		}
			
    catch (Exception e) {
			
			Reports.fail("Failed to job tabs display in job list page'", e.getMessage());
		}
	}
}
