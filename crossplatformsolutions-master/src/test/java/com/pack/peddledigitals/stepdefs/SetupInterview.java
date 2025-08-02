package com.pack.peddledigitals.stepdefs;

import java.io.IOException;
import java.util.List;

import org.openqa.selenium.WebElement;

import com.pack.peddledigitals.libraries.Library;
import com.pack.peddledigitals.utils.AppData;
import com.pack.peddledigitals.utils.Reports;

import cucumber.api.java.en.Then;
import cucumber.api.java.en.When;

public class SetupInterview {

	@When("^I Setup Mock Interview as (.*)")
	public void setupmockInterview(String interview) throws Throwable {
		try {
			Library.click("btn_menu", "");
			Library.click("clk_SetupInterview", "");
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
	
	
	@When("^I select the (.*) membership")
	public void membership(String membership) throws IOException {
		try {
			Library.click("btn_Menu","");
			Library.click("btn_menu_membership","");
			if (membership.equalsIgnoreCase("standard")) {

				Library.click("btn_StandardMembership","");
				Library.click("btn_Membership_GetMem","");

			} else if (membership.equalsIgnoreCase("premium")) {
				Library.click("btn_Membership_GetMem","");

			} else if (membership.equalsIgnoreCase("upgrade")) {
				Library.click("btn_PremiumMembership","");
				Library.click("btn_UpgradeMembership","");
				
			} else if (membership.equalsIgnoreCase("renew")) {
				Library.click("btn_PremiumMembership","");
				Library.click("btn_UpgradeMembership","");
			}
			Access.payment();
			Thread.sleep(2000);
			Reports.pass("Successfully user taken " + membership + " membership");

		}

		catch (Exception e) {

			Reports.fail("Unable to take membership", e.getMessage());
		}
	}
	
	public static void schedueInterview() throws Throwable {

		try {
			schedule.Webfrompopup();
			Library.click("btn_SetupInterview_Skip", "");
			Thread.sleep(1000);
			Access.selectDateFromcalader();
     //		Access.payment();

		} catch (Exception e3) {
			Reports.fail("Unable to schedule interview", "");
		}
	}

	static String time = "";
	public static void selectInterviewTime(String date , String ScheduleInterview,String toastmessage) throws IOException {

		try {
			List<WebElement> elements = Library.getElements(date);
			try {
				for (int i = 0; i < elements.size(); i++) {

					elements.get(i).click();
					time = elements.get(i).getText();

					Library.getElement(ScheduleInterview).click();
					String toast = Library.getElement(toastmessage).getText();
					Thread.sleep(1000);

				}
			} catch (Exception e3) {
				try {
//				StepDefs.enterIntoIframe();
//				String popup = Library.getElement("txt_payment_value").getText(); //
//				System.out.println(popup);
					System.out.println(time);
					Reports.pass("Successfully selected time as : " + time);
					Thread.sleep(1000);
					
				} catch (Exception e2) {
					Reports.fail("Failed to select the time", "");
				}

			}
		} catch (Exception e3) {
			Reports.fail("Failed to select the time", "");
		}
	}
	
	
	@When("^I verify the scheduled interviews in app interviews page")
	public static void verifyappInterviews() throws Throwable {

		try {
			Thread.sleep(5000);
			String Interviewstime=Library.getElement("btn_ssetupInterview_time_mobile").getText();
			System.out.println(Interviewstime);
			System.out.println(time);
			
			if(Interviewstime.equalsIgnoreCase(time)) {
				Reports.pass("Scheduled interview is displayed in Interviews page");
			}else {
				Reports.fail("Schedule interview is not displayed", "");
			}
		} catch (Exception e3) {
			Reports.fail("Schedule interview is not displayed", "");
		}
	}
	@When("^I submit the int feedback")
	public static void submitintfeedback() throws Throwable {

		try {
			Library.click("btn_Menu","");
			Library.click("clk_Interviews","");
			Library.click("clk_Feedback","");
			Library.click("btn_YourFeedback","");
			Library.click("rate_Analytical","");
			Library.click("rate_Domain","");
			Library.click("rate_Technical","");
			Library.click("rate_Communication","");
			Library.click("rate_Attitude","");
			Library.click("rate_Analytical","");
			Library.click("clk_Technologies","");
			Library.click("select_AdvJava","");
			Library.click("tech_Confirm","");
			Library.enterText("txt_enterFeedback", "Testing", " ");
			Library.enterText("enter_Areasimproment", "Testing", " ");
			Library.click("clk_Submit","");
			
			
			
			Reports.pass("Successfully submitted the int feedback");
			
		} catch (Exception e) {
			Reports.fail("Failed to submit the int interview", "");
		}
		
	}
	@When("^I submit the js feedback")
	public static void submitjsfeedback() throws Throwable {

		try {
			Library.click("btn_Menu","");
			Library.click("btn_Interviews","");
			Library.click("btn_Feedback","");
			Library.click("btn_YourFeedback","");
			Library.click("btn_Ratings","");
			Library.enterText("txt_enterFeedback", "Testing", " ");
			Library.click("btn_Submt","");
			
			
			
			Reports.pass("Successfully submitted the js feedback");
			
		} catch (Exception e) {
			Reports.fail("Failed to submit the js feedback", "");
		}
		
	}
	@When("^I select the rate us button from hamburger menu$")
	public static void rateusButton() throws Throwable {
		try {
			Library.getElement("btn_Menu").click();				
			Library.getElement("btn_Rateusmenu").click();
			
			StepDefs.VerifyObjectExist("txt_rateus_playstore", "");
			
//			Library.validateText("txt_rateus_playstore", "1000", "");
			
			Thread.sleep(2000);
			
			Reports.pass("User navigated play store and 'Google Play' text present at the play store");
			
		} catch (Exception e) {
			
			Reports.fail("Failed to navigate playstore", e.getMessage());
		}
	}
	@Then("^I verify the help functionality$")
	public static void verifyHelp() throws Throwable {
		try {
			Library.getElement("btn_Help").click();				
			Library.getElement("btn_Help_email").click();
			StepDefs.enterText("txt_help_email", "Hello","");
			Library.getElement("btn_help_email_send").click();
			
			Thread.sleep(2000);
			
			Reports.pass("Successfully user sent mail");
			
		} catch (Exception e) {
			
			Reports.fail("Failed to send mail", e.getMessage());
		}
	}
	
	@When("^I select the invite friends button from hamburger menu$")
	public static void inviteFriends() throws Throwable {
		try {
			Library.getElement("btn_Menu").click();				
			Library.getElement("btn_InvitefriendsMenu").click();
			
			Reports.pass("Successfully user navigated invite friends page");
						
			Thread.sleep(2000);
			
		} catch (Exception e) {
			
			Reports.fail("Failed to navigate invite friends page", e.getMessage());
		}
	}
	
	@When("^I invite the friends through gmail$")
	public static void inviteFriendsThrooughMail() throws Throwable {
		try {
			
			
			Library.getElement("btn_invitefriend").click();
			Library.getElement("btn_trainingshare_gmail").click();
			StepDefs.enterText("txt_gmail_recipient", "Sai.p@rockinterview.in","");
			Library.getElement("btn_gmail_send").click();
			
			
			Thread.sleep(2000);
			Reports.pass("Successfully user sent mail");
			
			
		} catch (Exception e) {
			
			Reports.fail("Failed to invite the friends", e.getMessage());
		}
	}
	
	@When("^I select the bank details button from hamburger menu$")
	public static void bankButton() throws Throwable {
		try {
			Library.getElement("btn_Menu").click();		
			Thread.sleep(2000);
			Library.click("clk_bankdetailstab","");
//			Library.mobileClick("clk_bankdetailstab", "Banks Details", "");
//			Library.getElement("clk_bankdetailstab").click();
			
			Reports.pass("Successfully user navigated 'Bank Details' page");
						
			Thread.sleep(2000);
			
		} catch (Exception e) {
			
			Reports.fail("Failed to navigate 'Bank Details' page", e.getMessage());
		}
	}
	
	@When("^I fill the bank details$")
	public static void FillBankDetails() throws Throwable {
		try {
			Library.getElement("clk_BankName").click();				
			Library.enterText("txt_Enteryourbankdetails", "State Bank Of India","");
			Library.getElement("btn_bank_name_check").click();				
			Library.enterText("txt_Bank_AccNumber", "6146666676","");
			Library.enterText("txt_Bank_IFSCCode", "SBI123345Of7","");
			Library.enterText("txt_Bank_BranchName", "Bangalore","");
			Library.getElement("txt_Bank_Submit").click();				
			
			Reports.pass("Successfully user filled 'Bank Details' ");
			
			Thread.sleep(2000);
			
		} catch (Exception e) {
			
			Reports.fail("Failed to fill 'Bank Details' page", e.getMessage());
		}
	}
	
	@When("^I update the bank details$")
	public static void UpdateTheBankDetails() throws Throwable {
	try {
	Library.getElement("clk_BankName").click();
	Library.enterText("txt_Enteryourbankdetails", "State Bank Of India","");
	Library.getElement("btn_bank_name_check").click();
	Library.enterText("txt_Bank_AccNumber", "6231466666767","");
	Library.enterText("txt_Bank_IFSCCode", "SBI123345Of7","");
	Library.enterText("txt_Bank_BranchName", "Mysore","");
	Library.getElement("txt_Bank_Submit").click();

	Reports.pass("Successfully user updated 'Bank Details' ");

	Thread.sleep(2000);

	} catch (Exception e) {

	Reports.fail("Failed to update the 'Bank Details' page", e.getMessage());
	}
	}
	
	@When("^I select the membership menu$")
	public static void membershipMenu() throws Throwable {
		try {
			Library.getElement("btn_Menu").click();	
			Thread.sleep(2000);
			Library.click("btn_menu_membership","");
//			Library.Click("btn_menu_membership", "Membership", ""\);

			Reports.pass("Successfully user navigated 'Membership' page");
						
			Thread.sleep(2000);
			
		} catch (Exception e) {
			
			Reports.fail("Failed to navigate 'Membership' page", e.getMessage());
		}
	}
	

	@When("^I verify the interviews count when free interview is (.*)$")
	public static void membershipPlan(String interviewavailable) throws Throwable {
		try {
			
			String intcount = "";
			if(interviewavailable.equalsIgnoreCase("available")) {
				
				Thread.sleep(2000);
			Library.validateText("txt_membership_interviews_4", "4", "");
			intcount=Library.getElement("txt_membership_interviews_4").getText();
			
			}else if(interviewavailable.equalsIgnoreCase("availed")) {
				Thread.sleep(2000);
				Library.validateText("txt_membership_interviews_3", "3", "");
				intcount=Library.getElement("txt_membership_interviews_3").getText();
								
				
			}
							
			
			Reports.pass("Interviews count displayed as : "+intcount);
			
			Thread.sleep(2000);
			
		} catch (Exception e) {
			
			Reports.fail("Interviews count not displayed", e.getMessage());
		}
	}
	
	@When("^I join the Groupchat")
	public static void joingroup() throws Throwable {

		try {
			Library.click("clk_Chaticon","");
			Library.click("clk_Search","");
			Library.click("clk_Manual","");
			Library.click("clk_Jnn","");
//			Library.validateText("txt_JoinGroup", "Are you sure you want to join in this group?", "Are you sure you want to join in this group?");
			Library.click("clk_CAN","");
			Library.click("clk_Jnn","");
			Library.click("clk_JOIN","");
			Library.validateText("txt_Connected", "StaticInt joined this group", "StaticInt joined this group");
			Reports.pass("Joined groupchat successfully");
			
		} catch (Exception e) {
			Reports.fail("Failed to join the Groupchat", "");
		}
	}
		@When("^I search with skill in Groupchat page")
		public static void searchwithskillingroupchat() throws Throwable {

			try {
				Library.click("clk_Chaticon","");
				Library.click("clk_Search","");
				Library.click("clk_Manual","");
				Library.validateText("txt_ManualTesting", "Manual Testing", "Manual Testing");
				Reports.pass("User should able search with skill successfully ");
				
			} catch (Exception e) {
				Reports.fail("Failed to search the Groupchat", "");
			}
			
	}

		@When("^Employer send link to (.*) user")
		public static void employerChatlink(String type) throws Throwable {
			try {
				try {
					Library.click("clk_Findprofiles_Chat_icon", "");
					Library.enterText("txt_Findprofiles_chat_enter", "www.rockinterview.in " + type + " user", "");
					Library.click("clk_Findprofiles_chat_send", "");
					Library.getElement("txt_popup_chat_upgrade").getText();
					Library.getElement("btn_chat_upgradeyes").click();
					PostAJobFunctionality.planpopupscreen();
					Library.click("btn_Block_Yes", "");
					Library.enterText("txt_Findprofiles_chat_enter", "www.rockinterview.in " + type + " user", "");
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
		
		
		
		@When("^I left the Groupchat")
		public static void leftthegroupchat() throws Throwable {

			try {
				Library.click("clk_Chaticon","");
				Library.click("clk_Viewchat","");
//				Library.validateText("txt_JoinGroup", "Are you sure you want to join in this group?", "Are you sure you want to join in this group?");
//				Library.click("clk_JOIN","");
//				Library.click("clk_moreicon","");
				Library.click("clk_group_icon_color","");
				Library.click("clk_Leavegroup","");
				Library.click("clk_Leavegroup_yes","");
				Reports.pass("User should able leave the groupchat");
				
			} catch (Exception e) {
				Reports.fail("Failed to leave the Groupchat", "");
			}
			}
		
		
		@When("^I validate the user left in Adminchat")
		public static void userleftthegroupchat() throws Throwable {

			try {
				Library.click("btn_admin_chat", "");
				Library.click("clk_Groups_Admin", "");
				Library.click("clk_Groups_tab", "");
				Library.validateText("txt_Adminuserleft", "StaticInt left", "StaticInt left");
				Reports.pass("User should able validate the user left text ");
			} catch (Exception e) {
				Reports.fail("Failed to validate the text in the Groupchat", "");
			}
			}

		@When("^Admin send link to mobile user")
		public static void adminsendlink() throws IOException {
			try {
				Library.click("btn_admin_chat", "");
				Library.click("clk_Groups_Admin", "");
				Library.click("clk_Groups_tab", "");
				Library.enterText("txt_Type", "www.rockinterview.in", "");
				Library.click("clk_Sendbutton", "");
				Library.click("clk_Findprofiles_chat_link","");
//				Library.validateText("txt_PAJ_Homepage", "", "");
				Thread.sleep(2000);
				Reports.pass("Successfully admin sent link to mobile user");

			}

			catch (Exception e) {

				Reports.fail("Unable to send link", e.getMessage());
			}
		}
		
		@When("^app user send link in chat")
		public static void usersendlink() throws Throwable {
			try {
				Library.click("clk_Chaticon","");
				Library.click("clk_Employer","");
				Library.click("btn_App_EmployerchatTab","");
				Library.enterText("txt_App_Admin_Textbox", "www.rockinterview.in", "");
				Library.click("btn_Employer_Enter","");
				Library.click("btn_Employer_link","");
				Library.validateText("txt_PAJ_Empdetails", "", "");
				Library.click("btn_inappbrowser_close","");
				Library.click("btn_App_Admin_BackArrow","");
				Library.click("clk_AdminChat","");
				Library.enterText("clk_Textarea", "www.rockinterview.in", "");
				Library.click("clk_MsgSendbtn","");
				Library.click("btn_Employer_link","");
				Library.validateText("txt_PAJ_Empdetails", "", "");
				Library.click("btn_inappbrowser_close","");
				Library.click("btn_App_Admin_BackArrow","");
				Library.click("clk_Groups","");
			    Library.click("clk_Viewchat","");
				Library.enterText("clk_Textarea", "www.rockinterview.in", "");
				Library.click("clk_Sendmesssagebtn","");
				Library.click("btn_Employer_link","");
				Library.validateText("txt_PAJ_Empdetails", "", "");
				Library.click("btn_inappbrowser_close","");
				Library.click("btn_Group_arrowbutton","");
				Library.click("btn_menu","");
				Library.click("btn_Mentors","");
				Library.click("btn_Mentor_Chat","");
				Library.enterText("clk_Mentor_Textarea", "www.rockinterview.in", "");
				Library.click("btn_Mentor_send","");
				Library.click("btn_Employer_link","");
				Library.validateText("txt_PAJ_Empdetails", "", "");
				Library.click("btn_inappbrowser_close","");
				Library.click("btn_Group_arrowbutton","");
				Reports.pass("User should able send the link in groupchat");
				
			} catch (Exception e) {
				Reports.fail("Failed to send link in the Groupchat", "");
			}
			}
		
		@When("^Employer user send link to mobile user")
		public static void employerChatlink() throws IOException {
			try {
				Library.click("clk_Findprofiles_Chat_icon", "");
				Library.enterText("txt_Findprofiles_chat_enter", "www.rockinterview.in", "");
				Library.click("clk_Findprofiles_chat_send", "");
				Library.click("clk_Findprofiles_chat_link", "");
//				Library.validateText("txt_PAJ_Homepage", "", "");
				Reports.pass("Successfully employer sent link to mobile user");

			}

			catch (Exception e) {

				Reports.fail("Unable to send link", e.getMessage());
			}
		}
		
		@When("^Admin should able to upload the video and play the video")
		public static void Adminuploadvideo() throws IOException {
			try {
				Library.click("btn_Menu", "");
				Library.click("btn_VideoResume_Menu", "");
				Library.click("btn_VideoResume_Plus", "");
				Library.validateText("txt_Videogalary", "Gallery", "Gallery");
				Library.click("btn_VideoResume_Camera", "");
				Library.click("btn_VideoResume_Shutter", "");
				Thread.sleep(4000);
				Library.click("btn_VideoResume_Shutter", "");
				Library.click("btn_VideoResume_Tickmark", "");
				Library.enterText("txt_Video_Name", "Automation", "");
				Library.click("btn_VideoResume_SAVE", "");
				Thread.sleep(20000);
				Library.click("btn_video_play", "");
				Reports.pass("Successfully user should able to upload and play the video");

			}

			catch (Exception e) {

				Reports.fail("Unable to uplaod the video", e.getMessage());
			}
		}
		
		
       @When("^I select the dashboard menu$")
		public static void dashboardMenu() throws Throwable {
			try {
				Library.getElement("btn_Menu").click();				
				Library.mobileClick("btn_Dashboardmenu", "Dashboard", "");

				Reports.pass("Successfully user navigated 'Dashboard' page");
							
				Thread.sleep(2000);
				
			} catch (Exception e) {
				
				Reports.fail("Failed to navigate 'Dashboard' page", e.getMessage());
			}
		}
		
		@When("^I select the setup interview menu$")
		public static void setUpInterviewMenu() throws Throwable {
			try {
				
				Library.getElement("btn_Menu").click();				
				Library.mobileClick("clk_SetupInterview", "Setup Interview", "");
				
				Reports.pass("Successfully user navigated 'Setup Interview' page");
				
				Thread.sleep(2000);
				
			} catch (Exception e) {
				
				Reports.fail("Failed to navigate 'Setup Interview' page", e.getMessage());
			}
		}
		
		@When("^I select the interviews menu$")
		public static void interviewsMenu() throws Throwable {
			try {
				Library.getElement("btn_Menu").click();				
				Library.mobileClick("btn_interviews_menu", "Interviews", "");
				
				Reports.pass("Successfully user navigated 'Interviews' page");
				
				Thread.sleep(2000);
				
			} catch (Exception e) {
				
				Reports.fail("Failed to navigate 'Interviews' page", e.getMessage());
			}
		}
		
		@When("^I select the video resume menu$")
		public static void videoResumeMenu() throws Throwable {
			try {
				Library.getElement("btn_Menu").click();				
				Library.mobileClick("clk_VideoResume", "Video Resume", "");
				
				Reports.pass("Successfully user navigated 'Video Resume' page");
				
				Thread.sleep(2000);
				
			} catch (Exception e) {
				
				Reports.fail("Failed to navigate 'Video Resume' page", e.getMessage());
			}
		}
		
		@When("^I select the rock hiring id menu$")
		public static void rockHiringMenu() throws Throwable {
			try {
				Library.getElement("btn_Menu").click();				
				Library.mobileClick("btn_menu_RockHiringID", "Rock Hiring ID", "");
				
				Reports.pass("Successfully user navigated 'Rock Hiring ID' page");
				
				Thread.sleep(2000);
				
			} catch (Exception e) {
				
				Reports.fail("Failed to navigate 'Rock Hiring ID' page", e.getMessage());
			}
		}
		
		@When("^I select the trainings menu$")
		public static void trainingsMenu() throws Throwable {
			try {
				Library.getElement("btn_Menu").click();				
				Library.mobileClick("clk_Trainings", "Trainings", "");
				
				Reports.pass("Successfully user navigated 'Trainings' page");
				
				Thread.sleep(2000);
				
			} catch (Exception e) {
				
				Reports.fail("Failed to navigate 'Trainings' page", e.getMessage());
			}
		}
		
		@When("^I select the create training menu$")
		public static void createTrainingMenu() throws Throwable {
			try {
				Library.getElement("btn_Menu").click();				
				Library.mobileClick("clk_CreateTraining", "Create Training", "");
				
				Reports.pass("Successfully user navigated 'Create Training' page");
				
				Thread.sleep(2000);
				
			} catch (Exception e) {
				
				Reports.fail("Failed to navigate 'Create Training' page", e.getMessage());
			}
		}
		
		@When("^I select the become a mentor menu$")
		public static void becomeAMentorMenu() throws Throwable {
			try {
				Library.getElement("btn_Menu").click();				
				Library.mobileClick("clk_BecomeMentor", "Become a Mentor", "");
				
				Reports.pass("Successfully user navigated 'Become a Mentor' page");
				
				Thread.sleep(2000);
				
			} catch (Exception e) {
				
				Reports.fail("Failed to navigate 'Become a Mentor' page", e.getMessage());
			}
		}
		
		@When("^I select the settings menu$")
		public static void settingsMenu() throws Throwable {
			try {
				Library.getElement("btn_Menu").click();				
				Library.mobileClick("clk_Settings", "Settings", "");
				
				Reports.pass("Successfully user navigated 'Settings' page");
				
				Thread.sleep(2000);
				
			} catch (Exception e) {
				
				Reports.fail("Failed to navigate 'Settings' page", e.getMessage());
			}
		}
		
		@When("^I select the FAQ menu$")
		public static void faqMenu() throws Throwable {
			try {
				Library.getElement("btn_Menu").click();				
				Library.mobileClick("clk_FAQ", "FAQ", "");
				
				Reports.pass("Successfully user navigated 'FAQ' page");
				
				Thread.sleep(2000);
				
			} catch (Exception e) {
				
				Reports.fail("Failed to navigate 'FAQ' page", e.getMessage());
			}
		}
		
		@When("^I select the mentors menu$")
		public static void mentorsMenu() throws Throwable {
			try {
				Library.getElement("btn_Menu").click();				
				Library.mobileClick("clk_Mentors", "Mentors", "");
				
				Reports.pass("Successfully user navigated 'Mentors' page");
				
				Thread.sleep(2000);
				
			} catch (Exception e) {
				
				Reports.fail("Failed to navigate 'Mentors' page", e.getMessage());
			}
		}
		
		@When("^I select the chat button from mentor menu$")
		public static void chatButtonFromMentor() throws Throwable {
			try {
				
				Library.mobileClick("btn_mentor_chat", "Chat", "");
				
				Reports.pass("Successfully user navigated one to one chat list page");
				
				Thread.sleep(2000);
				
			} catch (Exception e) {
				
				Reports.fail("Failed to navigate one to one chat list page", e.getMessage());
			}
		}
		
		@When("^I select the certificates menu$")
		public static void certificatesMenu() throws Throwable {
			try {
				Library.getElement("btn_Menu").click();				
				Library.mobileClick("clk_Certificates", "Certificates", "");
				
				Library.validateText("clk_Certificates", "Certificates", "");
				
				Reports.pass("Successfully user navigated 'Certificates' page");
				
				Thread.sleep(2000);
				
			} catch (Exception e) {
				
				Reports.fail("Failed to navigate 'Certificates' page", e.getMessage());
			}
		}

	@When("^I upload a Certificate for (.*)$")
		public static void UploadCertificate(String usertype) throws Exception {
			try {
				Thread.sleep(1000);
				Library.click("clk_admin_Certificates", "");
				// Library.click("clk_Name_Certificates_Admin", "");
				Thread.sleep(2000);
				Library.enterText("clk_Name_Certificates_Admin", AppData.getProperty("static"+usertype+"number"), "");
				Library.click("clk_Search_admin", "");
				Library.click("clk_Users_Certificates_admin", "");
				Library.click("select_user_admin", "");
				Library.click("clk_JobTitle_admin", "");
				Library.enterText("clk_JobTitle_admin", "Test Engineer", "");
				// Library.click("txt_calender" , "" );
				Library.enterText("txt_calender_admin", "12-11-2020", "");
				Library.click("clk_Yrs_Certificates_admin", "");
				Library.click("sel_yrs_Exp_admin", "");
				Library.click("clk_Months_Certificates_admin", "");
				Library.click("select_Months_Exp_admin", "");
				Library.click("clk_Submit_Certificates_admin", "");
				Thread.sleep(1000);
				Library.click("btn_Int_popup_close", "");
				Reports.pass("Certificate submitted to " + AppData.getProperty("static"+usertype+"number"));

			} catch (Exception e) {
				Reports.fail("Failed to generate certificate", "");
			}

		}
		@Then("^I verify the admin sent certificate from webapp$")
		public static void verifyAdminSentCerticateFromWebapp() throws Throwable {
			try {
				
				Thread.sleep(1000);
				Library.click("clk_Certificates_Web", "");
				Library.validateText("txt_certificate_title_webapp", "Test Engineer", "");
				
				Reports.pass("Admin created certificates presented in webapp");

			} catch (Exception e) {
				Reports.fail("Certificates not displaying in webapp", e.getMessage());
			}
		}

	@When("^I verify the job title length from admin certificate for (.*)$")
		public static void verifyCertificateJobTitleCharcters(String usertype) throws Exception {
			try {
				Thread.sleep(1000);
				Library.click("clk_admin_Certificates", "");
				// Library.click("clk_Name_Certificates_Admin", "");
				Thread.sleep(2000);
				Library.enterText("clk_Name_Certificates_Admin", AppData.getProperty("static"+usertype+"number"), "");
				Library.click("clk_Search_admin", "");
				Library.click("clk_Users_Certificates_admin", "");
				Library.click("select_user_admin", "");
				Library.click("clk_JobTitle_admin", "");
				Library.enterText("clk_JobTitle_admin", "Test Engineer Engineer", "");
				
				String JobTitle_Length=Library.getElement("txt_jobTitle_length").getText();
				String[] splited = JobTitle_Length.split("\\s+");
			    System.out.println(splited[1]);
			    
			    String JobTitleValue=Library.getElement("clk_JobTitle_admin").getAttribute("value");
				
			    int val=JobTitleValue.length();
			    System.out.println(val);
			    
			    int jobTitleval=Integer.parseInt(splited[1]);
			    
			    if(jobTitleval==val)
			    	Reports.pass("Entered "+ val +" characters presented at job title field");
			    else
			    	Reports.fail("Entered "+ val +" characters not presented at job title field", null);
			    	
			} catch (Exception e) {
				Reports.fail("Failed to verify the job title length", "");
			}
			
		}
		
		@When("^I check the (.*) users count$")
		public static void statusofUsersFromNewNoti(String status) throws Exception {
			try {
				Thread.sleep(1000);
				Library.click("btn_newNotifications_usertype", "");
				Library.click("select_user_admin", "");
				Thread.sleep(1000);
				Library.click("btn_newNotifications_devicestatus", "");
			
				if(status.equalsIgnoreCase("installed")) {
					Library.click("select_user_admin", "");
					
				}else if(status.equalsIgnoreCase("un installed")) {
					Library.click("btn_newNotifications_uninstalleddevicestatus", "");
					
				}
				
				Library.click("login", "");
				Library.click("clk_REAdmin_PostAJob_Approval_Popup_yes", "");
				Thread.sleep(2000);
				
				String userscount=Library.getElement("txt_newNotifi_Userscount").getText();
				Reports.pass(status+" devices count displayed as : "+userscount);

			} catch (Exception e) {
				Reports.fail("Failed to generate certificate", "");
			}

		}
	@When("^I select the group chat from admin")
		public static void navigateAdminGrpChat() throws IOException {
			try {

				Thread.sleep(1000);
				Library.click("btn_admin_chat", "");
				Thread.sleep(1000);
				Library.click("clk_Groups_Admin", "");
				Reports.pass("Successfully admin navigated group chat page");

			}

			catch (Exception e) {
	 
				Reports.fail("Failed to navigate group chat page", e.getMessage());
			}
		}

	  @When("^I send message to (.*)")
		public static void Sendmessagefromchat(String chatUser) throws IOException {
			try {
				
				Thread.sleep(1000);
				Library.enterText("txt_EnterMobileNumber", "Hi 😀", "");
				Library.click("btn_chat_sendbutton", "");
				Thread.sleep(2000);
				
				Reports.pass("Successfully user sent message to "+chatUser);
				
			}
			
			catch (Exception e) {
				
				Reports.fail("Failed to send messaga", e.getMessage());
			}
		}

		@When("^I download the certificates (.*) times$")
		public static void downloadCertificates(String certDownloadTimes) throws Throwable {
			try {
				Library.getElement("btn_cert_download").click();				
				
				if(certDownloadTimes.equalsIgnoreCase("multiple")) {
					for(int i=1;i<=5;i++) {
						
						Library.getElement("btn_cert_download").click();				
						
					}
					
				}
				
				Reports.pass("Successfully user downloaded 'Certificates' "+certDownloadTimes);
				
				Thread.sleep(2000);
				
			} catch (Exception e) {
				
				Reports.fail("Failed to download 'Certificates'"+certDownloadTimes, e.getMessage());
			}
		}
		
		@When("^I verify the Employer scedule interview details$")
		public static void Employersceduleinterview() throws Throwable {
			try {
				
				Library.click("btn_Menu", "");
				Library.click("btn_Interviews", "");
				Library.validateText("txt_emptyRibon", "empty_ribbon", "empty_ribbon");
				Reports.pass("Successfully user should able to view the employer details");

				
			}
			
			catch (Exception e) {
				
				Reports.fail("Unable to view the interview details", e.getMessage());
			}
		}
		
		@When("^I verify the chat blink in all pages$")
		public static void chatblinkinallpages() throws Throwable {
			try {
				Library.click("btn_Menu", "");
				Library.click("clk_SetupInterview", "");
				Library.validateText("txt_chatblink", "", "");
				Library.click("btn_Menu", "");
				Library.click("clk_Interviews", "");
				Library.validateText("txt_chatblink", "", "");
				Library.click("btn_Menu", "");
				Library.click("clk_Membership", "");
				Library.validateText("txt_chatblink", "", "");
				Library.click("btn_Menu", "");
				Library.click("clk_VideoResume", "");
				Library.validateText("txt_chatblink", "", "");
				Library.click("btn_Menu", "");
				Library.click("btn_menu_RockHiringID", "");
				Library.validateText("txt_chatblink", "", "");
				Library.click("btn_Menu", "");
				Library.click("clk_Certificates", "");
				Library.validateText("txt_chatblink", "", "");
				Library.click("btn_Menu", "");
				Library.click("clk_Jobs", "");
				Library.validateText("txt_chatblink", "", "");
				Library.click("btn_Menu", "");
				Library.click("clk_Trainings", "");
				Library.validateText("txt_chatblink", "", "");
				Library.click("btn_Menu", "");
				Library.click("clk_Mentors", "");
				Library.validateText("txt_chatblink", "", "");
				Library.click("btn_Menu", "");
				Library.click("clk_BecomeMentor", "");
				Library.validateText("txt_chatblink", "", "");
				Library.click("btn_Menu", "");
				Library.click("clk_Settings", "");
				Library.validateText("txt_chatblink", "", "");
				Library.click("btn_Menu", "");
				Library.click("clk_FAQ", "");
				Library.validateText("txt_chatblink", "", "");
				Library.click("btn_Menu", "");
				Library.click("clk_InviteFriend ", "");
				Library.validateText("txt_chatblink", "", "");
				Library.click("btn_Menu", "");
				Library.click("clk_VideoImage ", "");
				Library.validateText("txt_chatblink", "", "");
				Library.click("btn_Menu", "");
				Library.click("clk_editimage  ", "");
				Library.validateText("txt_chatblink", "", "");
				Reports.pass("user should able to view chat blink");

				
			}
			
			catch (Exception e) {
				
				Reports.fail("Unable to view the chat blinks", e.getMessage());
			}
		}
		
		@When("^I send messages to other users$")
		public static void messagesendotherusers() throws Throwable {
			try {
				Library.click("clk_Chaticon","");
			    Library.click("clk_Viewchat","");
				Library.enterText("clk_Textarea", "rockinterview.in", "");
				Library.click("clk_Sendmesssagebtn","");
				Thread.sleep(2000);
				Reports.pass("user should able to send message to other users");

				
			}
			
			catch (Exception e) {
				
				Reports.fail("Unable to send message to other users", e.getMessage());
			}
		}
		
		@When("^I upload the details in reskilling page$")
		public static void uploadthedetails() throws Throwable {
			try {
				Library.click("clk_UserProfileDropdown", "");
				Library.click("btn_Reskilling", "");
				Library.click("clk_UploadaProfile", "");
				Library.enterText("txt_Rename", "StaticInt", ",");
				Library.click("clk_SkillsRE", "");
				Library.enterText("clk_SkillsRE", "Hadoop", ",");
				Library.click("clk_Haddop_RE ", "");
//				Library.getElement("txt_scheduleInterview_skill").sendKeys("Hadoop");
//				Library.click("clk_Skills", "");
				Library.enterText("txt_Mobilenumber", "8095283666", ",");
				Library.enterText("txt_uploadprofile_Email", "Kethineni2020@gmail.com", ",");
				Library.enterText("txt_CurrentExpertise", "Manual Testing", ",");
				Library.enterText("txt_Interests", "Selenium", ",");
				Library.click("clk_Upload", "");
				Reports.pass("Successfully upload the profile");
				
			} catch (Exception e) {
				Reports.fail("Failed to upload the profile", "");
			}
			}
		
		@When("^I download the resume for employer scedule interview$")
		public static void downloademployerresume() throws Throwable {
			try {
				Library.click("btn_Menu", "");
				Library.click("btn_Interviews", "");
				Library.click("clk_Resume", "");
//				Library.click("clk_Download", "");
				Reports.pass("Successfully downloaded the resume");
				
			} catch (Exception e) {
				Reports.fail("Failed to download the resume", "");
			}
			}
		
		@When("^I cancel the employer scedule interview$")
		public static void canceltheemployersceduleinterview() throws Throwable {
			try {
				Library.click("btn_Menu", "");
				Library.click("btn_Interviews", "");
				Library.click("clk_CANCEL", "");
				Library.click("clk_YES", "");
				Library.validateText("clk_Cancelled", "Cancelled", "Cancelled");
				Reports.pass("Successfully downloaded the resume");
				
			} catch (Exception e) {
				Reports.fail("Failed to download the resume", "");
			}
			}
		
		
		@When("^I Re scheduleee the interview$")
		public static void Reskillingsceduletheinterview() throws Throwable {
			try {
				Library.click ("clk_ScheduleIntervieww", "");
//				Library.getElement("btn_ScheduleInterviewanassement").click();
//				Library.getElement("txt_scheduleInterview_skill").sendKeys("Hadoop");
//				Library.getElement("Drpdwn_HP_Findprofiles_Skills").click();
				Library.getElement("btn_FP_scheduleInterview_date").click();
				Library.getElement("btn_SE_FP_Date_NextMonth").click();
				Library.getElement("clk_Findprofiles_SI_CalenderDate").click();
				Library.getElement("btn_FP_SI_Date_set").click();
				Library.click ("bn_ScheduleInterview", "");
//				Library.click ("btn_ScheduleInterview_confirm", "");
				Thread.sleep(3000);
				Access.Emppayment();
				
				
				Reports.pass("Successfully scheduled interview ");
				
			}
			
			catch (Exception e) {
				
				Reports.fail("Unable to schedule interview", e.getMessage());
			}
		}
		
		@When("^I submit the Jobseekar feedback$")
		public static void submitthejobseekarfeedback() throws Throwable {
			try {
				Library.click("btn_Menu", "");
				Library.click("btn_Interviews", "");
				Library.click("btn_Feedback", "");
				Library.validateText("txt_Analytical", "", "");
				Library.validateText("txt_Domain", "", "");
				Library.validateText("txt_Technical", "", "");
				Library.validateText("txt_Communication", "", "");
				Library.validateText("txt_Attitude", "", "");
				Library.validateText("txt_Corejava", "Core Java", "Core Java");
				Library.validateText("txt_eFeedback", "Testingautomation", "Testingautomation");
				Library.validateText("txt_Aimproment", "automationtesting", "automationtesting");
				Thread.sleep(2000);
				Library.click("btn_YourFeedback", "");
				Library.click("btn_Ratings ", "");
				Library.enterText("txt_enterFeedback", "automationtesting", ",");
				Library.click("clk_Submit", "");
				Reports.pass("Successfully submit and verify the feedback");
				
			} catch (Exception e) {
				Reports.fail("Failed to submit and verify the feedback", "");
			}
			}
		
		
		
		@When("^I download the single certificate multiple times$")
		public static void singlecertificatemultipletimes() throws Throwable {
			try {
				Library.getElement("btn_cert_download").click();
				Library.getElement("btn_cert_download").click();
				Library.getElement("btn_cert_download").click();
				Reports.pass("Successfully downloded the certificate multipletimes ");
				
			}
			
			catch (Exception e) {
				
				Reports.fail("Unable to download the certificate", e.getMessage());
			}
		}

        @When("^I verify the interviews count for standardplan$")
		public static void membershipplaninterviewcount() throws Throwable {
			try {
               
				
				Library.validateText("txt_membership_interviews_4", "4", "");
			    Library.getElement("txt_membership_interviews_4").getText();
				Library.validateText("txt_membership_days_2", "2", "");
				Library.getElement("txt_membership_days_2").getText();
				

				Reports.pass("user verify the 'interviewcount' ");
			}
				
        catch (Exception e) {
				
				Reports.fail("Failed to verfiy the 'interviewcount'", e.getMessage());
			}
		}
		
        @When("^I verify the interviews count for premiumplan$")
		public static void premiummembershipplaninterviewcount() throws Throwable {
			try {
               
				
				Library.validateText("txt_premiumplan_6", "10", "");
			    Library.getElement("txt_premiumplan_6").getText();
				Library.validateText("txt_premembership_days_8", "8", "");
				Library.getElement("txt_premembership_days_8").getText();

				Reports.pass("user verify the 'interviewcount' ");
			}
				
        catch (Exception e) {
				
				Reports.fail("Failed to verfiy the 'interviewcount'", e.getMessage());
			}
		}
		
        @When("^I verify training filters from training list page$")
		public static void trainingsfiltersintraininglistpage() throws Throwable {
			try {
               
				Training.Createtrainingfrominterviewer();
				Library.getElement("btn_Menu").click();
				Library.getElement("clk_Trainings").click();
				Library.getElement("filter_all").click();
				Library.getElement("clk_created").click();
				Library.getElement("btn_Setupint_Intlevel_ok").click();
				Library.validateText("txt_created_training", "", "");
//				schedule.logout();
				StepDefs.riAdmin();
				RIadmin.adminCreateTraining();
				
				StepDefs.launchApp("");
				
				Library.getElement("btn_Menu").click();
				Library.getElement("clk_Trainings").click();
				Library.getElement("filter_all").click();
				Library.getElement("clk_Assigned").click();
				Library.getElement("btn_Setupint_Intlevel_ok").click();
				Library.validateText("txt_created_training", "", "");
//				Library.getElement("filter_Assigned").click();
//				schedule.logout();
				
				SetupInterview.Sharetoonetomanytraining();
				schedule.logout();
				StepDefs.riAdmin();
				
				RIadmin.Approvetheinterviewertraining();
				
				StepDefs.launchApp("");
				Loggedin.mobilelogin("JS");
				Training.Inttrainingregistrtion();
				schedule.logout();
				StepDefs.riAdmin();
				RIadmin.Inprogressthetraining();
				RIadmin.Completethetraining();
				
				StepDefs.launchApp("");
				Loggedin.mobilelogin("INT");
				Library.getElement("btn_Menu").click();
				Library.getElement("clk_Trainings").click();
				Library.getElement("filter_all").click();
				Library.getElement("clk_Completed").click();
				Library.getElement("btn_Setupint_Intlevel_ok").click();
				Library.validateText("txt_created_training", "", "");
			    
				
				Reports.pass("user should able to view the filter values");
			}
				
        catch (Exception e) {
				
				Reports.fail("Failed to view the 'filtervalues'", e.getMessage());
			}
		}
        
        @When("^I Shared the one to one training$")
		public static void Sharetoonetoonetraining() throws Throwable {
			try {
				Training.Createtrainingfrominterviewer();
				Library.getElement("btn_Menu").click();
				Library.getElement("clk_Trainings").click();
				Library.click("btn_sharetojs", "");
				Library.click("clk_jobseekar", "");
				Library.click("clk_Sub", "");
				
				Library.validateText("txt_sharedtraining", "Training shared successfully", "Training shared successfully");
				
				Reports.pass("user should able to share the one to one training");
			}
				
        catch (Exception e) {
				
				Reports.fail("Failed to share the one to one training ", e.getMessage());
			}
		}
        
        @When("^I Shared the one to many training$")
		public static void Sharetoonetomanytraining() throws Throwable {
			try {
				Training.Createtrainingfrominterviewer();
				Library.getElement("btn_Menu").click();
				Library.getElement("clk_Trainings").click();
				Library.click("btn_training_shareToAll", "");
				Library.click("btn_training_share_ok", "");
				
				Reports.pass("user should able to share the one to many training");
			}
				
        catch (Exception e) {
				
				Reports.fail("Failed to share the one to many training ", e.getMessage());
			}
		}
        
        @When("^I verify the register users and training status$")
		public static void Registerusersandtrainingstatus() throws Throwable {
			try {
				
				StepDefs.riAdmin();
				RIadmin.Approvetheinterviewertraining();
				StepDefs.launchApp("");
				Loggedin.mobilelogin("JS");
				Training.Inttrainingregistrtion();
				schedule.logout();
				Thread.sleep(2000);
				StepDefs.launchApp("");
				Loggedin.mobilelogin("INT");
				Library.getElement("btn_Menu").click();
				Library.getElement("clk_Trainings").click();
				Library.click("btn_trainingSuggested_arrow ", "");
				Library.click("btn_registerusers", "");
				Library.validateText("txt_Registered", "Registered", "Registered");
				
				StepDefs.riAdmin();
				RIadmin.Inprogressthetraining();
				StepDefs.launchApp("");
				Library.getElement("btn_Menu").click();
				Library.getElement("clk_Trainings").click();
				Library.click("btn_trainingSuggested_arrow ", "");
				Library.validateText("txt_Inprogress", "Inprogress", "Inprogress");
				
				StepDefs.riAdmin();
				RIadmin.Completethetraining();
				
				StepDefs.launchApp("");
				Library.getElement("btn_Menu").click();
				Library.getElement("clk_Trainings").click();
				Library.click("btn_trainingSuggested_arrow ", "");
				Library.validateText("txt_Completed", "Completed", "Completed");
				
				Reports.pass("user should able to share the one to many training");
			}
				
        catch (Exception e) {
				
				Reports.fail("Failed to share the one to many training ", e.getMessage());
			}
		}
        
        @When("^I verify the toast message for admin shared training$")
		public static void Toastmessageforadminsharetraining() throws Throwable {
			try {
				
				RIadmin.adminCreateTraining();
				StepDefs.launchApp("");
				Library.getElement("btn_Menu").click();
				Library.getElement("clk_Trainings").click();
				Library.getElement("filter_all").click();
				Library.getElement("clk_Assigned").click();
				Library.click("btn_training_shareToAll", "You can share should display");
//				Library.validateText("txt_Admintraining", "int can not share", "Int cant share");
				
				
				Reports.pass("user should not able to share the admin training");
			}
				
        catch (Exception e) {
				
				Reports.fail("Failed to share view the toast message ", e.getMessage());
			}
		}
        
        @When("^I create the multiple trainings from app")
    	public static void Createthemultipletrainings() throws Throwable {
    		try {

    			Thread.sleep(1000);
    			for (int i = 1; i <= 2; i++) {

    				Thread.sleep(1000);

    		SetupInterview.Sharetoonetomanytraining();
    		
    				
    			}

    			Thread.sleep(1000);
    			Reports.pass("Successfully user created multiple trainings");

    		}

    		catch (Exception e) {

    			Reports.fail("Failed to create multiple trainings", e.getMessage());
    		}
    	}
        
        @When("mentor should block and unblock the user in mentor chat$")
		public static void blockandUnblockfuctionality() throws Throwable {
			try {
				
				Library.click("btn_menu","");
				Library.click("btn_Mentors","");
				Library.click("btn_Mentor_Chat","");
				Library.enterText("clk_Mentor_Textarea", "Hi", "");
				Library.click("btn_Mentor_send","");
				Library.click("btn_Mentor_block","");
				Library.click("btn_Mentor_block_Yes","");
				Library.validateText("txt_SessionBlock", "Your chat session has ended", "Your chat session has ended");
				Library.click("clk_Mentor_Footer","");
				Library.click("btn_Mentor_Unblock","");
				Library.click("btn_Mentor_Unblock_Yes","");
				Library.validateText("txt_SessionUnblock", "You have unblocked the user", "You have unblocked the user");
				Library.click("clk_Mentor_Textarea","Hello");
				Library.click("btn_Mentor_send","");
				
				
				Reports.pass("mentor should able to block and unblock the user");
			}
				
        catch (Exception e) {
				
				Reports.fail("Failed to block and unblock the user for mentor chat ", e.getMessage());
			}
		}
        
        @When("I validate the reskilling details in app profile page$")
		public static void validatethereskillingdetails() throws Throwable {
			try {
				
				Library.getElement("btn_menu").click();
				Library.getElement("clk_editimage").click();
				Library.validateText("txt_pp_Name", "StaticInt", "StaticInt");
				Library.validateText("txt_pp_Email", "Kethineni2020@gmail.com", "Kethineni2020@gmail.com");
				Library.validateText("txt_pp_skill", "Hadoop", "Hadoop");
				
			Reports.pass("user successfully validated details in app pofile page");
			}
				
        catch (Exception e) {
				
				Reports.fail("Failed to validated details in app pofile page", e.getMessage());
			}
		}
        
        @When("I verify the register details in reskilling page$")
		public static void reskillingregistrationtrainingdetails() throws Throwable {
			try {
				
				Library.click("clk_UserProfileDropdown", "");
				Library.click("btn_Reskilling", "");
				Library.click("btn_Reskilling_plusbutton", "");
				Library.scrollToBottom();
				Library.validateText("txt_reskilling_trainingtext", "Registered", "Registered");
				
				
			Reports.pass("user successfully validated details in reskillingpage");
			}
				
        catch (Exception e) {
				
				Reports.fail("Failed to validated details in reskilling page", e.getMessage());
			}
		}
        
        @When("I verify the App details in webapp$")
		public static void appdetailsinwebapp() throws Throwable {
			try {
				Thread.sleep(2000);
				Library.actionPerform("btn_usermenu", "");
				Library.click("btn_myprofile", "");
				Library.validateText("txt_webapp_profilename", "StaticInt", "StaticInt");
				Library.validateText("txt_webapp_profileskill", "Core Java", "Core Java");
				Library.validateText("txt_webapp_profileexeperience", "2", "2");
				Library.validateText("txt_webapp_profileexeperiencemnth", "2", "2");
			Reports.pass("user successfully validated details in profilepage");
			}
				
        catch (Exception e) {
				
				Reports.fail("Failed to validated details in profilepage", e.getMessage());
			}
		}
        
        @When("I verify the job applied text in webapp$")
		public static void jobappliedtextinwebapp() throws Throwable {
			try {
				Thread.sleep(2000);
		    Library.validateText("txt_webapp_jobappliedtext", "Applied", "Applied");
			Reports.pass("user successfully validated job applied text in jobs page");
			}
				
        catch (Exception e) {
				
				Reports.fail("Failed to validated job applied text in jobs page", e.getMessage());
			}
		}
        
        @When("I verify the interview details in Admin$")
		public static void interviewdetailsinadmin() throws Throwable {
			try {
		    Library.getElement("btn_Interviewss").click();
		    Library.validateText("txt_Admin_Scedule_Alaram", "alaram", "alaram");
		    Library.validateText("txt_Admin_Scedule_technology", "Core Java", "Core Java");
		    Library.getElement("clk_Admin_Scedule_technology_Interviewtype").click();
		    Library.validateText("txt_Admin_Scedule_interviewlevel", "Basic", "Basic");
		    Library.validateText("txt_Admin_Scedule_interviewtype", "Free", "Free");
			Reports.pass("user successfully validated interview details in Admin interviews page");
			}
				
        catch (Exception e) {
				
				Reports.fail("Failed to validated interview details in Admin interviews page", e.getMessage());
			}
		}
        
        @When("I verify the short feedback in Admin$")
		public static void shortfeedbackinadmin() throws Throwable {
			try {
		    
			Thread.sleep(1000);
			Library.getElement("btn_Interviewss_Feedback").click();
			Library.click("btn_Interviewss_Feedback_downloadreport", "");
			Reports.pass("user successfully download the report from Admin interviews page");
			}
				
        catch (Exception e) {
				
				Reports.fail("Failed to download the report from Admin interviews page", e.getMessage());
			}
		}
        
        
}





