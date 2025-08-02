package com.pack.peddledigitals.stepdefs;

import java.io.IOException;
import java.util.logging.Logger;


import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import com.pack.peddledigitals.stepdefs.PostAJobFunctionality;
import com.pack.peddledigitals.libraries.Library;
import com.pack.peddledigitals.utils.Reports;

import cucumber.api.java.en.When;

public class Hiring {
	
	@When("^I copy the Hiring id$")
	public static void copy() throws IOException {
		//String myOrderText = driver.findElement(By.xpath("ypur xpath to order id")).getText();
		
		 try {
		    	
		    	Library.getElement("btn_menu").click();
				Library.getElement("btn_menu_RockHiringID").click();
				String HiringID = Library.getElement("txt_RockHiringID").getText();
//				Library.getElement("clk_hireidcopy").click();
//				Thread.sleep(2000);
		    	Library.getElement("clk_Chaticon").click();
		    	Library.getElement("clk_Employer").click();
		    	Library.getElement("clk_adminsupport").click();
		    	String HiringIDLink = "https://reqa.rockinterview.in/hiring-id?hiringId=" + HiringID;
		    	Library.getElement("clk_Textarea").sendKeys(HiringIDLink);
		    	Library.getElement("clk_sendchatbutton").click();
		    	Library.getElement("txt_id").click();
		    	Thread.sleep(25000);
		    	Library.validateText("hireid_exp", "Experience :","");
			
		    Reports.pass("Successfully js shared HireId and disaplying in Enterprise ");
		}

		catch (Exception e) {

			Reports.fail("Unable to copy Hiring ID through Gmail", e.getMessage());
		}
	}

	
	
	/*
	 * 
	 * Employer send message to Mobile user
	 * 
	 */

	@When("^Employer send message to hiring profile$")
	public static void hiringEmployerChat() throws IOException {
		try {
			Library.getElement("btn_GU_RH_chat").click();
			Library.getElement("btn_GU_RH_chat_yes").click();
			
			Access.reSignin();
			Chat.employerChat();
//			Reports.pass("Successfully employer sent message to Hiring profile ");
		}

		catch (Exception e) {

			Reports.fail("Unable to send message", e.getMessage());
		}
	}
	
	
	/*
	 * 
	 * Verify Hiring ID Profile details 
	 * 
	 */
	
	@When("^I verify the hiring profile details from RE$")
	public static void verifyhiringdetailsfromRE() throws IOException {
		try {
			
			/* User Name and Exp */
			String username=Library.getElement("btn_GU_RH_username").getText();
			String userExp=Library.getElement("btn_GU_RH_Exp").getText();
			Reports.pass("Hiring profile 'Name' and 'EXP' is displayed as : " +username+" , "+userExp);
			
			/* Verify Chat , Email , Share , Favourite and Video icon */
			StepDefs.VerifyObjectPresent("btn_GU_RH_chat");
			StepDefs.VerifyObjectPresent("btn_GU_RH_email");
			StepDefs.VerifyObjectPresent("btn_GU_RH_share");
			StepDefs.VerifyObjectPresent("btn_GU_RH_fav");
			StepDefs.VerifyObjectPresent("btn_GU_RH_VideoIcon");
			
			Reports.pass("Chat , Email , Share , Favourite and Video icon displayed");
			
			/* Verify Education , Skills , Current Employer , Role */
			
			StepDefs.VerifyObjectPresent("txt_RE_hiring_education");
			StepDefs.VerifyObjectPresent("txt_RE_hiring_skills");
			StepDefs.VerifyObjectPresent("txt_RE_hiring_currentEmployer");
			StepDefs.VerifyObjectPresent("txt_RE_hiring_Role");
			
			Reports.pass("Education , Skills , Current Employer , Role displayed");
			
			/* Verify Current CTC and Expected CTC */
			
			StepDefs.VerifyObjectPresent("txt_RE_hiring_cctc");
			StepDefs.VerifyObjectPresent("txt_RE_hiring_ectc");
			
			Reports.pass("Current CTC and Expected CTC displayed");
			
			/* Verify Notice period , Preffered Location and Download resume */
			StepDefs.VerifyObjectPresent("txt_RE_hiring_noticeperiod");
			StepDefs.VerifyObjectPresent("txt_RE_hiring_preferredLocation");
			StepDefs.VerifyObjectPresent("btn_RE_hiring_downloadresume");
			
			Reports.pass("Notice period , Preffered Location and Download resume displayed");
		}
		
		catch (Exception e) {
			
			Reports.fail("Hiring details not displayed", e.getMessage());
		}
	}
	
	
	@When("^I role an offer for the mobile user$")
	public static void roleAnOffer() throws Throwable {
		try {
			Thread.sleep(1000);
			Library.getElement("btn_HPID_clickHire").click();
			Library.getElement("clk_FindProfiles_Jobtitle").sendKeys("Testing");
			String JobTitle=Library.getElement("clk_FindProfiles_Jobtitle").getAttribute("value");
			
			Reports.pass("Job title is : "+JobTitle);
			
			Library.getElement("clk_FindProfiles_Proposedsalary").sendKeys("5LPA");
			String ProposedSalary=Library.getElement("clk_FindProfiles_Proposedsalary").getAttribute("value");
			
			Reports.pass("Proposed salary is : "+ProposedSalary);
			
			Library.getElement("clk_Findprofiles_Joiningdate").click();
			Library.getElement("clk_Findprofiles_calender_nextmonth").click();
			Library.getElement("clk_Findprofiles_CalenderDate").click();
			String JoiningDate=Library.getElement("clk_Findprofiles_Joiningdate").getAttribute("value");
			
			Reports.pass("Joining date is : "+JoiningDate);
			
			Library.getElement("btn_Findprofiles_proposeoffer").click();

			Reports.pass("Successfully rolled an offer");
		}

		catch (Exception e) {

			Reports.fail("Unable to rolled an offer", e.getMessage());
		}
	}
	
	
	@When("^I role an offer for the Hiring Profile$")
	public static void hiringroleAnOffer() throws Throwable {
		try {
			
			Library.getElement("btn_HPID_clickHire").click();
			Library.getElement("btn_GU_scheduleInterview_yes").click();
			
			Access.reSignin();
			roleAnOffer();
			
			
			Reports.pass("Successfully rolled an offer to hiring profile");
		}
		
		catch (Exception e) {
			
			Reports.fail("Unable to rolled an offer", e.getMessage());
		}
	}
	
	@When("^I search for profile with (.*) and (.*)$")
	public static void searchWithSkillsandLocation(String skill , String location) throws IOException {
		try {
			Thread.sleep(1000);
			Library.enterText("txt_HP_Findprofile_Skills", skill, "");
			Library.click("Drpdwn_HP_Findprofiles_Skills", "");
			Library.enterText("txt_HP_Findprofile_Location", location, "");
			Library.click("Drpdwn_HP_Findprofiles_Skills", "");
			Library.click("btn_HP_Findprofiles_Search", "");
			Thread.sleep(1000);
			
			Reports.pass("User successfully searched with "+skill+","+location);
			
		} catch (Exception e) {
			
			Reports.fail("User unable to search with "+skill+","+location, e.getMessage());
		}
	}
	@When("^I verify RE profile$")
	public void verifyREprofile() throws Throwable {
		try {
			
			Thread.sleep(1000);
			String REProfileName=Library.getElement("btn_RE_profile_name").getText();
			Reports.pass("RE profile displayed as : "+REProfileName);
		}catch(Exception e) {
			Reports.fail("No profiles displaying", e.getMessage());
		}
	}
	
	@When("^Employer send message to (.*) user")
	public static void employerChatmsg(String type) throws Throwable {
		try {
			try {
				Library.click("clk_Findprofiles_Chat_icon", "");
				Library.enterText("txt_Findprofiles_chat_enter", "Hi " + type + " user", "");
				Library.click("clk_Findprofiles_chat_send", "");
				Library.getElement("txt_popup_chat_upgrade").getText();
				Library.getElement("btn_chat_upgradeyes").click();
				PostAJobFunctionality.planpopupscreen();
				Library.click("btn_Block_Yes", "");
				Library.enterText("txt_Findprofiles_chat_enter", "Hi " + type + " user", "");
				Library.click("clk_Findprofiles_chat_send", "");
				Library.click("Btn_SignIn_Close", "");
			} catch (Exception ee) {
				try {
					Library.click("Btn_SignIn_Close", "");
				} catch (Exception e) {

					Reports.fail("Unable to send message", e.getMessage());
				}

			}

			Reports.pass("Successfully employer sent message to " + type + " user");

		}

		catch (Exception e) {

			Reports.fail("Unable to send message", e.getMessage());
		}
	}
	
	@When("^I verify the upgrade hint box for RE profile with (.*) user$")
	public void verifytheUpgradeHintBoxREprofile(String useracc) throws Throwable {
		try {
			
			Thread.sleep(1000);
			Library.click("clk_Findprofiles_Videoicon", "");
			Library.validateText("txt_Videoprofile_Silver", "Profile video is available only for Platinum users","");
			
			if(useracc.equalsIgnoreCase("Silver")) {
			
			Library.click("btn_hiring_scheduleInterview_button", "");
			Library.validateText("txt_ScheduleInterview_Silver", "Schedule Interview is currently available only for Gold/Platinum users","");
			
//			Library.click("btn_hiring_ClickandHire", "");
//			Library.validateText("txt_clickandhire_Silver", "Make an Offer is currently available only for Gold/Platinum users","");
			
			}
			
			Reports.pass("Upgrade your plan ? hint box displayed ");
		}catch(Exception e) {
			Reports.fail("Upgrade your plan ? hint box wa not displayed", e.getMessage());
		}
	}
	
	@When("^I verify the RE guest user Hiring profile toast messages$")
	public void GuestusertoastMessages() throws Throwable {
		try {
			
			Thread.sleep(1000);
			Library.click("clk_Findprofiles_Videoicon", "");
			Library.validateText("txt_guest_videotoast", "Access this feature by Login/Register.", "");
			Thread.sleep(1000);
			Library.click("btn_Oppo_Chat", "");
			Library.validateText("txt_guest_chattoast", "Access this feature by Login/Register.", "");
			Thread.sleep(1000);
			Library.click("img_Findprofiles_Email", "");
			Library.validateText("txt_guest_emailtoast", "Access this feature by Login/Register.", "");
			Thread.sleep(1000);
			Library.click("clk_Findprofiles_Shareicon", "");
			Library.validateText("txt_guest_sharetoast", "Access this feature by Login/Register.", "");
			Thread.sleep(1000);
			Library.click("clk_Findprofiles_Favorite", "");
			Library.validateText("clk_SignIn", "Sign In", "");
			Thread.sleep(1000);
			Library.click("clk_HP_broucher_closebutton", "");
			Library.click("btn_hiring_scheduleInterview_button", "");
			Library.validateText("txt_guest_scheduletoast", "Access this feature by Login/Register.", "");
			Thread.sleep(1000);
			Library.click("txt_downloadresume", "");
			Library.validateText("clk_SignIn", "Sign In", "");
			Library.click("clk_HP_broucher_closebutton", "");
			Thread.sleep(1000);
			Reports.pass("Access this feature by Login/Register. Do you want to Login? hint displayed for Chat , Email, Share , Schedule Interview , Resume download , Video");
			Reports.pass("Sign In popup displayed for Favourites and Downlaod resume");
		}catch(Exception e) {
			Reports.fail("Toast message is not displaying", e.getMessage());
		}
	}
	
	@When("^I verify the rock hiring ids$")
	public static void differentrockhiringids() throws Throwable {
	
		
		 try {
		    	
			 Library.click("btn_Menu", "");
			 Library.click("btn_menu_RockHiringID", "");
//			 Library.validateText("txt_rockid", "", "");
			 Library.getElement("txt_rockid").getText();
			 schedule.logout();
			 StepDefs.launchApp("");
		     Loggedin.mobilelogin("INT");
			 
		     Library.click("btn_Menu", "");
			 Library.click("btn_menu_RockHiringID", "");
//			 Library.validateText("txt_rockid", "", "");
			 Library.getElement("txt_rockid").getText();
		    Reports.pass("Successfully verified the rock hiring id ");
		}

		catch (Exception e) {

			Reports.fail("Failed to verify the Rock hiring id", e.getMessage());
		}
	}

	@When("^I shared the hiring id from hiring id page$")
	public static void sharedhiringid() throws Throwable {
	
		
		 try {
		    	
			 Library.click("btn_Menu", "");
			 Library.click("btn_menu_RockHiringID", "");
			 Library.click("btn_HiringID_Sharebutton", "");
			 Library.getElement("btn_trainingshare_gmail").click();
			 StepDefs.enterText("txt_gmail_recipient", "Sai.p@rockinterview.in","");
			 Library.getElement("btn_gmail_send").click();
		    Reports.pass("Successfully shared the rock hiring id ");
		}

		catch (Exception e) {

			Reports.fail("Failed to share the Rock hiring id", e.getMessage());
		}
	}
	
	@When("^I Copied the hiring id from hiring id page$")
	public static void copiedthehiringid() throws Throwable {
	
		
		 try {
		    	
			 Library.click("btn_Menu", "");
			 Library.click("btn_menu_RockHiringID", "");
			 Library.click("btn_HiringID_Copy", "");
			 Library.getElement("btn_trainingshare_gmail").click();
			 StepDefs.enterText("txt_gmail_recipient", "Sai.p@rockinterview.in","");
			 Library.getElement("btn_gmail_send").click();
		    Reports.pass("Successfully copied the rock hiring id ");
		}

		catch (Exception e) {

			Reports.fail("Failed to copied the Rock hiring id", e.getMessage());
		}
	}

	@When("^I Select the Scedule Interview button from hiring id page$")
	public static void selectsceduleinterviewbutton() throws Throwable {
	   try {
		    	
			 Library.click("btn_Menu", "");
			 Library.click("btn_menu_RockHiringID", "");
			 Library.click("btn_HiringID_Sceduleinterview", "");

		    Reports.pass("user scedule the interview from hiring id page ");
		}

		catch (Exception e) {

			Reports.fail("Failed to scedule the interview from hiring id page", e.getMessage());
		}
	}
	
	@When("^I Scedule Interview from hiring id as (.*)")
	public void Sceduleinterview(String interview) throws Throwable {
		try {
			Library.click("clk_setup_Technology", "");
			Library.click("select_AdvJava", "");
			Library.click("tech_Confirm", "");
			Library.click("btn_setup_InterviewLevel", "");
			Library.click("btn_Interviewlevel_basic", "");
			Library.click("btn_Experience_OK", "");
			Library.click("btn_next", "");

			if (interview.equalsIgnoreCase("Free")) {

				Library.click("btn_popup_Free", "");
				Access.selectDateFromMobilapp();
				Thread.sleep(2000);
				Reports.pass("Successfully user taken " + interview + "Interview from popup");

			} else if (interview.equalsIgnoreCase("Paid")) {
				try {
					String freevspaid = Library.getElement("txt_FreevsPaidPopup").getText();
					Thread.sleep(1000);
					Library.click("btn_InterviewerSelection_skip", "");
					Access.selectDateFromMobilapp();
					Access.payment();
					Thread.sleep(2000);
					Reports.pass("Scheduled " + interview + " Interview from popup");
				} catch (Exception e) {
					try {
						Library.click("btn_InterviewerSelection_skip", "");
						Access.selectDateFromMobilapp();
						Access.payment();
						Thread.sleep(2000);
						Reports.pass("Scheduled " + interview + " Interview");
					} catch (Exception ee) {
						Reports.fail("Unable to schedule interview", "");
					}
				}
			} else if (interview.equalsIgnoreCase("Membership Interview")) {
				Library.click("btn_InterviewerSelection_skip", "");
				Access.selectDateFromMobilapp();
				Thread.sleep(3000);
				Reports.pass("Successfully user taken " + interview);
			}
		}catch (Exception e) {
			Reports.fail("Unable schedule interview", "");
		}
	}
	
}
