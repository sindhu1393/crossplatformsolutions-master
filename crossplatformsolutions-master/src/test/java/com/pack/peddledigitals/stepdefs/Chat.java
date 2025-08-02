package com.pack.peddledigitals.stepdefs;

import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.pack.peddledigitals.libraries.Library;
import com.pack.peddledigitals.utils.AppData;
import com.pack.peddledigitals.utils.Reports;
//import com.sun.tools.javac.util.List;

import cucumber.api.java.en.Then;
import cucumber.api.java.en.When;

public class Chat {
	
	/*
	 * 
	 * EMPLOYER AND MOBILE USER CHAT 
	 * 
	 */
	
	@When("^Employer message to mobile user")
	public static void employerChat() throws IOException {
		try {
			Thread.sleep(1000);
			Library.click("clk_Findprofiles_Chat_icon", "");
			Library.enterText("txt_Findprofiles_chat_enter", "Hi mobile user", "");
			Library.click("clk_Findprofiles_chat_send", "");
			Library.click("clk_Findprofiles_chat_close", "");
			
			Reports.pass("Successfully employer sent message to mobile user");

		}

		catch (Exception e) {

			Reports.fail("Unable to send message", e.getMessage());
		}
	}
	
	/*
	 * 
	 * ADMIN GROUP CHAT
	 *  
	 * 					GROUP CRETAED BY ADMIN
	 * 
	 */
	
	static String chatgroupname="";
	private static String chat_text_msg;
	@When("^I create the admin chat group")
	public static void adminGroupChat() throws IOException {
		try {
			Thread.sleep(1000);
			Library.click("btn_admin_chat", "");
			Thread.sleep(1000);
			Library.click("clk_Groups_Admin", "");
			Library.click("btn_chat_PlusIcon", "");

			Library.getElement("btn_chat_newGroup").click();

			LocalDateTime myDateObj = LocalDateTime.now();
			DateTimeFormatter myFormatObj = DateTimeFormatter.ofPattern("dd-MMM-yyyy || HH:mm");
			String formattedDate = myDateObj.format(myFormatObj);

			chatgroupname = "Automation Testing || " + formattedDate;

			Library.getElement("txt_Chat_GroupName").sendKeys(chatgroupname);
			Library.getElement("txt_Admin_Training_description").sendKeys("Automation Testing Group");

			StepDefs.jsclickOnObject("txt_RIAdmin_Technology_Chat", "", "");
			StepDefs.jsclickOnObject("btn_RIAdmin_Skill", "", "");
			StepDefs.jsclickOnObject("txt_Chat_GroupName", "", "");
			StepDefs.jsclickOnObject("btn_Chat_INT_Add", "", "");
			Library.getElement("txt_chat_searchName").sendKeys(AppData.getProperty("staticINTnumber"));
			Library.getElement("btn_search_username").click();
			Library.getElement("btn_select_username").click();
			Library.getElement("btn_chat_user_add").click();
			Reports.pass("Successfully entered Interviewer number as : " + AppData.getProperty("staticINTnumber"));
			
			
			StepDefs.jsclickOnObject("btn_Chat_JS_Add", "", "");
			Library.getElement("txt_chat_searchName").sendKeys(AppData.getProperty("staticJSnumber"));
			Library.getElement("btn_search_username").click();
			Library.getElement("btn_select_username").click();
			Library.getElement("btn_chat_user_add").click();
			Reports.pass("Successfully entered JobSeeker number as : " + AppData.getProperty("staticJSnumber"));
			
//			Library.getElement("btn_Group_create").click();
			StepDefs.jsclickOnObject("btn_Group_create", "", "");
			Thread.sleep(2000);
			Reports.pass("Successfully created admin group as : " + chatgroupname);

		}

		catch (Exception e) {

			Reports.fail("Unable to create admin group", e.getMessage());
		}
	}
	
	
	/*
	 * 
	 * ADMIN SEND MESSAGES TO MOBILE USER
	 * 
	 */
	
	@When("^Admin send message to mobile user")
	public static void adminChattoMobileUser() throws IOException {
		try {
			
			Library.enterText("txt_Type", "Hey , This is automation team generated message !!!", "");
			Library.click("clk_Sendbutton", "");
			Thread.sleep(2000);
			Reports.pass("Successfully admin sent message to mobile user");

		}

		catch (Exception e) {

			Reports.fail("Unable to send message", e.getMessage());
		}
	}
	
	/*
	 * 
	 * ADMIN DELETED SENT MESSAGES 
	 * 
	 */
	@When("^I delete the admin message")
	public static void deleteAdminMessage() throws IOException {
		try {
			
			StepDefs.jsclickOnObject("btn_RIAdmin_chat_msg_drpdwn", "", "");
			StepDefs.jsclickOnObject("bnt_RIAdmin_chat_msg_delete", "", "");
			StepDefs.jsclickOnObject("clk_REAdmin_PostAJob_Approval_Popup_yes", "", "");
			Thread.sleep(2000);
			Reports.pass("Successfully deleted admin sent message from admin");
			
		}
		
		catch (Exception e) {
			
			Reports.fail("Unable to delete admin sent message", e.getMessage());
		}
	}
	
	/*
	 * 
	 * VERIFY ADMIN DELETED MESSAGE IN MOBILE APP
	 * 
	 */
	
	@When("^I verify the admin deleted message in mobile")
	public static void verifyAdmindeletedMessageinApp() throws IOException {
		try {

			Library.click("clk_Chaticon", "");
			Thread.sleep(500);
//			Library.click("btn_chatCount_mobile", "");

			String adminchat = "//android.view.View[contains(@text,'" + chatgroupname + "')]";

			Library.waitForElementExist(By.xpath(adminchat), 120).click();

			String deletedMsg = Library.getElement("txt_mobilechat_msg_deleted").getText();
			if (deletedMsg.contains("Message deleted")) {

				Reports.pass("Admin deleted message is displayed");
			}

		}

		catch (Exception e) {

			Reports.fail("Deleted message is not displayed", e.getMessage());
		}
	}

	/*
	 * 
	 * VERIFY CHAT COUNT IN MOBILE APP
	 * 
	 */
	
	@When("^I verify chat count in mobile app")
	public static void verifyMessageCount() throws IOException {
		try {
			
			StepDefs.VerifyObjectPresent("btn_chatCount_mobile");
			Reports.pass("Chat count is displayed");
			
		}
		
		catch (Exception e) {
			
			Reports.fail("Chat count is not displayed", e.getMessage());
		}
	}
	
	/*
	 * 
	 * MOBILE USER SENT MESSAGES TO OTHER USERS
	 * 
	 */
	
	@When("^I send message to other users")
	public static void sendMessageToOtherUsers() throws IOException {
		try {
			
			Library.getElement("txt_Videoname").sendKeys("Hey , This is automation team generated message from Mobile App!!!");
			Library.getElement("btn_chat_sendbutton").click();
			Thread.sleep(1000);
			Reports.pass("Successfully sent message to other users");
			
		}
		
		catch (Exception e) {
			
			Reports.fail("Unable to send message", e.getMessage());
		}
	}
	
	/*
	 * 
	 * ADMIN ADDED NEW USER IN ALREADY CREATED GROUP
	 * 
	 */
	
	@When("^I add new user in created group")
	public static void addNewUser() throws IOException {
		try {

			Thread.sleep(1000);
			Library.click("btn_admin_chat", "");
			Thread.sleep(1000);
			Library.click("clk_Groups_Admin", "");
//			System.out.println(chatgroupname);

			StepDefs.jsclickOnObject("btn_grp_chat_threedots", "", "");
			StepDefs.jsclickOnObject("btn_grp_chat_editgrp", "", "");
			StepDefs.jsclickOnObject("btn_Chat_JS_Add", "", "");
			Library.getElement("txt_chat_searchName").sendKeys("8179386049");
			Library.getElement("btn_search_username").click();
			Library.getElement("btn_select_username").click();
			Library.getElement("btn_chat_user_add").click();
			Library.click("clk_Adduser_Savebutton", "");
			Reports.pass("Successfully entered JobSeeker number as : 8179386049");
			StepDefs.jsclickOnObject("btn_REAdmin_Chat_Save", "", "");
			Thread.sleep(1000);

			Reports.pass("Group details edited successfully");
		}

		catch (Exception e) {

			Reports.fail("Unable to edit grp details", e.getMessage());
		}
	}
	
	@When("^I verify admin added new user message in mobile app")
	public static void verifynewuseradded() throws IOException {
		try {
			Thread.sleep(1000);
			Library.click("clk_Chaticon", "");
			Thread.sleep(500);		
			Library.waitForElementExist(By.xpath("//android.view.View[contains(@text,'" + chatgroupname + "')]"), 120)
					.click();

			String newuseradded = Library.getElement("txt_mobilechat_msg_newUserAdded").getText();
			if (newuseradded.contains("Rock Interview added ")) {

				Reports.pass("User added message displayed as : " + newuseradded);
			}
		}

		catch (Exception e) {

			Reports.fail("Unable to added user", e.getMessage());
		}
	}
	
	@Then("^I verify admin removed user message in mobile app")
	public static void verifyUserRemoved() throws IOException {
		try {
			Thread.sleep(1000);
			Library.click("clk_Chaticon", "");
			Thread.sleep(500);

			
			Library.waitForElementExist(By.xpath("//android.view.View[contains(@text,'" + chatgroupname + "')]"), 120)
					.click();

			String newuseradded = Library.getElement("txt_mobilechat_msg_userRemoved").getText();
			if (newuseradded.contains("Rock Interview removed ")) {

				Reports.pass("User removed message displayed as : " + newuseradded);
			}
		}

		catch (Exception e) {

			Reports.fail("Failed to remove user", e.getMessage());
		}
	}

	@When("^I remove the chat user from group")
	public static void removeChatuserFromAdmin() throws IOException {
		try {

			Thread.sleep(1000);
			Library.click("btn_admin_chat", "");
			Thread.sleep(1000);
			Library.click("clk_Groups_Admin", "");
			Thread.sleep(1000);
			Library.getElement("txt_RIAdmin_Search").sendKeys("Automation");
			Library.click("btn_chat_active_user", "");
			Thread.sleep(1000);
			Library.click("txt_admin_grpname_header", "");

			Thread.sleep(1000);
			StepDefs.jsclickOnObject("btn_sai_user_chat_removemargin", "", "");
			StepDefs.jsclickOnObject("btn_user_remove", "", "");

			StepDefs.jsclickOnObject("btn_chat_groupdlete_yes", "", "");
			Thread.sleep(3000);

			Reports.pass("Admin removed user from admin chat");

		}

		catch (Exception e) {

			Reports.fail("Failed to removeduser from group chat", e.getMessage());
		}
	}
	
	@Then("^I verify the user send message from admin")
	public static void VerifyTheUserSendMsgfromadmin() throws IOException {
		try {
			
			List<WebElement> chat_elements = Library.getElements("txt_admin_chat_msgLeft");
			
			int i =chat_elements.size()-1;
			
			String msg_text=chat_elements.get(i).getText();
			
//			System.out.println(msg_text);
			
		
			if(msg_text.contentEquals(chat_text_msg+" 😀")) {
				
			Reports.pass("User sent message displayed as :"+msg_text);
				
			}

			
			
//			Library.validateText("txt_tech_skill_deleted_toast", chat_text_msg+" 😀", "");
			
			Thread.sleep(2000);
			
			
		}
		
		catch (Exception e) {
			
			Reports.fail("Failed to verify user send message", e.getMessage());
		}
	}
	
	@When("^I create the multiple chat groups from admin chat")
	public static void adminCreateMultipleGrps() throws IOException {
		try {

			Thread.sleep(1000);
			for (int i = 1; i <= 3; i++) {

				Thread.sleep(1000);

				adminGroupChat();

			}

			Thread.sleep(1000);
			Reports.pass("Successfully user created multiple chat groups");

		}

		catch (Exception e) {

			Reports.fail("Failed to create multiple chat groups", e.getMessage());
		}
	}
	
	@Then("^I verify the group last message from admin")
    public static void VerifyTheGrpLastMsgfromadmin() throws IOException {
    try {
    Thread.sleep(1000);
    Library.click("clk_Groups_Admin", "");
    List<WebElement> chat_elements = Library.getElements("txt_admin_chat_msgRight_msgLeft");
    int i =chat_elements.size()-1;
    String msg_text=chat_elements.get(i).getText();
    Thread.sleep(2000);

    Reports.pass("Admin group last message displayed as : "+msg_text);
    }

    catch (Exception e) {

    Reports.fail("Failed to verify group last message", e.getMessage());
    }
    }
}
