package com.pack.peddledigitals.stepdefs;

import java.io.IOException;
import java.util.Calendar;
import java.util.Date;

import org.openqa.selenium.By;

import com.pack.peddledigitals.stepdefs.SetupInterview;
import com.pack.peddledigitals.stepdefs.StepDefs;
import com.pack.peddledigitals.libraries.Library;
import com.pack.peddledigitals.utils.Reports;

import cucumber.api.java.en.Then;
import cucumber.api.java.en.When;

public class Access {
	
	@When("^I Select the webpayment$")
	public static void webPayment() throws Throwable {
		try {
			
			Thread.sleep(1000);
			StepDefs.enterIntoIframe();
			Library.enterText("txt_MobileNo_payment", "9876543210","");
			Library.enterText("txt_EmaiId_payment", "testing@ri.com","");
			Library.click("btn_Proced_payment", "");
			StepDefs.enterIntoIframe();
			Thread.sleep(1000);
			Library.click("lnk_Methodtype", "");
			Library.click("btn_Bank_Select", "");
			Library.click("btn_Proced_payment", "");
			
			Thread.sleep(2000);
			
			Reports.pass("Filled all payment details");
		}catch(Exception e) {
			Reports.fail("Unable to fill payment details", e.getMessage());
		}
	}
	
	
	
	@When("^I Select the payment")
	public static void payment() throws IOException {
		try {
			Library.click("btn_Payment_Razorpay","");
			Library.enterText("txt_payment_email", "ss@ri.com","");
			Library.click("btn_NetBanking_Pay","");
			Library.click("btn_payment_UPI","");
			Library.enterText("txt_payment_upiID", "8179345235@sbi","");
			Library.click("btn_NetBanking_Pay","");
			Thread.sleep(5000);
			Reports.pass("Payment successfully done");
		}
		
		catch (Exception e) {
			
			Reports.fail("Transaction is failed", e.getMessage());
		}
	}

	
		
		@When("^I Select the emppayment$")
		public static void Emppayment() throws Throwable {
			try {
				
				Thread.sleep(1000);
				StepDefs.enterIntoIframe();
				Library.enterText("txt_MobileNo_payment", "9876543210","");
				Library.enterText("txt_EmaiId_payment", "testing@ri.com","");
				Library.click("btn_Proced_payment", "");
				StepDefs.enterIntoIframe();
				Thread.sleep(1000);
				Library.click("lnk_Methodtype", "");
				Library.click("btn_Bank_Select", "");
				Library.click("btn_Proced_payment", "");
				
				Thread.sleep(2000);
				
				Reports.pass("Filled all payment details");
			}catch(Exception e) {
				Reports.fail("Unable to fill payment details", e.getMessage());
			}
		}

	/*
	 * 
	 * ROCK ENTERPRISE SIGN IN
	 * 
	 */
	
	public static void reSignin() throws IOException {
		try {
			
			Library.enterText("txt_SignIN_Username", "Sai.p@rockinterview.in","");
			Library.enterText("txt_SignIN_Password", "Satyasai@123","");
			Library.click("clk_SignINButton","");
			
			Reports.pass("Employer successfully logged in");
			
		}
		
		catch (Exception e) {
			
			Reports.fail("Unable to sign in", e.getMessage());
		}
	}
	
	/*
	 * 
	 * Select Date from the WebApp calendar 
	 * 
	 */

	public static void selectDateFromcalader() throws Exception {
		try {
			Library.getElement("btn_SetUp_Date").click();
			Library.getElement("btn_SE_FP_Date_NextMonth").click();
			Library.getElement("clk_Findprofiles_SI_CalenderDate").click();
//			Library.click("clk_Findprofiles_SI_CalenderDate", "");
			Thread.sleep(2000);
			Library.click("btn_usermenu", "");
//			Thread.sleep(5000);
			String date=Library.getElement("txxt_SetupInterview_Date").getText();
//			Library.getElement("btn_SI_Paid_date").click();
			Thread.sleep(1000);
			SetupInterview.selectInterviewTime("btn_SI_Paid_date", "btn_scheduleinterview", "txt_interview_toast_error");
			
//			Thread.sleep(5000);
//			Library.getElement("btn_ScheduleInterview").click();
			
			Reports.pass("Successfully selected Date as : "+date);
			
		}catch(Exception e) {
			Reports.fail("Failed to select the date", "");
		}
		
	}
	
	

	
	
	/*
	 * 
	 * Transactions Success or Fail 
	 * 
	 */
	
	@When("^I Select the (.*) button$")
	public static void webtransactionSuccessorFail(String payment) throws Throwable {
		try {
			if(payment.equalsIgnoreCase("Success")) {
				StepDefs.SwitchToNewWindow("btn_Success_payment", "", "");
				Thread.sleep(1000);
//				Library.validateText("txt_training_registered", "Registered", "");
				Reports.pass("payment successfully done");
				
			}else if(payment.equalsIgnoreCase("Failure")) {
				StepDefs.SwitchToNewWindow("btn_failure_payment", "", "");
				Thread.sleep(1000);
//				Library.validateText("txt_training_registered", "Registered", "");
				Reports.pass("payment has failed");
			
			}
			
			
		}catch(Exception e) {
			Reports.fail("Transaction failed", e.getMessage());
		}
	}
	

	public static void selectDateFromMobilapp() throws Exception {
		try {
			Library.getElement("btn_ssetup_calender").click();

			Calendar calendar = Calendar.getInstance();
			calendar.add(Calendar.MONTH, 1);
			Date str = calendar.getTime();
			String mydate = str.toString();
			String[] splited = mydate.split("\\s+");

			String object = "//android.widget.Button[contains(@text,'" + splited[1] + "')]";

			Library.waitForElementExist(By.xpath(object), 120).click();

			Library.getElement("btn_Mobile_setupInterview_Time_done").click();


			Thread.sleep(1000);
			
			SetupInterview.selectInterviewTime("btn_ssetupInterview_time_mobile", "btn_training_next", "txt_Mobile_setupInterview_time_errortoast");
			
//			String date = Library.getElement("txt_Mobile_setupInterview_selecteddate").getText();
//			Reports.pass("Successfully selected Date and time as : " + date);

			Library.getElement("btn_Interview_confirmation").click();
			Reports.pass("Selected schedule interview button from interview confirmation page");
			
		} catch (Exception e) {
			Reports.fail("Failed to select the date", "");
		}

	}
	
	@When("^I upload my profile video name as (.*)$")
	public static void profileVideo(String name) throws Throwable {
		try {
			Library.click("btn_menu", "");
			Library.click("btn_MyvideosMenu", "");
			try {
				Library.getElement("btn_Myvideo_Plus").click();
				Library.getElement("btn_myvideos_options_camera").click();
				Library.getElement("btn_video_permission_Allow").click();
				
				Reports.pass("Successfully selected ALLOW button from the access popup");
				recordVideowithPermission(name);
			} catch (Exception e) {
				try {
					Library.getElement("btn_Myvideo_Plus").click();
					Reports.pass("Successfully selected video + button from the middle of the page");
					secondrecordVideo(name);
					
				} catch (Exception e2) {
					try {
						Library.getElement("btn_training_Plusbutton").click();
						Reports.pass("Successfully selected video + button from the bottom of the right corner");
						secondrecordVideo(name);
		
					} catch (Exception e3) {

						Reports.fail("Unable to record video", e3.getMessage());
					}
				}
			}
		} catch (Exception e2) {

			Reports.fail("Unable to record video", e2.getMessage());
		}
	}

	public static void recordVideowithPermission(String name) throws Throwable {
		try {
			
			
			Library.getElement("btn_camera_shutter").click();
			Thread.sleep(10000);
			Library.getElement("btn_camera_shutter").click();
			Reports.pass("Successfully video recorded");
			Library.getElement("btn_cameravideo_Save").click();
			Library.getElement("txt_Videoname").sendKeys(name);
			Library.getElement("btn_video_Save").click();
			Library.getElement("btn_video_permission_Allow").click();
			Thread.sleep(5000);
			Reports.pass("Successfully recorded video has saved : "+name);
			
		} catch (Exception e) {

			Reports.fail("Unable to record video", e.getMessage());
		}
	}
	
	
	public static void secondrecordVideo(String name) throws Throwable {
		try {
			Library.getElement("btn_myvideos_options_camera").click();				
			Library.getElement("btn_camera_shutter").click();
			Thread.sleep(10000);
			Library.getElement("btn_camera_shutter").click();
			Reports.pass("Successfully video recorded");
			Library.getElement("btn_cameravideo_Save").click();
			Library.getElement("txt_Videoname").sendKeys(name);
			Library.getElement("btn_video_Save").click();
			Thread.sleep(5000);
			Reports.pass("Successfully recorded video has saved : "+name);
			
		} catch (Exception e) {
			
			Reports.fail("Unable to record video", e.getMessage());
		}
	}
	
	
	@When("^I play the recorded video$")
	public static void playRecordedVideo() throws Throwable {
		try {
			Library.getElement("btn_video_play").click();				
			
			Thread.sleep(16000);
			
			Reports.pass("Recorded video has played");
			
		} catch (Exception e) {
			
			Reports.fail("Unable to play recorded video", e.getMessage());
		}
	}
	
	
	
//	@When("^I invite the friends through gmail$")
//	public static void inviteFriendsThrooughMail() throws Throwable {
//		try {
//			
//			
//			Library.getElement("btn_invitefriend").click();
//			Library.getElement("btn_trainingshare_gmail").click();
//			StepDefs.enterText("txt_gmail_recipient", "Sai.p@rockinterview.in","");
//			Library.getElement("btn_gmail_send").click();
//			
//			
//			Thread.sleep(2000);
//			Reports.pass("Successfully user sent mail");
//			
//			
//		} catch (Exception e) {
//			
//			Reports.fail("Failed to invite the friends", e.getMessage());
//		}
//	}
	
	
	
}
