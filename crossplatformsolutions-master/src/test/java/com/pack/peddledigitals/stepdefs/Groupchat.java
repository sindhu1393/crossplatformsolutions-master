package com.pack.peddledigitals.stepdefs;

import java.io.IOException;

import org.openqa.selenium.WebElement;

import com.pack.peddledigitals.libraries.Library;
import com.pack.peddledigitals.utils.Reports;

import cucumber.api.java.en.When;


@SuppressWarnings("unused")
public class Groupchat{
	
	@When("^I Create the Group")
public static void interview() throws IOException {
		
		try {
		
			Library.enterText("txt_RIAdmin_Username", "admin1@rockinterview.com", " ");
			Library.enterText("txt_RIAdmin_Password", "admin123@ri", " ");
			Library.click("btn_RIAdmin_SignIn","");
			Library.click("btn_userchat","");
			Library.click("btn_group","");
			Library.click("btn_plusbutton","");
			Library.click("btn_newgroup","");
			Library.enterText("clk_grouname", "Automation Group", " ");
			Library.enterText("clk_groupdesc", "This is for Automation testing purpose", " ");
			Library.click("btn_addint","");
			Library.enterText("clk_mobilenumberint", "8095283666", " ");
			Library.click("clk_search","");
			Library.click("clk_selectprofile","");
			Library.click("clk_addintprofile","");
			Library.click("btn_addjs","");
		    Library.enterText("clk_mobilenumberjs", "7995858559", " ");
			Library.click("btn_jssearch","");
			Library.click("clk_selectjsprofile","");
		    Library.click("clk_addjsprofile","");
		    Library.click("clk_skills","");
		    Library.click("clk_advancejava","");
		    Library.click("clk_grouname","");
		    Library.click("clk_creategroup","");
			Reports.pass("Admin Created Group Successfully");
		
			}
       catch (Exception e) {
    	   Reports.fail("Admin Unable to create Group", e.getMessage());
		    }
	}
	
	@When("^I Reply from Groups tab")
	public static void interview1() throws IOException {
			
			try {
				Library.click("btn_chaticon","");
				Library.validateText("txt_chatpage", "Chat","");
				Library.validateText("txt_groups", "Groups","");
				Library.click("btn_group","");
				Library.enterText("txt_entermsg", "reply from user", " ");
				Library.validateText("txt_chatreply", "reply from user","");
				Library.enterText("clk_entermsg", "From Admin", " ");
				}
	       catch (Exception e) {
	    	   Reports.fail("user Unble to reply to Admin from Groups tab", e.getMessage());
			    }
		}
	
	@When("^User navigates to member chat page")
	public static void memberchatnavigation() throws IOException {
			
			try {
				Library.click("btn_chaticon","");
				Library.click("clk_Groups","");
				Library.click("clk_Member","");
				Library.click("clk_Employer","");
				Library.click("clk_Member","");
				Reports.pass("User successfully navigated to member chat page");
				}
	       catch (Exception e) {
	    	   Reports.fail("user Unble to navigate member chat page", e.getMessage());
			    }
		}
	
	@When("^User navigates to onetoone chat details page")
	public static void navigatestoonetoonechatdetailspage() throws IOException {
			
			try {
				Library.click("btn_chaticon","");
				Library.click("clk_Viewchat","");
				Library.click("clk_group_icon_color","");
				Library.click("clk_chatlist_chaticon","");
				Library.validateText("txt_chatdetailspage", "","");
				Reports.pass("User successfully navigated to onetoone chatdetails page");
				}
	       catch (Exception e) {
	    	   Reports.fail("user Unble to navigate onetoone chatdetails page", e.getMessage());
			    }
		}
	
	@When("^User send request/msg/links to other user from group chat list page")
	public static void sendrequesttoanotheruser() throws IOException {
			
			try {
				Library.click("btn_chaticon","");
				Library.click("clk_Viewchat","");
				Library.click("clk_group_icon_color","");
				Library.click("clk_chatlist_chaticon","");
				Library.enterText("clk_Mentor_Textarea", "Hi 😀", "");
				Library.enterText("clk_Mentor_Textarea", "www.rockinterview.in", "");
				Reports.pass("User successfully sent request to other user from chat details page");
				}
	       catch (Exception e) {
	    	   Reports.fail("user Unble to send request to other user from chat details page", e.getMessage());
			    }
		}
	
	@When("^I verify the request/accept/block/unblock and from member chat details page")
	public static void requesttextvalidation() throws IOException {
			
			try {
				Library.click("btn_chaticon","");
				Library.click("clk_Member","");
				Library.click("btn_Member_Chat","");
				Library.validateText("txt_memberchat_Requesttext", "","");
				Library.validateText("txt_memberchat_Rejecttext", "","");
				Library.click("btn_memberchat_Request_Yes","");
				Library.enterText("clk_Mentor_Textarea", "Hi 😀", "");
				Library.click("btn_Employer_link","");
				Library.click("btn_inappbrowser_close","");
				Library.click("btn_Mentor_block","");
				Library.click("btn_Mentor_block_Yes","");
				Library.validateText("txt_SessionBlock", "Your chat session has ended","");
				Library.click("btn_Mentor_Unblock","");
				Library.click("btn_Mentor_Unblock_Yes","");
				Library.validateText("txt_SessionUnblock", "You have unblocked the user","");
				Library.click("btn_Member_backbutton","");
				Library.validateText("txt_memchatlist", "memberchatlist","");
				Reports.pass("User successfully validated Request/bloc/unblock/link and sent message");
				}
	       catch (Exception e) {
	    	   Reports.fail("user Unble to validated Request/bloc/unblock/link and sent message", e.getMessage());
			    }
		}
	
	@When("^I edit the Int skill in edit profile")
	public static void editintskillineditprofile() throws IOException {
			
			try {
				Library.click("btn_Menu", "");
				Library.click("clk_editimage", "");
				Library.getElement("clk_Technologies").click();
				Library.enterText("txt_training_search", "qatest", "");
				Library.click("rad_skill_qatest", "");
				Library.click("btn_training_skill_confirm", "");
				Library.getElement("clk_Save").click();
				Thread.sleep(3000);
				Reports.pass("user select the technology successfully");
				}
	       catch (Exception e) {
	    	   Reports.fail("user Unble to select the technology", e.getMessage());
			    }
		}
	
	@When("^I search with technology and send request")
	public static void searchtechnologyandsendrequest() throws IOException {
			
			try {
				Library.click("btn_Menu", "");
				Library.click("clk_Mentors", "");
				Library.click("txt_mentor_skill_enter", "");
				Thread.sleep(1000);
				Library.enterText("txt_mentor_skill_enter", "qatest", "");
				Library.click("btn_mentor_skill_select", "");
				Library.click("btn_Mentor_Chat","");
				Library.enterText("clk_Mentor_Textarea", "Hi 😀", "");
				Reports.pass("User entered skill as : qatest");

			
				}
	       catch (Exception e) {
	    	   Reports.fail("user Unble to select the technology and send request", e.getMessage());
			    }
		}
	
	@When("^I verify the chat icon in group user details page")
	public static void verifythechaticoningroupuserdetails() throws IOException {
			
			try {
				Library.click("btn_chaticon","");
				Library.click("clk_Viewchat","");
				Library.click("clk_group_icon_color","");
				Library.click("clk_Group_avatar","");
//				Library.validateText("txt_groupchat_userdetails", "chat","chat");
				Thread.sleep(1000);
				Library.click("txt_chat_button","");
				Library.validateText("txt_chatdetailspage", "","");
				Reports.pass("User should view chat button and view chat details page");

			
				}
	       catch (Exception e) {
	    	   Reports.fail("user Unble to view chat button and view chat details page", e.getMessage());
			    }
		}
	}
        

