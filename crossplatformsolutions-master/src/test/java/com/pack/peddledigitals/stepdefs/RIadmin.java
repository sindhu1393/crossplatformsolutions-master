package com.pack.peddledigitals.stepdefs;

import org.openqa.selenium.By;

import com.pack.peddledigitals.libraries.Library;
import com.pack.peddledigitals.utils.AppData;
import com.pack.peddledigitals.utils.Reports;

import cucumber.api.java.en.Then;
import cucumber.api.java.en.When;
import static com.pack.peddledigitals.stepdefs.StepDefs.driver;
public class RIadmin {
	static String randomtext_technology;
	@When("^I search with JS number$")
	public void searchwithJSnumber() throws Exception {
		try {
			Library.getElement("btn_Interviewss").click();
			String Jsnumber = AppData.getProperty("staticJSnumber");
			Library.getElement("txt_Admin_Interviews_search").sendKeys(Jsnumber);
			Library.getElement("btn_JS_number_search").click();

			Reports.pass(Jsnumber + " user interviews displayed");
		} catch (Exception e) {
			Reports.fail("Failed to search the jobseeker", "");
		}

	}
	
	@When("^I assign the interviewer for interview$")
	public static void selectInterviewer() throws Exception {
		try {
			Thread.sleep(1000);
			Library.getElement("btn_INT_alarm").click();
			String Intnumber =AppData.getProperty("staticINTnumber");
			Library.getElement("txt_admin_INTSearch").sendKeys(Intnumber);
			Library.getElement("btn_INT_Number_search").click();
			Thread.sleep(1000);
			Library.getElement("btn_Interview_interviewer").click();
			Library.click("clk_REAdmin_PostAJob_Approval_Popup_yes", "");
			Thread.sleep(1000);
			Library.click("btn_Int_popup_close", "");
//			Library.getElement("clk_REAdmin_PostAJob_Approval_Popup_yes").click();
//			Library.getElement("btn_Int_popup_close").click();

			Reports.pass("Successfully selected interviewer as :"+Intnumber);

		} catch (Exception e) {
			Reports.fail("Failed to select the interviewer", "");
		}

	}
	@When("^I complete the interview$")
	public static void completeInterviewer() throws Exception {
		try {
			Library.getElement("btn_CompletedInterview").click();
			Library.getElement("txt_ModeOfInterview").sendKeys("Telephonic");
			Library.getElement("txt_IntervieweDuration").sendKeys("45");
			Library.getElement("btn_RelevantExp").click();
			Thread.sleep(1000);
			Library.getElement("btn_RelevantExp_value").click();
			Library.getElement("btn_Interview_interviewer").click();
			Library.getElement("txt_areacovered").sendKeys("Testing");
			Library.getElement("txt_projects").sendKeys("Testing");
			Library.getElement("txt_additionalComments").sendKeys("Testing");
			Library.getElement("btn_CI_Save").click();
			Thread.sleep(1000);
			Library.getElement("btn_Int_popup_close").click();
			
			Reports.pass("Successfully completed interview");
			
		} catch (Exception e) {
			Reports.fail("Failed to complete the interview", "");
		}
		
	}
	
	@When("^I Create the training$")
	public static void adminCreateTraining() throws Exception {
		try {
			Thread.sleep(1000);
			Library.getElement("btn_RIAdmin_Training").click();
			Library.getElement("btn_RIAdmin_Training_Admin").click();
			Library.getElement("btn_RIAdmin_CreateTraining").click();
			
			Library.getElement("txt_RIAdmin_TrainingTitle").sendKeys("Cassandra");
			StepDefs.jsclickOnObject("txt_RIAdmin_Technology", "", "");
			Library.getElement("btn_RIAdmin_Skill").click();

			Library.getElement("txt_Admin_Training_description").sendKeys("Testing");
			
			StepDefs.jsclickOnObject("btn_RIAdmin_ADD", "", "");
			Library.getElement("txt_RIAdmin_Search").sendKeys("StaticInt");
			Library.getElement("btn_RIAdmin_Searchbutton").click();
			Library.getElement("clk_RIAdmin_SelectTrainer").click();
			Library.getElement("btn_RIAdmin_Trainer_Add").click();
			Thread.sleep(1000);
			
			Library.getElement("txt_RIAdmin_Topic").sendKeys("Cassandra");
			Library.getElement("txt_RIAdmin_NoofHours").sendKeys("15");
			Library.getElement("txt_RIAdmin_Price").sendKeys("2500");

//			Library.getElement("btn_RIAdmin_Create").click();
			StepDefs.jsclickOnObject("btn_RIAdmin_Create", "", "");
			Thread.sleep(2000);
			Reports.pass(" Admin created training with : Cassandra technology");
		} catch (Exception e) {
			Reports.fail("Unable to create training", "");
		}

	}
	
	@When("^Admin create Technology Group$")
	public static void technologygroup() throws Exception {
		try {
			Library.enterText("txt_RIAdmin_Username", "admin1@rockinterview.com", " ");
			Library.enterText("txt_RIAdmin_Password", "admin123@ri", " ");
			Library.click("btn_RIAdmin_SignIn","");
			Library.click("btn_technologies","admin navigated to addtechnology page");
			Library.click("btn_addtechnologygroup","add technology popup is open");
			Library.enterText("txt_technologygroupname", "Automation", "user entered skill ");
			Library.click("btn_add","");
			Library.validateText("txt_conformgroup", "Technology Group added successfully.","Technology Group added successfully.");
			Library.click("btn_clear","");
			Library.validateText("txt_technologygroup", "Automation","Admin created skill is displaying");
			
			Reports.pass("Successfully admin cretaed Technology Group");
			
		} catch (Exception e) {
			Reports.fail("Failed to crete technology Group", "");
		}
		
	}

		@When("^Admin create Technologyy$")
	public static void Technology1() throws Exception {
		try {
			Library.enterText("txt_RIAdmin_Username", "admin1@rockinterview.com", " ");
			Library.enterText("txt_RIAdmin_Password", "admin123@ri", "");
			Library.click("btn_RIAdmin_SignIn","");
			Library.click("btn_technologies","admin navigated to addtechnology page");
			Library.click("btn_technology","");
			Library.click("btn_addtechnology","");
			Library.enterText("txt_technologyname", "Ad Hoc Network", "");
			Library.click("btn_done","");
			Library.validateText("txt_conformtechnology", "Technology Added SuccessFully","");
			Library.click("btn_clear","");
			Library.validateText("txt_technology", "Ad Hoc Network","");
			
			Reports.pass("Successfully admin added Technology");
			
		} catch (Exception e) {
			Reports.fail("Failed to Add technology", "");
		}
		
	}
	
	@When("^Admin added skill in TechnologyGroupp$")
	public static void addskill1() throws Exception {
		try {
			Library.enterText("txt_RIAdmin_Username", "admin1@rockinterview.com", " ");
			Library.enterText("txt_RIAdmin_Password", "admin123@ri", "");
			Library.click("btn_RIAdmin_SignIn","");
			Library.click("btn_technologies","admin navigated to addtechnology page");
			Library.click("txt_technologygroup","");
			Library.click("btn_addskill","");
			Library.enterText("txt_skillname", "Ad Hoc Network", "");
			Library.click("btn_selectskill","");
			Library.click("btn_add","");
			Library.validateText("txt_conformskill", "Skill Added Successfully.","");
			Library.click("btn_clear","");
			Library.validateText("txt_technology", "Ad Hoc Network","");
			
			Reports.pass("Successfully admin added skill in technology Group");
			
		} catch (Exception e) {
			Reports.fail("Failed to Add skill in technology group", "");
		}
		
		
	}
	
	@When("^I share the admin created training$")
	public static void shareTraining() throws Exception {
		try {
			
			Library.getElement("btn_RIAdmin_Training").click();
			Library.getElement("btn_RIAdmin_Training_Admin").click();
			Thread.sleep(1000);
			Library.getElement("btn_RIAdmin_Sharetraining").click();
			Thread.sleep(1000);
			StepDefs.jsclickOnObject("btn_RIAdmin_Automatically", "", "");
			Thread.sleep(1000);
			
			
			Reports.pass("Successfully shared admin training");
			
		} catch (Exception e) {
			Reports.fail("Failed to share the admin training", "");
		}
		}

	@When("^Admin create Technology$")
	public static void Technology() throws Exception {
		try {
			Library.enterText("txt_RIAdmin_Username", "admin1@rockinterview.com", " ");
			Library.enterText("txt_RIAdmin_Password", "admin123@ri", "");
			Library.click("btn_RIAdmin_SignIn","");
			Library.click("btn_technologies", "admin navigated to addtechnology page");
			Library.click("btn_technology", "");
			Library.click("btn_addtechnology", "");
			randomtext_technology = "Ad Hoc Networkkk " + Library.randomString(3);
			Library.enterText("txt_technologyname", randomtext_technology, "");
			Library.click("btn_done", "");
			Library.validateText("txt_conformtechnology", "Technology Added SuccessFully", "");
			Library.click("btn_clear", "");
			Library.getElement("txt_tech_searchToFilter").sendKeys(randomtext_technology);
			Library.validateText("txt_technology", randomtext_technology, "");

			Reports.pass("Successfully admin added Technology");

		} catch (Exception e) {
			Reports.fail("Failed to Add technology", "");
		}

	}

     @When("^Admin added skill in Technology Group$")
	 public static void addskill() throws Exception {
		try {
//			Library.enterText("txt_RIAdmin_Username", "admin1@rockinterview.com", " ");
//			Library.enterText("txt_RIAdmin_Password", "admin123@ri", "");
//			Library.click("btn_RIAdmin_SignIn","");
			Library.click("btn_technologies", "admin navigated to addtechnology page");

			Thread.sleep(3000);
			Library.click("txt_tech_addTechGrp", "");
			Library.enterText("txt_tech_addTechGrp_title", randomtext_technology, "");
//			Library.enterText("txt_tech_addTechGrp_title", "randomtext", "");
			Library.click("btn_add", "");
			Thread.sleep(3000);
			Library.click("btn_clear", "");

//			Library.click("btn_chat_PlusIcon", "");
			driver.findElement(By.xpath("//*[contains(text(),\"" + randomtext_technology + "\")]")).click();
			Library.click("btn_addskill", "");
			Library.enterText("txt_skillname", randomtext_technology, "");
			Library.click("btn_selectskill", "");
			Library.click("btn_add", "");
			Library.validateText("txt_conformskill", "Skill Added Successfully.", "");
			Library.click("btn_clear", "");
			Library.validateText("txt_technology", randomtext_technology, "");

			Reports.pass("Successfully admin added skill in technology Group");

		} catch (Exception e) {
			Reports.fail("Failed to Add skill in technology group", "");
		}

	}

    @When("^Admin add sub technolgy in Technology Group$")
	public static void addSubTechAndSkill() throws Exception {
		try {

			Library.click("btn_technologies", "admin navigated to addtechnology page");
//			Library.click("txt_technologygroup", "");
			Thread.sleep(2000);
			driver.findElement(By.xpath("//*[contains(text(),\"" + randomtext_technology + "\")]")).click();
			Library.click("btn_tech_subTech", "");
//			String randomtext = Library.randomString(4);
			Library.enterText("txt_tech_subTechtitle", randomtext_technology, "");
			Library.enterText("txt_tech_subtechskill", randomtext_technology, "");
			Library.click("btn_selectskill", "");

			Library.click("btn_add", "");
			Library.validateText("txt_tech_addedToast", "Sub Technology Group added successfully.", "");
			Library.click("btn_clear", "");
			Library.validateText("txt_technology", randomtext_technology, "");

			Reports.pass("Successfully admin added sub technology in technology Group");

		} catch (Exception e) {
			Reports.fail("Failed to add sub technology in technology group", "");
		}

	}

    @When("^Admin to expand and collapse technolgy in Technology Group$")
	public static void expandAndCollapseTech() throws Exception {
		try {

			Library.click("btn_technologies", "admin navigated to addtechnology page");
			Thread.sleep(2000);

			Library.click("btn_chat_PlusIcon", "");
			Thread.sleep(1000);
			Library.click("btn_tech_MinusIcon", "");
			Thread.sleep(1000);

			Reports.pass("Successfully to expanded and collapsed technolgy in Technology Group");

		} catch (Exception e) {
			Reports.fail("Failed to expand and collapse technolgy in Technology Group", "");
		}

	}

	@When("^Admin edit the sub technolgy and skill in Technology Group$")
	public static void editSubTechAndSkill() throws Exception {
		try {

			Library.click("btn_technologies", "admin navigated to addtechnology page");
			Thread.sleep(2000);
//			Library.click("txt_technologygroup", "");
			driver.findElement(By.xpath("//*[contains(text(),\"" + randomtext_technology + "\")]")).click();
			Library.click("btn_tech_editIcon", "");

//			String randomtext = Library.randomString(3);
			Library.enterText("txt_tech_subTechtitle", randomtext_technology, "");
			Library.enterText("txt_tech_subtechskill", randomtext_technology, "");
			Library.click("btn_selectskill", "");
			Library.enterText("txt_tech_subtechskill", "ABAP", "");
			Library.click("btn_selectskill", "");

			Library.click("btn_REAdmin_Chat_Save", "");
			Library.validateText("txt_tech_edit_toast", "Edited Sub technology group successfully", "");
			Library.click("btn_clear", "");
			Library.validateText("txt_technology", randomtext_technology, "");

			Reports.pass("Successfully admin edited sub technology and skill in technology Group");

		} catch (Exception e) {
			Reports.fail("Failed to edit sub technology and skill in technology group", "");
		}

	}

	@When("^Admin delete the sub technolgy in Technology Group$")
	public static void deleteSubTechAndSkill() throws Exception {
		try {

			Library.click("btn_technologies", "admin navigated to addtechnology page");
//			Library.click("txt_technologygroup", "");
			Thread.sleep(2000);
			driver.findElement(By.xpath("//*[contains(text(),\"" + randomtext_technology + "\")]")).click();
			Library.click("btn_tech_DeleteIcon", "");

			Library.click("clk_REAdmin_PostAJob_Approval_Popup_yes", "");

			Library.validateText("txt_tech_delete_toast", "Sub Technology deleted successfully", "");
			Library.click("btn_clear", "");

			Reports.pass("Successfully admin deleted sub technology in technology Group");

		} catch (Exception e) {
			Reports.fail("Failed to delete sub technology in technology group", "");
		}

	}

	@When("^Admin delete the technolgy in Technology Group$")
	public static void deleteTechAndSkill() throws Exception {
		try {

			Library.click("btn_technologies", "admin navigated to addtechnology page");
			Library.click("btn_Main_grp_tech_DeleteIcon", "");

			Library.click("clk_techgroup_Approval_Popup_yes", "");

			Library.validateText("txt_tech_addTechGrp_deleted_toast", "Technology Group Deleted Successfully", "");
			Library.click("btn_clear", "");

			Reports.pass("Successfully admin deleted technology in technology Group");

		} catch (Exception e) {
			Reports.fail("Failed to delete technology in technology group", "");
		}

	}

	@When("^Admin delete the skill in Technology Group$")
	public static void deleteSkill() throws Exception {
		try {

			Library.click("btn_technologies", "admin navigated to addtechnology page");
			Thread.sleep(2000);
//			Library.click("txt_technologygroup", "");
			driver.findElement(By.xpath("//*[contains(text(),\"" + randomtext_technology + "\")]")).click();

			Library.click("btn_tech_DeleteIcon_skill", "");

			Library.click("clk_REAdmin_PostAJob_Approval_Popup_yes", "");

			Library.validateText("txt_tech_skill_deleted_toast", "Skill Deleted Successfully", "");
			Library.click("btn_clear", "");

			Reports.pass("Successfully admin deleted skill in technology Group");

		} catch (Exception e) {
			Reports.fail("Failed to delete skill in technology group", "");
		}

	}

	@When("^I select the (.*) profile side menu from admin$")
	public static void selectJsAndINTPrfileSideMenu(String user) throws Exception {
		try {
			Thread.sleep(1000);
			Library.getElement("btn_admin_Profiles_tab").click();
			if (user.equalsIgnoreCase("JS")) {

				Library.getElement("btn_admin_JS_tab").click();
			} else if (user.equalsIgnoreCase("INT")) {
				
				Thread.sleep(1000);
				Library.getElement("btn_admin_interviewer_tab").click();

			}

			Thread.sleep(2000);

			Reports.pass("User navigated "+user+" profile side menu from admin");

		} catch (Exception e) {
			Reports.fail("Failed to navigate "+user+" profile side menu from admin", "");
		}

	}
	
	@Then("^^I verify the role type field in JS profile page$")
    public static void verifyUserRoleTypeFromAdmin() throws Exception {
		try {
			Thread.sleep(1000);
			Library.getElement("btn_profile_roleType").click();
			String roleType=Library.getElement("txt_profile_roleType_options").getText();
			
			String[] split_roletype=roleType.split("\n");
			System.out.println(split_roletype[0]);
			String[] roletype_options= {"All","Rejected","Requested"};
			for(int i=0;i<roletype_options.length;i++) {
				
				if(split_roletype[i].contentEquals(roletype_options[i])) {
					
					Reports.pass("Role type field displayed as : "+split_roletype[i]);
					
				}else {
					Reports.fail("Role type fields are not displaying", null);
					break;
				}
				
			}
			Thread.sleep(2000);
			
			
		} catch (Exception e) {
			Reports.fail("Role type fields are not displaying", null);
		}
		}
	
	@When("^Admin Approve and Complete the training$")
	public static void Approvetheinterviewertraining() throws Throwable {
		try {
           
			Library.getElement("btn_RIAdmin_Training").click();
			String Intnumber =AppData.getProperty("staticINTnumber");
			Library.getElement("txt_admin_TrainingSearch").sendKeys(Intnumber);
			Library.click("ApproveMentorTraining", "");
			Library.getElement("Confirm_Yes").click();
//			Library.validateText("toast_Training_Approved", "Training approved successfully", "");
			Reports.pass("user should able to view the filter values");
		}
			
    catch (Exception e) {
			
			Reports.fail("Failed to view the 'filtervalues'", e.getMessage());
		}
	}
    
	@When("^I Inprogress the training from Admin$")
	public static void Inprogressthetraining() throws Throwable {
		try {
			
			Library.click("btn_RIAdmin_Training", "");
			String Intnumber =AppData.getProperty("staticINTnumber");
			Library.getElement("txt_admin_TrainingSearch").sendKeys(Intnumber);
			Library.click("clk_inprogress", "");
//			Library.click("clk_complete ", "");
			Thread.sleep(2000);
			Reports.pass("Successfully admin inprogress the training");
		}catch(Exception e) {
			Reports.fail("failed to inprogress the training", e.getMessage());
		}
	}
	@When("^I complete the training from Admin$")
	public static void Completethetraining() throws Throwable {
		try {
			
			Library.click("btn_RIAdmin_Training", "");
			String Intnumber =AppData.getProperty("staticINTnumber");
			Library.getElement("txt_admin_TrainingSearch").sendKeys(Intnumber);
            Library.click("clk_complete ", "");
			Library.click("clk_complete_Yes ", "");
			Thread.sleep(2000);
			Reports.pass("Successfully admin inprogress the training");
		}catch(Exception e) {
			Reports.fail("failed to inprogress the training", e.getMessage());
		}
	}
}
