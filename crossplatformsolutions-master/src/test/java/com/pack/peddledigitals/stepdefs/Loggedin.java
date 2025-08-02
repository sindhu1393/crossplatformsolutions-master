package com.pack.peddledigitals.stepdefs;


import java.io.IOException;
import java.util.List;

import org.openqa.selenium.WebElement;

import com.pack.peddledigitals.libraries.Library;
import com.pack.peddledigitals.utils.Reports;
import com.pack.peddledigitals.utils.TestDataReader;

import cucumber.api.java.en.Then;
import cucumber.api.java.en.When;
import io.appium.java_client.android.AndroidDriver;

@SuppressWarnings("unused")
public class Loggedin{
	
	@When("^I Logged in with (.*) number$")
	public static void mobilelogin(String user) throws Throwable {

	try {
	if(user.equalsIgnoreCase("JS")) {
	Library.getElement("txt_skip").click();
	Library.getElement("txt_enter").sendKeys("8095283666");
	Library.getElement("btn_next").click();
	StepDefs.enterOTP("890483");
	Reports.pass("JS logged In Successfully");
//	Library.getText("clk_Dashboard");

	            }else if(user.equalsIgnoreCase("INT")){
	           
	Library.getElement("txt_skip").click();
	Library.getElement("txt_enter").sendKeys("7794969383");
	Library.getElement("btn_next").click();
	StepDefs.enterOTP("385621");
	Reports.pass("INT logged In Successfully");
//	Library.getText("clk_Dashboard");

	}

	} catch (Exception e3) {
	Reports.fail("User Unable to Login", "");
	}
	}
	
//     *** Static OTP ***
	
//	@When("^I Enter static OTP as (.*)$")
//	public static void enterOTP(String user ) {
//	try {
//
//	String otp = user;
//	for (int i = 0; i < otp.length(); i++) {
//	if (i != otp.length() - 1) {
//	Library.getElement("txt_EnterOTP" + (i + 1)).sendKeys("" + otp.charAt(i));
//
//	} else {
//	Library.getElement("txt_EnterOTP" + (i + 1)).click();
//	Library.getElement("txt_EnterOTP" + (i + 1)).sendKeys("" + otp.charAt(i));
////	((AndroidDriver) driver).pressKeyCode(16);
//	}
//	}
//
//	Reports.pass("User should able to enter OTP number");
//	} catch (Exception e) {
//
//	// Assert.fail();
//	}
//	}
	
//	*** Profile details saving  *** 
	
	@When("^I have saved the details in profile page$")
	public static void profiledetails() throws Throwable {
		
		try {
			Library.getElement("btn_menu").click();
			Library.getElement("clk_editimage").click();
			Library.enterText("txt_Name", "StaticInt", "");
			Library.enterText("txt_Email_app", "sami.divya96@gmail.com ", "");
			Library.getElement("txt_Years").click();
			Library.getElement("clk_2yrs").click();
			Library.getElement("clk_OK").click();
			Library.getElement("clk_ExpMonths").click();
			Library.getElement("select_2Months").click();
			Library.getElement("clk_OK").click();
			Library.getElement("clk_Technologies").click();
			Library.getElement("select_AdvJava").click();
			Library.getElement("tech_Confirm").click();
			Library.getElement("clk_Freelancing").click();
			Library.getElement("clk_JAP").click();
			Library.getElement("clk_Working").click();
			Library.getElement("clk_Additional Details").click();
			Library.getElement("clk_JobChange").click();
//			Library.getElement("clk_Notice").click();
			Library.getElement("clk_1Month").click();
			Library.getElement("clk_OK").click();
			Library.enterText("txt_CurrentCompany", "RI", "");
			Library.enterText("txt_PreferredCompany", "RE", "");
			Library.getElement("clk_CurrentLocation").click();
			Library.getElement("clk_Bangalore").click();
			Library.getElement("clk_OK ").click();
			Library.getElement("clk_PreferredLocation").click();
			Library.getElement("clk_Chennai").click();
			Library.getElement("clk_OK").click();
			Library.enterText("txt_Designation", "Tester", "");
			Library.getElement("clk_CCTC").click();
			Library.getElement("select_CCTC").click();
			Library.getElement("clk_OK").click();
			Library.getElement("clk_ECTC").click();
			Library.getElement("Select_ECTC").click();
			Library.getElement("clk_OK").click();
			Library.enterText("txt_Qualification", "Btech", "");
			Library.enterText("txt_PreviousCompany", "Info", "");
			Library.enterText("txt_CurrentCompany", "RI", "");
			Library.getElement("clk_Save").click();
			Thread.sleep(1000);
			
			Reports.pass("User successfully save the Deatils in profile page");
			
			} catch (Exception e3) {
			Reports.fail("User Unable save the Details in profile page", "");
		}
	}
	
//	*** Profile details Editing  *** 

	@When("^I Edit the details in profile page$")
	public static void editprofiledetails() throws Throwable {
		
		try {
			Library.getElement("btn_menu").click();
			Library.getElement("clk_editimage").click();
			Library.enterText("txt_Name", "StaticInt", "");
			Library.enterText("txt_Email_app", "kethineni2020@gmail.com", "");
			Library.getElement("txt_Years").click();
			Library.getElement("clk_2yrs").click();
			Library.getElement("clk_OK").click();
			Library.getElement("clk_ExpMonths").click();
			Library.getElement("select_2Months").click();
			Library.getElement("clk_OK").click();
//			Library.getElement("clk_Technologies").click();
//			Library.getElement("select_AdvJava").click();
//			Library.getElement("tech_Confirm").click();
			Library.getElement("clk_Freelancing").click();
			Library.getElement("clk_JAP").click();
			Library.getElement("clk_Working").click();
			Library.getElement("clk_Additional Details").click();
			Library.getElement("clk_JobChange").click();
//			Library.getElement("clk_Notice").click();
			Library.getElement("clk_1Month").click();
			Library.getElement("clk_OK").click();
			Library.enterText("txt_CurrentCompany", "RI", "");
			Library.enterText("txt_PreferredCompany", "RE", "");
			Library.getElement("clk_CurrentLocation").click();
			Library.getElement("clk_Bangalore").click();
			Library.getElement("clk_OK ").click();
			Library.getElement("clk_PreferredLocation").click();
			Library.getElement("clk_Chennai").click();
			Library.getElement("clk_OK").click();
			Library.enterText("txt_Designation", "Tester", "");
			Library.getElement("clk_CCTC").click();
			Library.getElement("select_CCTC").click();
			Library.getElement("clk_OK").click();
			Library.getElement("clk_ECTC").click();
			Library.getElement("Select_ECTC").click();
			Library.getElement("clk_OK").click();
			Library.enterText("txt_Qualification", "Btech", "");
			Library.enterText("txt_PreviousCompany", "Info", "");
			Library.enterText("txt_CurrentCompany", "RI", "");
			Library.getElement("clk_Save").click();
			Thread.sleep(1000);
			Reports.pass("User successfully save the Deatils in profile page");
			
			} catch (Exception e3) {
			Reports.fail("User Unable save the Details in profile page", "");
		}
	}




//    private static String trainingName;
	
	@When("^I Logout from All the pages$")
	public void logoutfromAllpages() throws Throwable {
		try {
			Thread.sleep(3000);
			Library.click("btn_Jobs", "");
			Library.click("btn_Menu", "");
			Library.mobileClick("btn_menu_logout", "Logout","");
			Library.click("btn_Loggedout", "");
			Reports.pass("user Successfully logged out from Jobs page ");
			StepDefs.launchApp("");
			Loggedin.mobilelogin("JS");
			Library.click("btn_Menu", "");
			Library.mobileClick("btn_Dashboard","Dashboard","");
			Library.click("btn_chatIcon_Dashboard", "");
			Library.click("btn_Menu", "");
			Library.mobileClick("btn_menu_logout", "Logout","");
			Library.click("btn_Loggedout", "");
			Reports.pass("user Successfully logged out from Chat page ");
			StepDefs.launchApp("");
			Loggedin.mobilelogin("JS");
			Library.click("btn_Menu", "");
			Library.mobileClick("btn_Dashboard","Dashboard","");
			Library.click("btn_Menu", "");
			Library.mobileClick("btn_menu_logout", "Logout","");
			Library.click("btn_Loggedout", "");
			Reports.pass("user Successfully logged out from dashbaord page  ");
			StepDefs.launchApp("");
			Loggedin.mobilelogin("JS");
			Library.click("btn_Menu", "");
			Library.mobileClick("clk_SetupInterview","Setup Interview","");
			Library.click("btn_Menu", "");
			Library.mobileClick("btn_menu_logout", "Logout","");
			Library.click("btn_Loggedout", "");
			Reports.pass("user Successfully logged out from SetupInterview page  ");
			StepDefs.launchApp("");
			Loggedin.mobilelogin("JS");
			Library.click("btn_Menu", "");
			Library.mobileClick("btn_Interviews","Interviews","");
			Library.click("btn_Menu", "");
			Library.mobileClick("btn_menu_logout", "Logout","");
			Library.click("btn_Loggedout", "");
			Reports.pass("user Successfully logged out from Interviews page  ");
			StepDefs.launchApp("");
			Loggedin.mobilelogin("JS");
			Library.click("btn_Menu", "");
			Library.mobileClick("btn_menu_membership","Membership","");
			Library.click("btn_Menu", "");
			Library.mobileClick("btn_menu_logout", "Logout","");
			Library.click("btn_Loggedout", "");
			Reports.pass("user Successfully logged out from membership page");
			StepDefs.launchApp("");
			Loggedin.mobilelogin("JS");
			Library.click("btn_Menu", "");
			Library.mobileClick("btn_VideoResume_Menu","Video Resume","");
			Library.click("btn_Menu", "");
			Library.mobileClick("btn_menu_logout", "Logout","");
			Library.click("btn_Loggedout", "");
			Reports.pass("user Successfully logged out from VideoResume page");
			StepDefs.launchApp("");
			Loggedin.mobilelogin("JS");
			Library.click("btn_Menu", "");
			Library.mobileClick("btn_menu_RockHiringID","Rock Hiring ID","");
			Library.click("btn_Menu", "");
			Library.mobileClick("btn_menu_logout", "Logout","");
			Library.click("btn_Loggedout", "");
			Reports.pass("user Successfully  logged out from RockHiringID page");
			StepDefs.launchApp("");
			Loggedin.mobilelogin("JS");
			Library.click("btn_Menu", "");
			Library.mobileClick("btn_Certificates_menu","Certificates","");
			Library.click("btn_Menu", "");
			Library.mobileClick("btn_menu_logout", "Logout","");
			Library.click("btn_Loggedout", "");
			Reports.pass("user Successfully logged out  from Certificates page");
			StepDefs.launchApp("");
			Loggedin.mobilelogin("JS");
			Library.click("btn_Menu", "");
			Library.mobileClick("btn_Trainings_menu","Trainings","");
			Library.click("btn_Menu", "");
			Library.mobileClick("btn_menu_logout", "Logout","");
			Library.click("btn_Loggedout", "");
			Reports.pass("user Successfully  logged out from Trainings page");
			StepDefs.launchApp("");
			Loggedin.mobilelogin("JS");
			Library.click("btn_Menu", "");
			Library.mobileClick("btn_Mentors_menu","Mentors","");
			Library.click("btn_Menu", "");
			Library.mobileClick("btn_menu_logout", "Logout","");
			Library.click("btn_Loggedout", "");
			Reports.pass("user Successfully logged out from Mentors page");
			StepDefs.launchApp("");
			Loggedin.mobilelogin("JS");
			Library.click("btn_Menu", "");
			Library.mobileClick("clk_BecomeMentor","Become a Mentor","");
			Library.click("btn_Menu", "");
			Library.mobileClick("btn_menu_logout", "Logout","");
			Library.click("btn_Loggedout", "");
			Reports.pass("user Successfully logged out from Become a Mentor page");
			StepDefs.launchApp("");
			Loggedin.mobilelogin("JS");
			Library.click("btn_Menu", "");
			Library.mobileClick("btn_Settings_menu","Settings","");
			Library.click("btn_Menu", "");
			Library.mobileClick("btn_menu_logout", "Logout","");
			Library.click("btn_Loggedout", "");
			Reports.pass("user Successfully logged out from Settings page");
			StepDefs.launchApp("");
			Loggedin.mobilelogin("JS");
			Library.click("btn_Menu", "");
			Library.mobileClick("btn_FAQ_menu", "FAQ", "");
            Library.click("btn_Menu", "");
            Library.mobileClick("btn_menu_logout", "Logout","");
			Library.click("btn_Loggedout", "");
			Reports.pass("user Successfully logged out from FAQ page");
			StepDefs.launchApp("");
			Loggedin.mobilelogin("JS");
			Library.click("btn_Menu", "");
			Library.mobileClick("btn_InvitefriendsMenu","Invite Friend","");
			StepDefs.launchApp("");
			Loggedin.mobilelogin("JS");
			Library.click("btn_Menu", "");
			Library.mobileClick("btn_menu_logout", "Logout","");
			Library.click("btn_Loggedout", "");
			Reports.pass("user Successfully logged out from Invitefriends page");
		} 
		catch (Exception e3) {
		Reports.fail("User Unable to Loggedout", "");
			
			
		}
	}
	
	static String trainingName;
	@When("^I Create the Training with attachments in App$")
	public void INTCreateTraining() throws Throwable {
		try {
			Thread.sleep(1000);
			Library.click("btn_Menu","");
			Library.click("btn_dashboard_Trainings", "");
			Library.click("btn_training_AddTraining", "");
			Library.enterText("txt_training_Title", "Automation", "");
//			trainingName=Library.getElement("Data_xpath").getAttribute("value");
			Library.click("txt_training_Skill", "");
			Library.enterText("txt_training_skills_search", "Selenium", "");
			Thread.sleep(1000);
			Library.click("rad_INT_training_skill_select", "");
			Thread.sleep(1000);
			Library.click("btn_training_skill_confirm", "");
			Library.enterText("txt_training_description", "Training Description", "");
			Library.click("btn_training_next", "");
			Library.click("btn_training_addTopic", "");
			Library.enterText("txt_training_Title", "Topic 1", "");
			Library.enterText("txt_training_duration", "5", "");
			Library.enterText("txt_training_pricee", "5000", "");
			Library.click("btn_training_add", "");
			Library.click("btn_training_next", "");
			Library.click("btn_Training_attach", "");
			Library.getElement("btn_Training_attach").sendKeys("file:///C:/Users/91915/Desktop/crossplatformsolutions-master/src/test/resources/132%20KB_PDF.pdf");
			Library.click("btn_Training_attach", "");
			Library.getElement("btn_Training_attach").sendKeys("file:///C:/Users/91915/Desktop/crossplatformsolutions-master/src/test/resources/7656055891_QA_Rasool_Resume.pdf");
			Library.click("btn_training_backtolist", "");

			Reports.pass("INT should create Training with 3 attachments");
		}  catch(Exception e) {

			Reports.fail("Unable to create training", e.getMessage());
		}
	
	}

	@When("^I View Trainings based on filter in suggested tab$")
	public void FilterBasedTrainingsInSuggestedTab() throws Throwable{
		try {
			Thread.sleep(5000);
			Library.click("btn_Menu","");
			Library.click("btn_dashboard_Trainings", "");
			Thread.sleep(1000);
			Library.click("btn_INT_Suggested","");
			Thread.sleep(2000);
			Library.click("btn_INT_Filter_All", "");
			Library.click("btn_INT_Filter_Suggested4u", "");
			Library.click("btn_INT_Filter_OK", "");
			Library.validateText("txt_created_training", "", "");
			Thread.sleep(2000);
			Library.click("btn_INT_Filter_Suggested", "");
			Library.click("btn_INT_Filter_Registered", "");
			Library.click("btn_INT_Filter_OK", "");
			Library.validateText("txt_created_training", "", "");
			Thread.sleep(2000);
			Library.click("btn_INT_Filter_Reg", "");
			Library.click("btn_INT_Filter_Completed", "");
			Library.click("btn_INT_Filter_OK", "");
			Library.validateText("txt_created_training", "", "");
			
			Reports.pass("INT should view filter based trainings in suggested tab");
		}catch(Exception e) {

			Reports.fail("Unable to view filter based trainings in suggetsed tab", e.getMessage());
		}

	}
	
	@When("^I View created training should display in My trainings page$")
	public static void ViewCreatedTraining ()throws Throwable{
		try {
			String VerifytrainingName=Library.getElement("MyTran_TrangName").getAttribute("Automation");

			if(VerifytrainingName.contains(trainingName)) 
			{
				Reports.pass("training Name as : "+VerifytrainingName);
			}
			else 
			{

				Reports.fail("Failed",null);
			}
		}
		catch(Exception e)
		{

			Reports.fail("Failed",e.getMessage());

		}

	}
	
	@When("^I Share INT One to One Training to JS$")
    public static void ShareINTOneToOneTraining()throws  Throwable {
   	 try {
   		 Library.click("btn_Training_ShareToJS", "");
   		 Library.click("Checkbox,chkbox_Trang_JS", "");
   		 Library.click("btn_ShareToJS_Submit", "");
   		 Reports.pass("INT should shared One to One Training to JS"); 
   		 }catch (Exception e) {
   			 Reports.fail("Unable to Share One to One Training JS ", e.getMessage());
   		 }
}
	
	
	@When("^I view INT One to One Trainings$")
    public static void IntONeToOneTraining()throws  Throwable {
   	 try {
   		Library.click("btn_Menu","");
		Library.click("btn_dashboard_Trainings", "");
		Thread.sleep(1000); 
   		Library.click("btn_INT_Filter_All", "");
		Library.click("btn_INT_Filter_Suggested4u", "");
		Library.click("btn_INT_Filter_OK", "");
		Library.validateText("txt_Interviewer_training_title", "Automation", "");
		Library.validateText("txt_Interviewer_training_Name", "StaticInt", "");
		Library.validateText("txt_Interviewer_training_desc", "Automation training with skills", "");
		Reports.pass("User able to view the One to One Training"); 
   		 }catch (Exception e) {
   			 Reports.fail("Unable to view One to One Training", e.getMessage());
   		 }
}
	
	
	@When("^I view Admin One to One Trainings$")
    public static void AdminONeToOne()throws  Throwable {
   	 try {
   		Library.click("btn_Menu","");
		Library.click("btn_dashboard_Trainings", "");
		Thread.sleep(1000); 
   		Library.click("btn_INT_Filter_All", "");
		Library.click("btn_INT_Filter_Suggested4u", "");
		Library.click("btn_INT_Filter_OK", "");
		Library.validateText("txt_Admin_training_title", "Cassandra", "");
		Library.validateText("txt_Admin_training_Name", "by Rock Interview", "");
		Library.validateText("txt_Admin_training_desc", "Testing", "");
		Reports.pass("User able to view the One to One Training"); 
   		 }catch (Exception e) {
   			 Reports.fail("Unable to view One to One Training", e.getMessage());
   		 }
}
	@When("^I Approve Training")   
    public static void approveTraining()throws Throwable{
   	 Library.getElement("btn_RIAdmin_Training").click();
      try {
   	   String approveTraining=Library.getElement("text_RIAdmin_TrainingTitle_Approve").getAttribute("Automation");
   	  if(approveTraining.contains(trainingName))
   	  {
   	    Reports.pass("Admin Approve the INT Training"); 
          }
   	  
   	      else
   	      {
   	    	  Reports.fail("Failed",null);
   	      }
		  Library.click("btn_RIAdmin_Training_Apprv_ToggelOn", "");
	      Library.click("btn_Training_Approve_Yes", "");
   	  }
   	  
      catch (Exception e) 
      
      {
   		 Reports.fail("Admin Unable to approve INT training ", e.getMessage()); 
			// TODO: handle exception
		}
   	 
   	 
    }
	
	static String verifyAdminGroup;
	static String chatgroupname;
	private static CharSequence file;
	@When("^I Verify Admin created group chats in App Group chat")
	public static void VerifyGroupChatInApp() throws IOException{
		try {
			Library.click("btn_chatIcon_Dashboard", "");
			String verifyAdminGroup=Library.getElement("txt_GrpChatName_App").getAttribute("Automation Testing");
			if(verifyAdminGroup.contains("chatgroupname"))
			{
				Reports.pass("Admi created group is: "+chatgroupname);	
			}
			else 
			{
				Reports.fail("failed" ,null);
			}
		}
		catch (Exception e) 
		{
			Reports.fail("failed" ,e.getMessage());
		}

	}

	@When("^I Verify Admin created multiple group chats in App Group chat")
	public static void VerifyMultipleGroupChatsInApp(String name) throws Exception{
		@SuppressWarnings("unchecked")
		List<WebElement> elements = (List<WebElement>) Library.getElement(name);
		try 
		{
			for(int i = 0; i < elements.size(); i++);
		    int i = 0;
		    elements.get(i);
			name = elements.get(i).getAttribute("value");
			
			if(name.contains(chatgroupname));
			
			VerifyGroupChatInApp();
			
			Reports.pass("Admin Created multiple groups are displaying");
		} 
		catch (Exception e) 
		{
			Reports.fail("Admin Created multiple groups are not displaying", "");	// TODO: handle exception
		}

	}
	
	@Then("^Employer blocked the user$")
	public static void Block() throws Exception {
		try {
			Thread.sleep(3000);
			Library.click("clk_Findprofiles_Chat_icon", "");
			Library.click("clk_Findprofiles_Settings_Ent", "");
			Library.click("btn_Findprofiles_Block", "");
			Library.click("block_Findprofiles_confirm", "");
			
			Reports.pass("User blocked");
		} catch (Exception e) {
			Reports.fail("Employer unable block", e.getMessage());
		}
	}
	
	@When("^I View Employer Blocked text in RI Chat$")
	public static void EmployrBlockedText() throws Exception {
		try {
			Thread.sleep(1000);
			Library.click("btn_chatIcon_Dashboard", "");
			Library.click("clk_Employer", "");
			Library.click("btn_App_EmployerchatTab", "");
			Library.validateText("txt_EmployerBlockedText", "You will not able to send/receive message from this user","");
			
			Reports.pass("Employer blocked the user");
		} catch (Exception e) {
			Reports.fail("Employer unable to block the user", e.getMessage());
		}
	}
	
	@When("^I Suggest Admin One to One Training to JS$")
	public static void SuggestAdminOneToOneTraining()throws Throwable{
			 try {
				 Library.click("btn_RIAdmin_Sharetraining", "");
					Library.click("btn_RIAdmin_Manually", "");
					Thread.sleep(3000);
					Library.enterText("btn_RIAdmin_Manual_Search", "8095283666", "");
					Thread.sleep(3000);
//					Library.getElement("btn_RIAdmin_Manual_Search ").sendKeys("8095283666");
					Library.click("btn_RIAdmin_Manual_Submit ", "");
					Library.click("RIAdmin_Training_JS_Check","");
					Library.click("RiAdmin_Training_Share","");
					
					Reports.pass("RIadmin Sharrd one to One Training to JS");
					
			 }catch (Exception e)
			 {
				 Reports.fail("RIadmin unable to Sharrd one to One Training to JS", e.getMessage());
				
			}
		
	}

//	@When("^I view Admin One to One Trainings$") 
//	public static void sAdminONeToOneTraining(String AdminTrainingTitle)throws Throwable{
////		Library.click("btn_Menu","");
////		Library.click("btn_dashboard_Trainings", "");
////		Library.click("btn_JS_Suggested_Filterby_All", "");
////		Library.click("Click,btn_INT_Filter_OK", "");
//		try {
//			String AdminTrainingString=Library.getElement("txt_Admin_OneToOneTraining").getText();
//			if(AdminTrainingString.equalsIgnoreCase(AdminTrainingTitle))
//			{
//				Reports.pass("JS view :"+AdminTrainingString); 
//
//			}
//			else 
//			{
//				Reports.fail("Failed",null);
//			}
//
//		}  
//		catch (Exception e) 
//
//		{
//			Reports.fail("fail ", e.getMessage()); 
//			// TODO: handle exception
//		}
//
//	}
//	
	@When("^I upload the (.*) resume from admin page$")
	public static void uploadResumeAdmin(String type) throws Exception {
		try {
			Thread.sleep(1000);
			Library.getElement("btn_admin_Profiles_tab").click();
			Library.getElement("btn_admin_JS_tab").click();
			Thread.sleep(1000);
			if (type.equalsIgnoreCase("JS")) {
				Library.getElement("txt_Js_number_field").sendKeys("8095283666");
			} else if (type.equalsIgnoreCase("INT")) {
				Library.getElement("txt_Js_number_field").sendKeys("7794969383");
			}
			Library.getElement("btn_JS_number_search").click();
			Thread.sleep(1000);
			Library.getElement("btn_Js_edit").click();
			Thread.sleep(1000);
//			Library.getElement("btn_Js_resume_field").sendKeys(file);
//			String file = System.getProperty("user.dir") + "file:///C:/Users/91915/Desktop/crossplatformsolutions-master/src/test/resources/7656055891_QA_Rasool_Resume.pdf";
//			Library.getElement("btn_Js_resume_field").sendKeys(file);
			Library.getElement("btn_Js_resume_field").sendKeys("C:/Users/91915/Desktop/crossplatformsolutions-master/src/test/resources/9908912705_resume_file.pdf");
//			Thread.sleep(200);

			StepDefs.jsclickOnObject("btn_UR_succesfully_close", "", "");
			Thread.sleep(3000);
//			StepDefs.jsclickOnObject("btn_REAdmin_Chat_Save", "", "");
			Library.getElement("btn_REAdmin_Chat_Save").click();
			Thread.sleep(3000);

			Reports.pass("Successfully uploaded resume");

		} catch (Exception e) {
			Reports.fail("Failed to upload resume", "");
	}
	}

	@When("^Admin edit (.*) profile details$")
	public static void adminEditProfileDetails(String user)throws Throwable{
		try {
			
			Library.click("admin_profile", "");
			Thread.sleep(2000);
			if(user.equalsIgnoreCase("JS")) {
		    
			Library.click("admin_jobseeker", "");
			Library.enterText("js_search", "8985848307", "");
			Library.click("btn_admin_search","");
			Thread.sleep(2000);
			Library.click("btn_Admin_edit", "");
			Thread.sleep(2000);
			Library.getElement("btn_Admin_Edit_Name").clear();
			Library.getElement("btn_Admin_Edit_Name").sendKeys("WebApp Static JS");
			Library.getElement("btn_Admin_Edit_Email").clear();
			Library.getElement("btn_Admin_Edit_Email").sendKeys("divya.s@rockinterview.in");
			StepDefs.selectDropdownWthTxt("btn_Admin_Edit_Expyears", "10");
			StepDefs.selectDropdownWthTxt("btn_Admin_Edit_ExpMonths", "2");
			Library.getElement("btn_Admin_Edit_Qualification").clear();
            Library.getElement("btn_Admin_Edit_Qualification").sendKeys("B.tech");
//			Library.click("btn_Admin_Edit_skill" ,"");
//            Library.click("btn_Admin_Edit_skill_select","");
            Library.click("clk_Admn_IntrestdIN_Freelance", "");
//		StepDefs.selectDropdownWthTxt("btn_Admin_Edit_skill", "ABAP");
//            Thread.sleep(5000);
			Library.click("btn_Admin_Edit_currentCTC", "");
			Thread.sleep(10000);
			Library.click("btn_Admin_Edit_currentCTC_select" ,"");
//		    StepDefs.selectDropdownWthTxt("btn_Admin_profile_Edit_currentCTC", "3-5");
//			Thread.sleep(2000);
			StepDefs.selectDropdownWthTxt("btn_Admin_Edit_expectCTC", "40%");
            Thread.sleep(2000);
			Library.getElement("btn_Admin_Edit_PreviousCompany").clear();
            Library.getElement("btn_Admin_Edit_PreviousCompany").sendKeys("IBM");
            
            Library.getElement("btn_Admin_Edit_CurrentCompany").clear();
			Library.getElement("btn_Admin_Edit_CurrentCompany").sendKeys("INFOSYS");
			
			Library.getElement("btn_Admin_Edit_CurrentLocation").clear();
			Library.getElement("btn_Admin_Edit_CurrentLocation").sendKeys("Bangalore");
			
			Library.getElement("btn_Admin_Edit_PreferredLocation").clear();
			Library.getElement("btn_Admin_Edit_PreferredLocation").sendKeys("Hyderabad");
			
			Library.getElement("btn_Admin_Edit_PreferredCompany").clear();
			Library.getElement("btn_Admin_Edit_PreferredCompany").sendKeys("LNT");
			
			Library.getElement("btn_Admin_Edit_Designation").clear();
			Library.getElement("btn_Admin_Edit_Designation").sendKeys("QA Engineer");
			Thread.sleep(5000);
			Library.getElement("btn_Admn_Edit_Save").click();
			Thread.sleep(1000);
			Library.getText("txt_JSNumber");
			
		    Reports.pass("Admin able to edit JS details");
			
			}
			else if(user.equalsIgnoreCase("INT")) 
			{
				Library.click("admin_Interviewers","");
				Library.enterText("js_search", "7093158146", "");
				Library.click("btn_admin_search","");
				Thread.sleep(2000);				
				Library.click("btn_Admn_prfl_INT_Edit", "");
				
				Library.getElement("btn_Admin_Edit_Name").clear();
                Library.getElement("btn_Admin_Edit_Name").sendKeys("WebApp Static INT");
                
                Library.getElement("btn_Admin_Edit_Email").clear();
				Library.getElement("btn_Admin_Edit_Email").sendKeys("gandhamchandana@gmail.com");
				
				StepDefs.selectDropdownWthTxt("btn_Admn_prfl_INT_Edit_ExpYears", "15");
				StepDefs.selectDropdownWthTxt("btn_Admn_prfl_INT_Edit_ExpMonths", "5");
				
				Library.getElement("btn_Admin_Edit_Qualification").clear();
	            Library.getElement("btn_Admin_Edit_Qualification").sendKeys("B.tech");
	
//				Library.click("btn_Admn_prfl_INT_Edit_skll" ,"");
//				Library.click("clk_Admin_Skill","ABAP");
//				Thread.sleep(20000);
	            Library.click("clk_Admn_IntrestdIN_Freelance", "");
			    Library.click("btn_Admn_prfl_INT_Edit_CCTC_btn", "");
			    Library.click("btn_Admn_prfl_INT_Edit_CCTC" , "");
				
//				StepDefs.selectDropdownWthTxt("btn_Admn_prfl_INT_Edit_ECTC", "40%");
			    Thread.sleep(10000);
				Library.click("btn_Admn_prfl_INT_Edit_ECTC", "");
			    Library.click("btn_Admn_prfl_INT_Edit_ECTC_select" , "");
	            Thread.sleep(1000);
	            Library.getElement("btn_Admin_Edit_PreviousCompany").clear();
	            Library.getElement("btn_Admin_Edit_PreviousCompany").sendKeys("Dell");
	            
	            Library.getElement("btn_Admin_Edit_CurrentCompany").clear();
				Library.getElement("btn_Admin_Edit_CurrentCompany").sendKeys("IBM");
				
				Library.getElement("btn_Admin_Edit_CurrentLocation").clear();
				Library.getElement("btn_Admin_Edit_CurrentLocation").sendKeys("Hyderabad");
				
				Library.getElement("btn_Admin_Edit_PreferredLocation").clear();
				Library.getElement("btn_Admin_Edit_PreferredLocation").sendKeys("Hyderabad");
				
				Library.getElement("btn_Admin_Edit_PreferredCompany").clear();
				Library.getElement("btn_Admin_Edit_PreferredCompany").sendKeys("Infosys");
				
				Library.getElement("btn_Admin_Edit_Designation").clear();
				Library.getElement("btn_Admin_Edit_Designation").sendKeys("QA Engineer");
				Thread.sleep(5000);
				Library.click("btn_Admn_Edit_Save","");
				Library.getText("txt_INTNumber");
				Thread.sleep(1000);
				Reports.pass("Admin able to edit INT details");
			}
	}
		catch (Exception e) {
				Reports.fail("Admin unable to Edit profile details", "");
			}
	}
	
	@When("^Admin send New Notification to (.*) Users$")
	public static void notificationToAll(String Type)throws IOException{
		try {
			Thread.sleep(1000);
            Library.click("btn_newNotifications", "");
            if(Type.equalsIgnoreCase("All"))
		    {
			
//			Library.click("clk_Admn_NN_Technology", "");
//			Library.click("clk_Admn_NN_Skill", "");
			Library.click("clk_Admn_NN_Roletype", "");
			Library.click("clk_Admn_NN_Roletype_JS", "");
			Library.click("clk_Admn_NN_DeviceStatus", "");
			Library.click("clk_Admn_NN_Installed", "");
			Library.click("btn_Admn_NN_Submit", "");
			Library.validateText("txt_Admn_NN_ConfirmText","" ,"Do you Really submit data ?");
			Library.click("btn_Admn_NN_Confirm_Yes", "");
			Library.scrollToBottom();
			Library.click("btn_Admn_NN_SendToAll", "");
			Library.click("btn_Admn_NN_CheckboxAll", "");
		    }if(Type.equalsIgnoreCase("All"))
		    {
            Library.click("btn_Admn_NN_Notification", "");
			Library.scrollToBottom();
            Library.click("btn_Admn_NN_DeepLink", "");
            Library.scrollToBottom();
			Library.click("btn_Admn_NN_DeepLink_Incomplete", "");
            Library.scrollToBottom();
			Library.getElement("btn_Admn_NN_TitleMessage").sendKeys("Notification Title");
            Library.scrollToBottom();
			Library.getElement("btn_Admn_NN_BodyMessage").sendKeys("Notification Body");
            Library.scrollToBottom();
			Library.getElement("btn_Admn_NN_ImageURL").sendKeys("https://riglobal.s3.ap-south-1.amazonaws.com/template/notifications/app/Membership.png");
			Library.click("btn_Admn_NN_SendNotfctn", "");
			Library.validateText("txt_Admn_NN_SendNotification", "","Do you Really want to send Notification ?");
			Library.click("btn_Admn_NN_SendNotifcation_yes", "");
			Library.validateText("txt_Admn_NN_Success", "","Success");
			Library.click("btn_Admn_NN_Success_close", "");
			Reports.pass("Admin Able to send NewNotfication to All");
	}
		else if(Type.equalsIgnoreCase("Selected"))
		 {
			 Thread.sleep(1000);
		Library.click("btn_Admn_NN_Reset","" );
		Library.validateText("txt_Admn_NN_Reset_text", "" , "Do you Really want to Reset ?");
		Library.click("btn_Admin_NN_Reset_Yes", "");
		Library.click("clk_Admn_NN_Roletype", "");
		Library.click("clk_Admn_NN_Roletype_JS", "");
//		Library.click("clk_Admn_NN_Technology", "");
//		Library.click("clk_Admn_NN_Skill", "");
		Library.click("clk_Admn_NN_DeviceStatus", "");
		Library.click("clk_Admn_NN_Installed", "");
		Library.click("btn_Admn_NN_Submit", "");
		Library.validateText("txt_Admn_NN_ConfirmText","" ,"Do you Really submit data ?");
		Library.click("btn_Admn_NN_Confirm_Yes", "");
		Thread.sleep(2000);
		Library.scrollToBottom();
		Library.click("btn_Admn_NN_SendtoSelected", "");
		Library.click("btn_Admn_NN_Checkbox_Selected", "");
		Library.scrollToBottom();
		Library.click("btn_Admn_NN_Notification", "");
        Library.scrollToBottom();
		Library.click("btn_Admn_NN_DeepLink", "");
		Library.scrollToBottom();
		Library.click("btn_Admn_NN_DeepLink_Incomplete", "");
		Library.scrollToBottom();
		Library.getElement("btn_Admn_NN_TitleMessage").sendKeys("Notification Title");
		Library.scrollToBottom();
		Library.getElement("btn_Admn_NN_BodyMessage").sendKeys("Notification Body");
		Library.scrollToBottom();
		Library.getElement("btn_Admn_NN_ImageURL").sendKeys("https://riglobal.s3.ap-south-1.amazonaws.com/template/notifications/app/Membership.png");
		Library.click("btn_Admn_NN_SendNotfctn", "");
		Library.validateText("txt_Admn_NN_SendNotification", "","Do you Really want to send Notification ?");
		Library.click("btn_Admn_NN_SendNotifcation_yes", "");
		Library.validateText("txt_Admn_NN_Success", "","Success");
		Library.click("btn_Admn_NN_Success_close", "");
		Reports.pass("Admin Able to send NewNotfication to Selecetd users");
		
   }
		}catch (Exception e) {
			Reports.fail("Admin Unable to send NewNotfication to All","");// TODO: handle exception
		}
   }
	
	@When("^Admin View Interviewer not Added Error toast message$")
	   public static void ErrorMessageInAdmnTraining() throws Exception {
			try {
				Thread.sleep(1000);
				Library.getElement("btn_RIAdmin_Training").click();
				Library.getElement("btn_RIAdmin_Training_Admin").click();
				Library.getElement("btn_RIAdmin_CreateTraining").click();
				Library.getElement("txt_RIAdmin_TrainingTitle").sendKeys("Cassandra");
				StepDefs.jsclickOnObject("txt_RIAdmin_Technology", "", "");
				Library.getElement("btn_RIAdmin_Skill").click();

				Library.getElement("txt_Admin_Training_description").sendKeys("Testing");
		        Thread.sleep(1000);
			    Library.getElement("txt_RIAdmin_Topic").sendKeys("Cassandra");
				Library.getElement("txt_RIAdmin_NoofHours").sendKeys("15");
				Library.getElement("txt_RIAdmin_Price").sendKeys("2500");   
				StepDefs.jsclickOnObject("btn_RIAdmin_Create", "", "");
			    Library.validateText("txt_Admn_NN_Error_AddTrainer","", "Add Trainer before saving");
				Reports.pass(" Admin viewed : Error toast message ");

	}catch (Exception e) {
		         Reports.fail("Admin ubale to Error Toast message","");
	}
		
	}
	
	@When("^Admin uploaded Pdf/Video files in Report files$")   
	   public static void uplaodFilesInReports()throws IOException{
		   try {
			   
			   Library.click("btn_Admin_reports", "");
			   Thread.sleep(2000);
			   String file1 = System.getProperty(("user.dir")+"C:/Users/91915/Desktop/crossplatformsolutions-master/src/test/resources/8095283666_resume_file.pdf");
			   Library.getElement("btn_Admin_rsu").sendKeys(file1);
//			   Library.getElement("btn_Admin_rsu").sendKeys("C:/Users/91915/Desktop/crossplatformsolutions-master/src/test/resources/8095283666_resume_file.pdf");
//			   Library.validateText("txt_Admn_resume_Inpogress", "", "File Upload is in progress.");
//			   Library.validateText("txt_Admn_resume_Completed", "", "File Uploaded Successfully.");
			   Thread.sleep(1000);
			   Library.getElement("btn_Admin_vdeo").sendKeys("C:/Users/91915/Desktop/crossplatformsolutions-master/src/test/resources/8095283666_audio.mp4");
//			   Library.validateText("txt_Admn_resume_Inpogress", "", "File Upload is in progress.");
//			   Library.validateText("txt_Admn_resume_Completed", "", "File Uploaded Successfully.");
			   Thread.sleep(1000);
			   Library.getElement("btn_Admin_rep").sendKeys("C:/Users/91915/Desktop/crossplatformsolutions-master/src/test/resources/8095283666_report_file.pdf");
//			   Library.validateText("txt_Admn_resume_Inpogress", "", "File Upload is in progress.");
//			   Library.validateText("txt_Admn_resume_Completed", "", "File Uploaded Successfully.");
			   
			   Reports.pass("Admin able to upload files");
		   }
		   catch (Exception e) {
			Reports.fail("Admin unable to upload files", "");// TODO: handle exception
		}
	  }
	
	
	@When("^Admin downloaded Pdf/Video files in Reports multiple times")
	public static void downloadFilesInReports() throws Throwable {
		try {

			Thread.sleep(1000);
			Library.click("btn_Interviewss", "");
			for (int i = 1; i <= 2; i++) {

				Thread.sleep(1000);

				Library.click("btn_Admin_resume_download", "");
				Library.click("btn_Admin_audio_download","");
				Library.click("btn_Admin_report_download", "");
		}

			Thread.sleep(1000);
			Reports.pass("Admin able to downlaoded files");

		}

		catch (Exception e) {

			Reports.fail("Admin unable to downlaoded files", e.getMessage());
		}
	}
    
//	@When("^Admin downloaded Pdf/Video files in Reports multiple times$")   
//    public static void downloadFilesInReports()throws IOException{
//	   try {
//		  
//		   Library.click("btn_Interviewss", "");
//		   Library.click("btn_Admin_resume_download", "");
//		   Thread.sleep(1000);
//		   Library.click("btn_Admin_resume_download", "");
//		   Thread.sleep(1000);
//		   Library.click("btn_Admin_audio_download","");
//		   Thread.sleep(1000);
//		   Library.click("btn_Admin_audio_download","");
//		   Thread.sleep(1000);
//		   Library.click("btn_Admin_report_download", "");
//		   Thread.sleep(1000);
//		   Library.click("btn_Admin_report_download", "");
//		   Thread.sleep(1000);
//		   Reports.pass("Admin able to downlaoded files");
//	   }catch (Exception e) {
//		   Reports.fail("Admin unable to downlaoded files", "");// TODO: handle exception
//	}
//
//}
	
	@When("^Admin verified File Formats in Reports popup$")   
	  public static void reportsFileFormats()throws IOException{
		   try {
			   Library.click("btn_Interviewss", "");
			   Library.click("btn_Admin_reports", "");
			   Library.validateText("txt_Admn_resume_name", "", "8095283666_Resume_Staticint.pdf");
			   Library.validateText("txt_Admn_audio_name", "", "8095283666_audio_rockInterview.mp4");
			   Library.validateText("txt_Admn_report_name", "", "8095283666_report_Staticint.pdf");
			   Library.click("btn_Admin_Reports_Clsoe", "");
			   Reports.pass("Admin verified File formats ");
		   }
		   catch (Exception e) {
			   Reports.fail("Admin unable to verified File formats", "");// TODO: handle exception
		   
	    }
	  }
	
	@When("^I Viewed Scheduled,Completed,Cancelled interviews in Interviews page$")
	public static void ScheduledCompletedCancelledInterviews () throws Throwable {
		try {
			Library.actionPerform("btn_Web_Interviews", "");
			Library.validate("txt_Web_Interviews_Cancelled", "", "Cancelled ");
			Library.validateText("txt_Web_Interviews_Completed", "", "Completed");
			Library.validateText("txt_Web_Interviews_Scheduled", "", "Scheduled ");
			
			Library.click("btn_Web_Interviews_Schduled", "");
			Library.validateText("txt_Web_Interviews_Scheduled", "", "Scheduled ");
			
			Library.click("btn_Web_Interviews_Completed", "");
			Library.validateText("txt_Web_Interviews_Completed", "", "Completed");
			
			Library.click("btn_Web_Interviews_Cancelled", "");
			Library.validate("txt_Web_Interviews_Cancelled", "", "Cancelled ");
			Reports.pass("INT view Scheduled ,Completed ,Cancelled Interviews ");
			
		}catch (Exception e) {
			
	      Reports.fail("INT unable to view Scheduled ,Completed ,Cancelled Interviews  ", "");// TODO: handle exception
		}
	}
	
	@When("^I veryfied JS App Feedback in web$")
	public void JSAppFeedbackInWeb() throws Throwable {	
		try{
			Library.actionPerform("btn_Web_Interviews", "");
			Library.click("btn_Web_Interviews_Completed", "");
			Library.click("btn_Web_Interviews_Report", "");
			Library.validateText("txt_Web_Interviews_Report_feedback", "","Testing");
			Reports.pass("INT viewed JS feedback in Interviews page");
			}catch (Exception e) {
				Reports.fail("INT unable to viewed JS feedback in Interviews page","");// TODO: handle exception
			}
		
   }
	
	@When("^I Apply job in app$")
	public static void applyJob() throws IOException {
		try {
			Library.click("btn_Menu", "");
			Library.click("btn_jobsmenu", "");
			Library.getElement("txt_App_Job_Search", "").sendKeys("UX / UI Designer");
			Library.click("btn_Searched_skill_name", "");
			Library.click("btn_jobs_Main_apply", "");
			Library.click("btn_jobs_skip", "");
			Library.validateText("txt_jobs_ApplyJob_header", "Apply Job", "");
			Library.validateText("txt_jobs_confirmation_apply", "Are you sure you want to apply for this Job?","");
			Library.click("btn_jobs_popup_apply", "");
			Thread.sleep(1000);
         Reports.pass("Job applied successfully");

 }

catch (Exception e) {

Reports.fail("Unable to apply job", e.getMessage());
      }
   }


	@When("^Employer can view JS interview$")
	public static void JSInterviewsInRE() throws IOException {
		try {
			Library.scrollToBottom();
			Library.validateText("txt_JSInterview_Skill", "", "Core Java");
			Reports.pass("Employer able to view JS's interview");
			
}catch (Exception e) {
	Reports.fail("Employer Unable to view JS's interview", e.getMessage());// TODO: handle exception
}
	}
	
	
	@When("^Employer can view Appusers updated details$")
	public static void userUpdatedDetailsInRE() throws Throwable {
		
		try {
			Library.validateText("txt_RE_AppUser_Name", "", "StaticInt");
			Library.validateText("txt_Exp_years", "", "4 Years");
		    Library.validateText("txt_Exp_mnths", "", "2 Months");
			Library.validateText("txt_RE_AppUser_Skill", "", "AppTest");
			Library.validateText("txt_RE_AppUser_Qualifctn", "", "B.Tech");
	        Library.validateText("txt_RE_AppUser_CEmployer", "", "RI");
			Library.validateText("txt_RE_AppUser_Role", "", "Not Available");
		    Library.validateText("txt_RE_AppUser_CCTC", "", "4.0 LPA");
			Library.validateText("txt_RE_AppUser_ECTC", "", "4.8 LPA");
			Library.validateText("txt_RE_AppUser_PLoactaion", "", "Chennai");
			Library.validateText("txt_RE_AppUser_NoticePeriod", "", "1 Month");
			Reports.pass("Employer viewed App user updated details");
			
		} catch (Exception e3) {
		Reports.fail("Employer unable to view App user updated details", "");
	}
	
	}
	@When("^App user Updated Profile details$")
	public static void AppUserUpdatedProfile() throws Throwable {
		
		try {
			Library.getElement("clk_Menu").click();
			Library.getElement("clk_editimage").click();
			Library.getElement("txt_Name").sendKeys("StaticInt");
			Library.getElement("txt_gmail_recipient").sendKeys("Divya.s@rockinterview.in");
			Library.getElement("txt_Years").click();
     		Library.getElement("clk_4yrs").click();
			Library.getElement("clk_OK").click();
			Library.getElement("clk_ExpMonths").click();
			Library.getElement("select_2Months").click();
			Library.getElement("clk_OK").click();
			Library.getElement("clk_Technologies").click();
			Library.enterText("txt_editprofile_Search", "AppTest", "");
			Library.getElement("btn_Skill_Apptest").click();
			Library.getElement("tech_Confirm").click();
			Library.getElement("clk_Freelancing").click();
			Library.getElement("clk_JAP").click();
			Library.getElement("clk_Working").click();
			Library.getElement("clk_Additional Details").click();
			Library.getElement("clk_JobChange").click();
			Library.getElement("clk_Notice Period").click();
			Library.getElement("clk_1Month").click();
			Library.getElement("clk_OK").click();
			Library.getElement("txt_CurrentCompany").sendKeys("RI");
			Library.getElement("txt_PreferredCompany").sendKeys("RE");
			Library.getElement("clk_CurrentLocation").click();
			Library.getElement("clk_Bangalore").click();
			Library.getElement("clk_OK").click();
			Library.getElement("clk_PreferredLocation").click();
			Library.getElement("clk_Chennai").click();
			Library.getElement("clk_OK").click();
			Library.getElement("txt_Designation").sendKeys("Test Engineer");
			Library.getElement("clk_CCTC").click();
			Library.getElement("select_CCTC").click();
			Library.getElement("clk_OK").click();
			Library.getElement("clk_ECTC").click();
			Library.getElement("Select_ECTC").click();
			Library.getElement("clk_OK").click();
			Library.getElement("txt_Qualification").sendKeys("B.Tech");
			Library.getElement("txt_PreviousCompany").sendKeys("Enterprise");
			Library.getElement("clk_Save").click();
			Thread.sleep(1000);
			Reports.pass("User successfully save the Deatils in profile page");
			
			} catch (Exception e3) {
			Reports.fail("User Unable save the Details in profile page", "");
		}
	}	
	@When("^RE Viewed Js Freelaancer profile$")
	public static void JsFreelancerProfileInRe() throws Throwable {
		
		try {
			Library.validateText("txt_RE_AppUser_Name", "", "StaticInt");
			Library.validateText("txt_Exp_years", "", "4 Years");
		    Library.validateText("txt_Exp_mnths", "", "2 Months");
			Library.validateText("txt_RE_AppUser_Skill", "", "AppTest");
           Reports.pass("Employer viewed JS Freelancer Profile");
			
		} catch (Exception e3) {
		Reports.fail("Employer unable to view JS Freelancer Profile", "");
	}
	
	}
	@When("^Employer search  profile with (.*) and Freelancer")
	public static void SkillsandFreelancer(String skill) throws IOException {
		try {
			Thread.sleep(1000);
			Library.enterText("txt_HP_Findprofile_Skills", skill, "");
			Library.click("Drpdwn_HP_Findprofiles_Skills", "");
			Library.click("btn_RE_Freelancer_Home", "");
			Library.click("btn_HP_Findprofiles_Search", "");
			Thread.sleep(1000);
			
			Reports.pass("User successfully searched with "+skill+" and freelacer");
			
		} catch (Exception e) {
			
			Reports.fail("User unable to search wwith \"+skill+\" and freelacer\",", e.getMessage());
		}
	}
	@When("^Employer able to view Job applied details$")
	public static void jobAppliedDetailsInRE(String skill) throws IOException {
		try {
			Library.click("clk_RE_Hmepag_prfl_dropdown", "");
			Library.click("clk_hmepag_jobs", "");
			Library.click("clk_job_Expansion", "");
			Library.validateText("txt_user_name_jobspage", "","StaticInt");
			Library.validateText("txt_user_Exp_yrs", "", "4 Years");
			Library.validateText("txt_user_Exp_mnths", "", "2 Months");
			Library.validateText("txt_user_salary", "", "4.0 LPA");
			
			Reports.pass("Employer viewed job applied details in RE");
		
	} catch (Exception e) {
		
		Reports.fail("Employer unable to view job applied details in RE",e.getMessage());
	}
}
	@When("^App user changed (.*) settings$")
	public static void changedSettings(String Settingstype) throws IOException {
		try {	
			Library.click("btn_Settings_menu", "");
			if (Settingstype.equalsIgnoreCase("Share feedback")) 
			{
			Library.click("btn_settings_Sharefeedback", "");
			Reports.pass("Share feedback button toggled off");
			
			} else if (Settingstype.equalsIgnoreCase("Resume")) {
				Library.click("btn_settings_resume", "");
				Reports.pass("Resume button toggeled off");
				
			}else if (Settingstype.equalsIgnoreCase("Interview Report File")) {
				Library.click("btn_settings_InterviewReport", "");
				Reports.pass("Interview Report File button toggeled off");
				
			}else if (Settingstype.equalsIgnoreCase("Audio File")) {
				Library.click("btn_settings_Audio", "");
				Reports.pass("Audio File button toggeled off");
				
			}else if (Settingstype.equalsIgnoreCase("Video Resume")) {
				Library.click("btn_settings_videoprofile", "");
				Reports.pass("video Resume button toggeled off");
  
			 }else if (Settingstype.equalsIgnoreCase("Profile Visibility")) {
					Library.click("btn_settings_profilevisibility", "");
					Reports.pass("profilevisibility button toggeled off");
			 }
	  }catch (Exception e) 
{

		Reports.fail("Unable to toggled off "+Settingstype, e.getMessage());
	}

  } 
	
}
	




