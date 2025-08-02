package com.pack.peddledigitals.stepdefs;

import java.io.IOException;

import org.openqa.selenium.WebElement;

import com.pack.peddledigitals.libraries.Library;
import com.pack.peddledigitals.utils.Reports;

import cucumber.api.java.en.When;

@SuppressWarnings("unused")
public class registrationsearch{
	
	@When("^I search for jobseeker by registration ")
public static void interview() throws IOException {
		
		try {
		
			Library.enterText("txt_RIAdmin_Username", "admin1@rockinterview.com", " ");
			Library.enterText("txt_RIAdmin_Password", "admin123@ri", " ");
			Library.click("btn_RIAdmin_SignIn","");
			Library.click("admin_profile","");
			Library.click("admin_jobseeker","");
			
			
			
			Reports.pass("Successfully Admin Complted the Interview");
			}
       catch (Exception e) {
    	   Reports.fail("Unable to Admin complete the Interview", e.getMessage());
		    }
	}
	}
        

