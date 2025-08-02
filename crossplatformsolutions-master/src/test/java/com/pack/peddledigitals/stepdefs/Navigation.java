package com.pack.peddledigitals.stepdefs;

import java.io.IOException;

import org.openqa.selenium.WebElement;

import com.pack.peddledigitals.libraries.Library;
import com.pack.peddledigitals.utils.Reports;
import com.pack.peddledigitals.utils.TestDataReader;

import cucumber.api.java.en.When;
import io.appium.java_client.android.AndroidDriver;

@SuppressWarnings("unused")
public class Navigation{
	@When("^I Navigate to all pages from RockHiring Id page$")
	public static void mobilelogin(String user) throws Throwable {
		
		try {
			Library.getElement("btn_menu").click();
			Library.getElement("btn_menu_RockHiringID").click();
			Library.getElement("btn_menu").click();
			Library.getElement("clk_VideoResume").click();
			Library.getElement("btn_menu").click();
			Library.getElement("btn_menu_RockHiringID").click();
			Library.getElement("btn_menu").click();
			Library.getElement("clk_SetupInterview").click();
			Library.getElement("btn_menu").click();
			Library.getElement("btn_menu_RockHiringID").click();
			Library.getElement("btn_menu").click();
			Library.getElement("btn_menu_RockHiringID").click();
			Library.getElement("btn_menu").click();
			Library.getElement("clk_Jobs").click();
			Library.getElement("btn_menu").click();
			Library.getElement("btn_menu_RockHiringID").click();
			Library.getElement("btn_menu").click();
			Library.getElement("clk_Trainings").click();
			Library.getElement("btn_menu").click();
			Library.getElement("btn_menu_RockHiringID").click();
			Library.getElement("clk_Interviews").click();
			Library.getElement("btn_menu").click();
			Library.getElement("btn_menu_RockHiringID").click();
			Library.getElement("btn_menu").click();
			Library.getElement("clk_Membership").click();
			Library.getElement("btn_menu").click();
			Library.getElement("btn_menu_RockHiringID").click();
			Library.getElement("btn_menu").click();
			Library.getElement("clk_BecomeMentor").click();
			Library.getElement("btn_menu").click();
			Library.getElement("clk_Settings").click();
			Library.getElement("btn_menu").click();
			Library.getElement("clk_BecomeMentor").click();
			Library.getElement("btn_menu").click();
			Library.getElement("clk_FAQ").click();
			Library.getElement("btn_menu").click();
			Library.getElement("clk_BecomeMentor").click();
			Library.getElement("btn_menu").click();
			Library.getElement("clk_RateUs").click();
			Library.getElement("btn_menu").click();
			Library.getElement("clk_BecomeMentor").click();
			Library.getElement("btn_menu").click();
			Library.getElement("clk_InviteFriend").click();
			Library.getElement("btn_menu").click();
			Library.getElement("clk_BecomeMentor").click();
			Library.getElement("btn_menu").click();
			Library.getElement("clk_VideoImage").click();
			Library.getElement("btn_menu").click();
			Library.getElement("clk_BecomeMentor").click();
			Library.getElement("btn_menu").click();
			Library.getElement("clk_editimage").click();
			Library.getElement("btn_menu").click();
			Library.getElement("clk_BecomeMentor").click();
			Reports.pass("User successfully Navigated to all Pages from Hire id page");
		}
			
		catch (Exception e3) {
			Reports.fail("User Unable to Navigate", "");
		}
	
	
}
}