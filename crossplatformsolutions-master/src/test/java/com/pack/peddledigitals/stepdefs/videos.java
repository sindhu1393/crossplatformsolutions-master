package com.pack.peddledigitals.stepdefs;

import java.io.IOException;

import com.pack.peddledigitals.libraries.Library;
import com.pack.peddledigitals.utils.Reports;

import cucumber.api.java.en.Then;
import cucumber.api.java.en.When;
import io.appium.java_client.android.AndroidDriver;

public class videos {
	
	@When("^I play & Stop the video$")
	public static void play() throws Throwable {
		
		try {
			Library.getElement("btn_menu").click();
			Library.getElement("btn_VideoResume_Menu").click();
			Library.getElement("btn_videoplay").click();
			Thread.sleep(3000);
			Library.getElement("btn_videostop").click();
			Reports.pass("Videoplayed successfully");
			
		} catch (Exception e3) {
			Reports.fail("Unbale to play the video", "");
		}
	}
	@When("^I delete the video$")
	public static void delete() throws Throwable {
		
		try {
			
			Library.getElement("btn_videodel").click();
			Library.getElement("btn_videodelconform").click();
			Reports.pass("Video Deleted successfully");
			
		} catch (Exception e3) {
			Reports.fail("Unbale to Delete the video", "");
		}
	}
	
	@When("^I Cancel the Interview$")
	public static void download1() throws Throwable {
		
		try {
			Library.click("btn_interviews_menu","");
			Library.click("clk_Cancel", "");
			Library.click("btn_yes_confirm", "");
			Reports.pass("Interview Cancelled successfully");
			
		} catch (Exception e3) {
			Reports.fail("Unbale to Cancel the Interview", "");
		}
		
		
	
}
	@When("^I download the Resume$")
	public static void download() throws Throwable {
		
		try {
			Library.click("btn_interviews_menu","");
			Library.click("clk_Resume", "");
			
			Reports.pass("Resume downloaded successfully");
			
		} catch (Exception e3) {
			Reports.fail("Unbale to download", "");
		}
}	
	
	@When("^I submit the Feedback$")
	public static void download11() throws Throwable {
			
			try {
				Library.click("btn_Menu","");
				Library.click("clk_Interviews", "");
				Library.click("clk_Feedback", "");
				Library.click("clk_Yourfeedback", "");
				Library.click("rate_Analytical", "");
				Library.click("rate_Domain", "");
				Library.click("rate_Technical", "");
				Library.click("rate_Communication", "");
				Library.click("rate_Attitude", "");
				Library.click("clk_Interviewed Skills", "");
				Library.click("select_AdvJava", "");
				Library.click("tech_Confirm", "");
				Library.enterText("txt_enterFeedback", "Testingautomation", "");
				Library.enterText("enter_Areasimproment", "automationtesting", "");
				Thread.sleep(10000);
				//Library.click("txt_Feedback", "");
				
				Thread.sleep(10000);
				Library.click("clk_Submit", "");
				Reports.pass("Feedback Submitted Successfully");
				
			} catch (Exception e3) {
				Reports.fail("Unable to submit feedback", "");
			}

		
	}
	
	@When("^I navigate to All pages$")
	public static void Navigatepages() throws Throwable {
		
		try {
			Library.click("btn_Dashboard","");
			//Library.click("btn_Menu","");
			Library.click("btn_Jobs", "");
			Library.click("btn_Menu","");
			Library.click("btn_Dashboard","");
			Library.click("btn_Personalised Trainings", "");
			//Thread.sleep(5000);
			Library.click("btn_Menu","");
			Library.click("btn_Dashboard","");
			Library.click("btn_Mentors", "");
			Library.click("btn_Menu","");
			Library.click("btn_Dashboard","");
			Library.click("btn_Groups", "");
			Library.click("btn_Menu","");
			Library.click("btn_Dashboard","");
			Library.click("btn_VideoResume", "");
			Library.click("btn_Menu","");
			Library.click("btn_Dashboard","");
			Library.click("btn_Interviews", "");
			Thread.sleep(5000);
			Library.click("btn_Menu","");
			Library.click("btn_Dashboard","");
			Library.click("btn_Membership", "");
			
			
			Reports.pass("User navigates all pages");
		
			
		} catch (Exception e3) {
			Reports.fail("Unable to navigate", "");
		
		}
        }
	@When("^I click audio/video and report download buttons$")
	public static void JSFeedback() throws Throwable {
		
		try {
			Library.click("btn_interviews_menu","");
			Library.click("clk_Feedback_btn", "");
			Library.click("btn_A/Vdownload", "");
			Library.click("btn_Menu","");
			Library.click("btn_Settings","");
			Library.click("btn_audio_toggle", "");
			Library.click("btn_Menu","");
			Library.click("btn_interviews_menu","");
			Library.click("clk_Feedback_btn", "");
			Library.click("btn_A/Vdownload", "");
			Library.validateText("txt_hintmessage", "Currently unavailable", "");
			
			
			
			Reports.pass("Reports are restricted");
		
			
		} catch (Exception e3) {
			Reports.fail("Unable to hint message", "");
		
		}
		}
	@When("^I validate the JS feedback$")
	public static void JSFeedback1() throws Throwable {
		
		try {
			Library.click("btn_interviews_menu","");
			Library.click("clk_Feedback_btn", "");
			Library.validateText("txt_JS_Feedback", "Feedback", "");
			
			
			Reports.pass("JS given feedback");
		
			
		} catch (Exception e3) {
			Reports.fail("Feed back is not available", "");
		
		}
		}
	@When("^I validate the Interviewer given feedback$")
	public static void JSFeedback11() throws Throwable {
		
		try {
			Library.click("btn_interviews_menu","");
			Library.click("clk_Feedback_btn", "");
			Library.validateText("txt_JS_Feedback", "Feedback", "");
			
			
			Reports.pass("Interviewer given feedback is displayed");
		
			
		} catch (Exception e3) {
			Reports.fail("Feed back is not available", "");
		
		}}
	@When("^I view the group description in chat page$")
	public static void Groupdescription() throws Throwable {
		
		try {
			Library.click("btn_chaticon","");
			Library.validateText("txt_groupdescription","Connected with", "");
			Reports.pass("Group description is displayed");
		
			
		} catch (Exception e3) {
			Reports.fail("Unable to view the user details", "");	
		
		}

}
	
	@When("^I view the User details in chat page$")
	public static void JSFeedback111() throws Throwable {
		
		try {
			Library.click("btn_chaticon","");
			Library.click("clk_Members", "");
			Library.click("clk_Avator", "");
			Library.validateText("txt_name", "ST", "");
			Library.validateText("txt_Technology", "Technology", "");
			Library.validateText("txt_Experience", "Experience", "");
//			Library.validateText("txt_Interviewstaken", "No.of Interviews Taken", "");
			Reports.pass("User details should display");
		
			
		} catch (Exception e3) {
			Reports.fail("Unable to view the user details", "");
		
		}

}
	
	
	
}