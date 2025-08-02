package com.pack.peddledigitals.stepdefs;

import java.io.IOException;

import org.openqa.selenium.WebElement;

import com.pack.peddledigitals.libraries.Library;
import com.pack.peddledigitals.utils.Reports;

import cucumber.api.java.en.When;

@SuppressWarnings("unused")
public class rolechange{
	
	@When("^I request for Rolechange$")
public static void rolechange() throws IOException {
		
		try {
            Library.click("btn_menu","");
			Library.click("txt_mentor","");
			Library.click("txt_apply","");
//			Library.validate("txt_verification", "Verification");
			Library.click("txt_Years","");
			Library.click("clk_2yrs", "");
			Library.click("clk_OK", "");
			Library.click("clk_ExpMonths","");
			Library.click("select_2Months","");
			Library.click("clk_OK", "");
			Library.click("clk_Technologies", "");
			Library.click("select_AdvJava", "");
			Library.click("tech_Confirm", "");
			Library.click("txt_Morning", "");
			Library.click("txt_Afternoon", "");
			Library.click("txt_Evening", "");
			Library.enterText("txt_CurrentCompany", "Rock Interview", " ");
			Library.enterText("txt_PreferredCompany", "Rock Enterprise", " ");
			Library.click("txt_save", "");
			Library.getElement("btn_menu").click();
			Library.getElement("clk_editimage").click();
			Thread.sleep(1000);
			
//			Library.validate("txt_awaiting", "Awaiting Approval");
			
			Reports.pass("Jobseeker Requested Successfully for mentor role from Mobile ");
			}
       catch (Exception e) {
    	   Reports.fail("Jobseeker Unable to request for mentor role ", e.getMessage());
		    }
	}
	
	@When("^I Aprove the Rolechange Request")
	public static void acceptrolechange() throws IOException {
			
		try {
			
			Library.enterText("txt_RIAdmin_Username", "admin1@rockinterview.com", " ");
			Library.enterText("txt_RIAdmin_Password", "admin123@ri", " ");
			Library.click("btn_RIAdmin_SignIn","");
			Library.click("admin_profile","");
			Library.click("admin_jobseeker","");
			Library.enterText("js_search", "8095283666", " ");
			Thread.sleep(3000);
//			Library.click("btn_roletype","");
//			Library.click("btn_requested","");
			Library.click("btn_admin_search","");
     		Library.click("btn_Js_edit","");
     		Thread.sleep(3000);
			Library.click("btn_rolechange","");
			Library.click("btn_approved","");
			Library.validateText("btn_conformation", "Are you sure you to make user as Role change?","");
			Library.click("btn_acceptconformation","");
			Library.click("txt_Admprofile_cancel","");
//			Library.click("btn_rolepoupcancel","");
			Reports.pass("Admin successfully approved rolechange request");
			Thread.sleep(5000);
			Library.click("btn_jsdownload resume","");
     		Reports.pass("downloded resume successfully from JS tab ");
			Library.click("admin_Interviewers","");
			Library.enterText("js_search", "8095283666", " ");
			Library.click("btn_admin_search","");
      		Library.getText("txt_rolechangeprofile");
      		Library.click("btn_Intdownload resume","");
      		Reports.pass("downloded resume successfully from Int tab ");
			Reports.pass("Approved profile successfully displaying in Interviewers page");
			}
	       catch (Exception e) {
	    	   Reports.fail("Admin Unable to approve", e.getMessage());
			    }
		}
	
	@When("^Admin Verify & Recomended$")
	public static void approvedasint() throws IOException {
			
			try {
				Library.enterText("txt_RIAdmin_Username", "admin1@rockinterview.com", " ");
				Library.enterText("txt_RIAdmin_Password", "admin123@ri", " ");
				Library.click("btn_RIAdmin_SignIn","");
				Library.click("admin_profile","");
				Library.click("admin_Interviewers","");
				Library.enterText("js_search", "8095283666", " ");
				Library.click("btn_admin_search","");
				Thread.sleep(3000);
				Library.click("btn_intedit","");
				Library.click("txt_Adm_inprogress","");
				Library.click("txt_verified","");
				Library.click("btn_recomended","");
				Thread.sleep(2000);
				Library.click("txt_profilesave","");
				Library.validateText("txt_edited","User edited successfully.","");
				Reports.pass("Admin Verified & Recomended");
				}
		       catch (Exception e) {
		    	   Reports.fail("Admin Unable to Verify & Recomeneded", e.getMessage());
				    }
		}
	
	@When("^I validate the edited profile details from Verification page$")
	public static void verifyeditprofileDetails() throws Throwable {
		try {
			Thread.sleep(5000);
			Library.click("btn_menu","");
			Library.click("clk_editimage","");
			Thread.sleep(2000);
			Library.validateText("EP_ExpYears", "2 Years", "2 Years");
			Library.validateText("EP_ExpMonth", "2 Months", "2 Months");
			Library.validateText("EP_Tech", "Advance Java", "Advance Java");
			Reports.pass("Edited profile details displayed");

		} catch (Exception e) {
			Reports.fail("Edited profiles details not displayed", e.getMessage());
		}
	}
	
	@When("^I Reject the Rolechange Request")
	public static void rejectrolechange() throws IOException {

	try {

	      Library.click("admin_profile","");
	      Library.click("admin_jobseeker","");
	      Library.enterText("js_search", "8095283666", " ");
	      Thread.sleep(3000);
	      Library.click("btn_roletype","");
	      Library.click("btn_requested","");
	      Library.click("btn_admin_search","");
	      Thread.sleep(3000);
	      Library.click("btn_Js_edit","");
	      Thread.sleep(2000);
	      Library.click("btn_rolechange","");
	      Library.click("btn_rejected","");
	// Library.click("btn_approved","");
	      Library.validateText("btn_conformation", "Are you sure you to make user as Role change?","");
	      Library.click("btn_reject_yes", "");
	      Thread.sleep(2000);
//	            Library.click("btn_rolepoupcancel","");
	Reports.pass("Admin successfully rejected rolechange request");


	}
	      catch (Exception e) {
	      Reports.fail("Admin Unable to reject", e.getMessage());
	   }
	}
	
	
		}

        

