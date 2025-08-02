package com.pack.peddledigitals.stepdefs;

import java.io.IOException;

import org.openqa.selenium.WebElement;

import com.pack.peddledigitals.libraries.Library;
import com.pack.peddledigitals.utils.Reports;

import cucumber.api.java.en.When;


public class completed {
	
	
	
	public static void interview() throws IOException {
		
		try {
			Library.enterText("txt_RIAdmin_Username", "admin1@rockinterview.com", " ");
			Library.enterText("txt_RIAdmin_Password", "admin123@ri", " ");
			Library.click("btn_RIAdmin_SignIn","");
			Library.click("btn_admin_interviews","");
			Library.enterText("txt_Admin_Interviews_search", "8904283666", " ");
			Library.click("btn_interview_search","");
			Library.click("btn_INT_alarm","");
			Library.enterText("earch_Int_Admin", "7794969383", " ");
			Library.click("btn_interviewer_search","");
			Library.click("btn_Interview_interviewer","");
			Library.click("clk_FP_Video_yes1","");
			Library.validateText("txt_Success_popup_header1", "Interview is scheduled successfully.","");
			Library.click("btn_Int_popup_close","");
			Library.click("btn_CompletedInterview","");
			Library.enterText("txt_ModeOfInterview", "Telephonic", " ");
			Library.enterText("txt_IntervieweDuration", "45", " ");
			Library.click("btn_RelevantExp","");
			Library.click("btn_RelevantExp_value","");
			Library.click("btn_readyofInterview_yes","");
			Library.enterText("txt_areacovered", "Automation Testing Purpose", " ");
			Library.enterText("txt_projects", "Project descriptions provide the following details to the applicants: the problem the project will address$ a set of goals for the project$ the overall objectives for the project$ as well as a project plan that describes the activities the members will undertake.", " ");
			Library.enterText("txt_additionalComments", "Automation Testing Purpose", " ");
			Library.click("btn_CI_Save","");
			Library.validateText("txt_Success_popup_header2", "Completed Interview Successfully.","");
			Library.click("btn_Int_popup_close","");
			Reports.pass("Successfully Admin Complted the Interview");
			}
       catch (Exception e) {
    	   Reports.fail("Unable to Admin complete the Interview", e.getMessage());
		    }
	}
	}
        

