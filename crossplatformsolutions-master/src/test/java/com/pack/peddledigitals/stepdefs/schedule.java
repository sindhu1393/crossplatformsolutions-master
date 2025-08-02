package com.pack.peddledigitals.stepdefs;

import java.io.IOException;

import org.openqa.selenium.WebElement;

import com.pack.peddledigitals.libraries.Library;
import com.pack.peddledigitals.utils.AppData;
import com.pack.peddledigitals.utils.Reports;
import com.sun.tools.javac.util.List;


import cucumber.api.java.en.When;

public class schedule {

	public static void frompopup() throws IOException {

		try {
			String freevspaid = Library.getElement("txt_FreevsPaidPopup").getText();

			if (freevspaid.contains("Free Vs Paid")) {
				Library.getElement("btn_popup_Paid").click();
				Reports.pass("user scheduling paid interview from popup");
			}
		} catch (Exception e) {
			Reports.pass("user scheduling paid interview without popup");
		}
	}
	public static void Webfrompopup() throws IOException {

		try {
			String freevspaid = Library.getElement("btn_webfreepopup").getText();

			if (freevspaid.contains(" Duration of Interview")) {
				Library.getElement("btn_webintpaid").click();
				Reports.pass("user scheduling paid interview from popup");
			}
		} catch (Exception e) {
			Reports.pass("user scheduling paid interview without popup");
		}
	}
	
	@When("^I schedule the interview$")
	public static void REScheduleInterview() throws Throwable {
		try {
			
			Library.getElement("btn_GU_scheduleInterview").click();
			Library.getElement("btn_GU_scheduleInterview_ys").click();
			
			Access.reSignin();
			Thread.sleep(1000);
			Library.getElement("btn_FP_ScheduleInterview").click();
			Library.getElement("txt_scheduleInterview_skill").sendKeys("Hadoop");
			Library.getElement("Drpdwn_HP_Findprofiles_Skills").click();
			Library.getElement("btn_FP_scheduleInterview_date").click();
			Library.getElement("btn_SE_Date_NextMonth").click();
			Library.getElement("clk_Findprofile_SI_CalenderDate").click();
			Library.getElement("btn_FP_SI_Date_set").click();
			Library.getElement("btn_ScheduleInt").click();
			Library.getElement("btn_ScheduleInterview_confirm").click();
			Thread.sleep(1000);
			
			Reports.pass("Successfully scheduled interview ");
			
		}
		
		catch (Exception e) {
			
			Reports.fail("Unable to schedule interview", e.getMessage());
		}
	}
	
	@When("^I schedulee the interview$")
	public static void REScheduleInterview1() throws Throwable {
		try {
			
//			Library.getElement("btn_GU_scheduleInterview").click();
//			Library.getElement("btn_GU_scheduleInterview_yes").click();
//			
//			Access.reSignin();
//			Thread.sleep(1000);
			Library.getElement("btn_FP_ScheduleInterview").click();
			Library.getElement("txt_scheduleInterview_skill").sendKeys("Hadoop");
			Library.getElement("Drpdwn_HP_Findprofiles_Skills").click();
			Library.getElement("btn_FP_scheduleInterview_date").click();
			Library.getElement("btn_SE_FP_Date_NextMonth").click();
			Library.getElement("clk_Findprofiles_SI_CalenderDate").click();
			Library.getElement("btn_FP_SI_Date_set").click();
			Library.click ("bn_ScheduleInterview", "");
//			Library.getElement("btn_ScheduleInterview").click();
			Library.click ("btn_ScheduleInterview_confirm", "");
//			Library.getElement("btn_ScheduleInterview_confirm").click();
			Thread.sleep(1000);
			
			Reports.pass("Successfully scheduled interview ");
			
		}
		
		catch (Exception e) {
			
			Reports.fail("Unable to schedule interview", e.getMessage());
		}
	}
	@When("^I Logout from RI Application$")
	public static void logout() throws Throwable {
		
		try {
			Thread.sleep(1000);
			
			Library.click("btn_Menu", "");
//			Library.scrollToBottom();
			Library.mobileClick("btn_menu_logout", "logout", "");
//			Library.click("btn_menu_logout", "");
			Library.click ("btn_Loggedout", "");
			Reports.pass("user logged out Successfully");
		} 
		catch (Exception e3) {
		Reports.fail("User Unable to Loggedout", "");
	}
}
	
	@When("^I give feedback to interviewer$")
	public static void Feedback(String Interview) throws IOException {
	try {
		Library.click("btn_menu", "");
		Library.click("btn_Interviews","");
		Library.validateText("txt_JsInterview_Completed","completed" , "");
		Library.click("btn_JsInterview_Feedback", "");
		Library.click("btn_JsInterview_YourFeedback", "");
		Library.click("btn_JsInterview_YourFeedback_Ratings1", "");
		Library.click("btn_JsInterview_YourFeedback_Ratings2", "");
		Library.click("btn_JsInterview_YourFeedback_Ratings3", "");
		Library.click("btn_JsInterview_YourFeedback_Ratings4", "");
		Library.click("btn_JsInterview_YourFeedback_Ratings5", "");
		Library.getElement("clk_JsInterview_TextFeedback").sendKeys("Testing");
		Library.click("btn_JsInterview_Submit", "");
		Reports.pass("JS should submitted feedback to Interviewer from Intevriews page");
	}
	catch  (Exception e3){
		Reports.fail("Js failed to sumbit Feedback to Interviwer ", "");
	  }
    }
	
	
	@When("^I validate JS feedback$")
    public static void IntViewJsGivenFeedback()throws IOException {
	try {
	Library.click("btn_Menu", "");
	Library.click("btn_Interviews", "");
	Library.validateText("txt_JsInterview_Completed","completed" , "");
	Library.click("btn_JsInterview_Feedback", "");
	Library.validateText("txt_JsReport_Feedback", "Testing", "");
	Reports.pass("Int able to view JS/INT2 submited feedback in Assigned(mentor) tab ");
	}
	catch  (Exception e3){
		Reports.fail("Int unable to view JS/INT2 submited feedback in Assigned(mentor) tab ", "");
	  }
    }
	
	@When("^I count Interviews in premium plan with free interview")
	public void Interviewswithfreeinterview() throws Throwable {
		try {
			Library.validateText("txt_Membrshp_Pre_freeIntereviewAvailble", "7", "");
			Reports.pass("7 interview should display when free interview available in premium plan");
			}
			catch (Exception e) {
				Reports.fail("interviews count is not displaying correctly", "");
			}
		}

	@When("^I count Interviews in premium plan without free interview")
	public void Interviewswithoutfreeinterview() throws Throwable {
			try {
				Library.validateText("txt_Membrshp_Pre_freeIntereviewAvailled", "6", "");
				Reports.pass("6 interviews should display in premium plan when free interview availed");
			}
			catch (Exception e) {
				Reports.fail("interviews count is not displaying correctly", "");
				
			}
			
		}
	@When("^I verify the hint text from feedback page")
	public void Hinttextfeedback() throws Throwable {
		try {
			Library.click("btn_Menu", "");
			Library.click("btn_interviews_menu", "");
			Library.click("clk_Feedback_btn","");
			Library.click("clk_Audiobutton","");
			Library.validateText("txt_Hinttext","" , "");
			Reports.pass("JS should view the hint text from feedback page");
		}
		catch  (Exception e3){
			Reports.fail("Js failed to view the hint text from feedback page ", "");
	}
}

	@When("^I delete the (.*) number from admin user list$")
	public static void deleteTheUserFromAdminUsersList(String userNum) throws Throwable {
		try {
			String num = null;
			
			if(userNum.equalsIgnoreCase("JS")) {
				num=AppData.getProperty("staticJSnumber");
				
				Library.getElement("js_search","").sendKeys(AppData.getProperty("staticJSnumber"));
				
			}else if(userNum.equalsIgnoreCase("INT")) {
				num=AppData.getProperty("staticINTnumber");
				Library.getElement("js_search","").sendKeys(AppData.getProperty("staticINTnumber"));
				
			}
			
			Library.getElement("btn_admin_search","").click();
			Thread.sleep(3000);
			
			Library.getElement("btn_admin_deleteicon_user","").click();
			Library.getElement("clk_REAdmin_PostAJob_Approval_Popup_yes","").click();
			Library.validateText("txt_userdeleted_toast", "User is deleted successfully.", "");
			Library.click("btn_clear", "");
			
			Reports.pass("Successfully admin deleted number as : "+num);
			
			
			Thread.sleep(2000);
			
		} catch (Exception e) {
			
			Reports.fail("Failed to delete the "+userNum+" number from admin user list", e.getMessage());
		}
	}

@When("^I select the users menu from admin$")
	public static void userMenuFromAdmin() throws Throwable {
		try {
			
			Library.getElement("btn_admin_users").click();
			
			Reports.pass("Successfully admin navigated users list page");
			
			Thread.sleep(2000);
			
		} catch (Exception e) {
			
			Reports.fail("Failed to navigate user list page", e.getMessage());
		}
	}

@When("^I search profile with Reg start date and Reg end date from admin$")
	public static void searchWithDateFromAdmin() throws Throwable {
		try {
			
//			Library.getElement("txt_admin_UL_RegEnd","").sendKeys("00-00-0000");
//			Library.getElement("txt_admin_UL_RegStart","").sendKeys("00-00-0000");
//			Thread.sleep(1000);
//			Library.getElement("btn_admin_search","").click();
//			Thread.sleep(5000);
//			
//			Library.VerifyNotPresentObject("txt_admin_UL_Users");
			
			
			String yesterday_date=Library.getDate("dd-MM-yyyy", -1);
			String date=Library.getDate();
			
//			System.out.println(yesterday_date);
//			System.out.println(date);
			
			Library.getElement("txt_admin_UL_RegEnd","").sendKeys(date);
			Library.getElement("txt_admin_UL_RegStart","").sendKeys(yesterday_date);
			Thread.sleep(1000);
			Library.getElement("btn_admin_search","").click();
			
			StepDefs.VerifyObjectPresent("txt_admin_UL_Users");
			
			Reports.pass("Users list displayed ");
			
			
			Thread.sleep(1000);
			
		} catch (Exception e) {
			
			Reports.fail("Users list is not displaying", e.getMessage());
		}
	}

  @When("^I select the interviews menu from admin$")
	public static void interviewsMenuFromAdmin() throws Throwable {
		try {
			
			Library.getElement("btn_Interviewss").click();
			
			Reports.pass("Successfully admin navigated interviews list page");
			
			Thread.sleep(2000);
			
		} catch (Exception e) {
			
			Reports.fail("Failed to navigate interviews list page", e.getMessage());
		}
	}

@When("^I select the trainings menu from admin$")
	public static void trainingsMenuFromAdmin() throws Throwable {
		try {
			
			Library.getElement("btn_RIAdmin_Training").click();
			
			Reports.pass("Successfully admin navigated trainings list page");
			
			Thread.sleep(2000);
			
		} catch (Exception e) {
			
			Reports.fail("Failed to navigate trainings list page", e.getMessage());
		}
	}

@When("^I select the bank menu from admin$")
	public static void bankMenuFromAdmin() throws Throwable {
		try {
			
			
			Library.getElement("btn_admin_banks","").click();
			
			Reports.pass("Successfully admin navigated banks page");
			
			
			Thread.sleep(2000);
			
		} catch (Exception e) {
			
			Reports.fail("Failed to navigate banks page", e.getMessage());
		}
	}

@When("^I select the technologies menu from admin$")
	public static void technologiesMenuFromAdmin() throws Throwable {
		try {
			
			
			Library.getElement("btn_technologies","").click();
			
			Reports.pass("Successfully admin navigated technologies page");
			
			
			Thread.sleep(2000);
			
		} catch (Exception e) {
			
			Reports.fail("Failed to navigate technologies page", e.getMessage());
		}
	}

@When("^I select the interviewlevels menu from admin$")
	public static void interviewLevelsMenuFromAdmin() throws Throwable {
		try {
			
			
			Library.getElement("btn_admin_interviewLevels","").click();
			
			Reports.pass("Successfully admin navigated interviewlevels page");
			
			
			Thread.sleep(2000);
			
		} catch (Exception e) {
			
			Reports.fail("Failed to navigate interviewlevels page", e.getMessage());
		}
	}

@When("^I select the ratings menu from admin$")
	public static void ratingsMenuFromAdmin() throws Throwable {
		try {
			
			
			Library.getElement("btn_admin_Ratings","").click();
			
			Reports.pass("Successfully admin navigated ratings page");
			
			
			Thread.sleep(2000);
			
		} catch (Exception e) {
			
			Reports.fail("Failed to navigate ratings page", e.getMessage());
		}
	}

@When("^I select the Job Description Templates menu from admin$")
	public static void JobDescpTempMenuFromAdmin() throws Throwable {
		try {
			
			
			Library.getElement("btn_admin_JobDescpTemp","").click();
			
			Reports.pass("Successfully admin navigated Job Description Templates page");
			
			
			Thread.sleep(2000);
			
		} catch (Exception e) {
			
			Reports.fail("Failed to navigate Job Description Templates page", e.getMessage());
		}
	}
@When("^I select the chat menu from admin$")
	public static void chatMenuFromAdmin() throws Throwable {
		try {
			
			
			Library.getElement("btn_admin_chat","").click();
			
			Reports.pass("Successfully admin navigated chat page");
			
			
			Thread.sleep(2000);
			
		} catch (Exception e) {
			
			Reports.fail("Failed to navigate chat page", e.getMessage());
		}
	}



@When("^I select the new notifications tab from admin$")
	public static void newNotificationsPage() throws Exception {
		try {
			Thread.sleep(1000);
			Library.click("btn_newNotifications", "");

			Thread.sleep(2000);

			Reports.pass("User navigated new notifications page");

		} catch (Exception e) {
			Reports.fail("Failed to navigate new notifications page", "");
		}

	}


	@When("^I edit the admin created group")
	public static void editTheAdminCreatedGrp() throws IOException {
		try {
			Library.click("clk_Groups_Admin", "");
			Library.click("btn_grp_chat_threedots", "");
			Library.click("btn_grp_chat_editgrp", "");
			
//			String date="24-03-2021";
//			Library.formatDate(date, "dd-MM-yyyy || HH:mm:ss");
			Thread.sleep(1000);
//			Library.getAlphaNumaricUsername();
			
			String chatGrpName=Library.getAlphaNumaricUsername();
			Library.enterText("txt_admin_grp_edit_name", chatGrpName, "");
//			Library.click("clk_Findprofiles_chat_send", "");
			
			Thread.sleep(1000);
			Library.click("txt_profilesave", "");
			Thread.sleep(2000);

			Reports.pass("Admin updated Chat group name as : "+chatGrpName);

		}

		catch (Exception e) {

			Reports.fail("Failed to update chat group name", e.getMessage());
		}
	}

@When("^I send the message to users from admin")
	public static void sendMessageToUsers() throws IOException {
		try {
			Thread.sleep(1000);
			
			String chatMsg=Library.randomString(6);
			Library.enterText("txt_Type", chatMsg , "");
			Thread.sleep(1000);
			Library.click("clk_Sendbutton", "");
			Thread.sleep(500);
			Reports.pass("Admin send message as : "+chatMsg);

		}

		catch (Exception e) {
 
			Reports.fail("Failed sending messages to users", e.getMessage());
		}
}


@When("^I search the (.*) profile with number from admin chat$")
	public static void profileSearchWithNumFromChatAdmin(String usertype) throws Throwable {
		try {

			String num = null;

			if (usertype.equalsIgnoreCase("JS")) {
				num = AppData.getProperty("staticJSnumber");

				Library.getElement("txt_RIAdmin_Search").sendKeys(AppData.getProperty("staticJSnumber"));

			} else if (usertype.equalsIgnoreCase("INT")) {
				num = AppData.getProperty("staticINTnumber");
				Library.getElement("txt_RIAdmin_Search").sendKeys(AppData.getProperty("staticINTnumber"));

			}

			Library.getElement("btn_admin_chat_userlist").click();


			Thread.sleep(2000);
			Reports.pass("Searched profile displayed in user tab");

		} catch (Exception e) {

			Reports.fail("Searched profiles is not displaying", e.getMessage());
		}
	}

    

@When("^I verify the chat badge icon from admin")
	public static void verifyChatBadgeIconFromAdmin() throws IOException {
		try {

			Thread.sleep(3000);
//			StepDefs.VerifyObjectExist("icon_admin_chat_read", "");
			StepDefs.VerifyObjectPresent("icon_admin_chat_read");
			Thread.sleep(1000);
			Reports.pass("Chat badge icon displayed");

		}

		catch (Exception e) {

			Reports.fail("Chat badge icon is not displaying", e.getMessage());
		}
	}



@When("^I delete the chat group from admin")
	public static void adminDeletedChatGrp() throws IOException {
		try {

			Thread.sleep(1000);
			Library.click("btn_admin_chat", "");
			Thread.sleep(1000);
			Library.click("clk_Groups_Admin", "");

			StepDefs.jsclickOnObject("btn_grp_chat_threedots", "", "");
			StepDefs.jsclickOnObject("btn_chat_groupdelete", "", "");

			StepDefs.jsclickOnObject("btn_chat_groupdlete_yes", "", "");

			Thread.sleep(2000);

			Reports.pass("Successfully admin deleted group chat ");

		}

		catch (Exception e) {

			Reports.fail("Failed to delete the group chat in admin", e.getMessage());
		}
	}

    @When("^I verify the file size toast message")
	public static void verifyFileSize() throws IOException {
		try {

			Thread.sleep(10000);
//			properties.load(new FileReader(
//					System.getProperty("7656055891_QA_Rasool_Resume.pdf") + "/RE_WebApp/src/test/resources/7656055891_QA_Rasool_Resume.pdf"));
			Library.getElement("btn_admin_chat_fileuploadbtn").sendKeys("C:\\Users\\Naveenkant\\Downloads\\DT20217589284_Application (8).pdf");
//			
//			String file = System.getProperty("user.dir") + "/src/test/resources/7656055891_QA_Rasool_Resume.pdf";
//			Library.getElement("btn_admin_chat_fileuploadbtn").sendKeys(file);
			//			Library.validate("", "", "");
			Thread.sleep(10000);
			Reports.pass("Successfully admin sent message to mobile user");

		}

		catch (Exception e) {

			Reports.fail("Unable to send message", e.getMessage());
		}
	}

    static String chat_text_msg=null;
    @When("^I message to (.*)")
    public static void Adminsendmsgfromchat(String chatUser) throws IOException {
    try {

    Thread.sleep(1000);
    chat_text_msg=Library.getAlphaNumaricUsername();
    Library.enterText("txt_EnterMobileNumber", chat_text_msg+" 😀", "");
    Library.click("btn_App_Admin_Enter", "");
    Thread.sleep(2000);

    Reports.pass("Successfully user sent message to "+chatUser);

    }

    catch (Exception e) {

    Reports.fail("Failed to send message", e.getMessage());
    }
    }
    
    @When("^I select the chat icon button from mobile")
    public static void selectTheChatIonButton() throws IOException {
    try {

    Thread.sleep(1000);
//    Library.click("clk_Chaticon", "");
    Library.getElement("clk_Chaticon","").click();
    Library.getElement("clk_Employer","").click();
    Library.getElement("clk_AdminChat","").click();
    Thread.sleep(500);
    Reports.pass("Successfully user navigated chat page");

    }

    catch (Exception e) {

    Reports.fail("Failed to navigate chat page", e.getMessage());
    }
    }
   
    @When("^I select the certificates menu from admin$")
    public static void certificatesMenuFromAdmin() throws Throwable {
    try {


    Library.getElement("clk_admin_Certificates","").click();

    Reports.pass("Successfully admin navigated certificates page");


    Thread.sleep(2000);

    } catch (Exception e) {

    Reports.fail("Failed to navigate certificates page", e.getMessage());
    }
    }
    
    @When("^I download the (.*) resume from admin user list$")
    public static void downloadTheUserResumeFromAdminUsersList(String userNum) throws Throwable {
    try {
    String num = null;

    if(userNum.equalsIgnoreCase("JS")) {
    num=AppData.getProperty("staticJSnumber");

    Library.getElement("js_search","").sendKeys(AppData.getProperty("staticJSnumber"));

    }else if(userNum.equalsIgnoreCase("INT")) {
    num=AppData.getProperty("staticINTnumber");
    Library.getElement("js_search","").sendKeys(AppData.getProperty("staticINTnumber"));

    }

    Library.getElement("btn_admin_search","").click();
    Thread.sleep(3000);

    Library.getElement("btn_admin_downloadResume","").click();


    Reports.pass("Successfully admin downloaded "+userNum+" resume ");


    Thread.sleep(2000);

    } catch (Exception e) {

    Reports.fail("Failed to download the "+userNum+" resume from admin user list", e.getMessage());
    }
    }
    
}
