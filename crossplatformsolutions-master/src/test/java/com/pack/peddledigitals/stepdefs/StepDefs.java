package com.pack.peddledigitals.stepdefs;

import static com.pack.peddledigitals.runner.FeatureExtractor.featureEndPoints;
import static com.pack.peddledigitals.stepdefs.StepDefs.driver;

import java.awt.Toolkit;
import java.awt.datatransfer.DataFlavor;
import java.io.File;
import java.io.IOException;
import java.util.Map;
import java.util.TreeMap;
import java.util.logging.Logger;

import org.apache.commons.lang3.StringUtils;
import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.PageLoadStrategy;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.touch.TouchActions;
import org.openqa.selenium.remote.RemoteWebDriver;

import com.pack.peddledigitals.stepdefs.StepDefs;
import com.pack.peddledigitals.drivers.DriverBase;
import com.pack.peddledigitals.drivers.DriverType;
import com.pack.peddledigitals.libraries.Library;
import com.pack.peddledigitals.utils.AppData;
import com.pack.peddledigitals.utils.DatabaseUtil;
import com.pack.peddledigitals.utils.EmailUtil;
import com.pack.peddledigitals.utils.Reports;
import com.pack.peddledigitals.utils.TestDataReader;

import cucumber.api.Scenario;
import cucumber.api.java.After;
import cucumber.api.java.Before;
import cucumber.api.java.en.Given;
import cucumber.api.java.en.Then;
import cucumber.api.java.en.When;
import io.appium.java_client.TouchAction;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.AndroidKeyCode;
import io.appium.java_client.android.AndroidTouchAction;
import io.appium.java_client.android.PushesFiles;
import io.appium.java_client.android.nativekey.AndroidKey;
import io.appium.java_client.android.nativekey.KeyEvent;
import io.appium.java_client.android.nativekey.PressesKey;
import io.appium.java_client.touch.LongPressOptions;

/**
 * The Class StepDefs.
 */
public class StepDefs {

	/** The logger. */
	public static Logger logger = Logger.getLogger(StepDefs.class.getName());

	/** The driver. */
	public static WebDriver driver;
	
	public static WebDriver lastSessionDriver;

	/** The report name. */
	public static String reportName;

	/** The client with end point. */
	public static String clientWithEpId = "";

	/** The feature map. */
	public static TreeMap<String, Integer> featureMap = new TreeMap<>();

	/** The skip test. */
	public boolean skipTest;

	public static boolean testNGRunner = false;

	/** The skip next iteration. */
	public static boolean skipNextIteration = false;

	/** The scenario. */
	public Scenario scenario;

	/** The exception. */
	public static String exception;

	/** The dynamic map. */
	public static Map<String, String> dynamicMap = null;

	/**
	 * Sets the up.
	 * 
	 * @param scenario the new up
	 * @throws Exception 
	 * @throws Throwable   the throwable
	 */
	
//	static String launchapp ;
	@Before
	public void setUp(Scenario scenario) throws Exception {
		this.scenario = scenario;
		try {
			initialSetUp(scenario);
		} catch (Exception e) {
			if (!StringUtils.equals(e.getMessage(), "TestCase Ran as Cucumber Feature with ((Client))")) {
				Reports.fail("Unable to Launch the Application.", e.getMessage());
			}
			Assert.fail();
		}
		if(!StringUtils.equalsIgnoreCase(AppData.properties.getProperty("applicationType"), "MOBILE APP")) {
			driver = DriverBase.getDriver();
		}
	}

	
	
	/**
	 * Tear down.
	 * 
	 * @param scenario the scenario
	 * @throws Throwable the throwable
	 */
	@After
	public void tearDown(Scenario scenario) throws Throwable {
//		System.out.println("Driver Quit");
			Library.quitDriver();
			if (!StringUtils.equals("report-summary", reportName) && !skipTest) {
				Reports.finishTest();
			}
			if (StringUtils.contains(scenario.getName(), "&&") && scenario.isFailed()) {
				skipNextIteration = true;
			}
	}

	/**
	 * Initial set up.
	 * 
	 * @param scenario the scenario
	 * @throws Exception the exception
	 */
	private void initialSetUp(Scenario scenario) throws Exception {
		String featureName = Library.getFeatureFileName(scenario);
		String scenarioTitle = "";
		String iterationFor = "";
		int index = 0;
		clientWithEpId = "";

		if (!testNGRunner && StringUtils.containsIgnoreCase(featureName, "((client))")) {
			Reports.startTest(featureName.split("-")[0].trim(), "Feature Name : " + featureName.replace("-", " "));
			Reports.fail("Feature file execution failed for scenario: " + scenario.getName(),
					"Desired Client value should be mentioned like ((abc)), when Test Scenarios are Ruuning as Cucumber Feature, Placeholder ((Client)) should be mentioned only when test cases are running as TestNG Test");
			throw new Exception("TestCase Ran as Cucumber Feature with ((Client))");
		}

		if (StringUtils.containsIgnoreCase(featureName, "((")) {
			scenarioTitle = StringUtils.contains(scenario.getName(), "@")
					? scenario.getName().substring(0, scenario.getName().lastIndexOf(" "))
					: scenario.getName();
			index = StringUtils.contains(scenario.getName(), "@")
					? Integer.parseInt(scenario.getName().split(scenarioTitle)[1].split("@")[0].trim())
					: 0;
			iterationFor = StringUtils.contains(scenario.getName(), "@")
					? scenario.getName().split(scenarioTitle)[1].split("@")[1].trim()
					: "";
			String endPoint = featureEndPoints.get(featureName.replace("-", " ").toUpperCase());
			if (StringUtils.isNotEmpty(endPoint)) {
				if (StringUtils.contains(scenario.getName(), "@")) {

					if (index == 1) {
						skipNextIteration = false;
						featureMap.put(scenarioTitle + "_" + endPoint,
								featureMap.get(scenarioTitle + "_" + endPoint) != null
										? featureMap.get(scenarioTitle + "_" + endPoint) + 1
										: 1);
					}
					if (skipNextIteration) {
						skipTest = true;
						Assert.fail();
					}
					clientWithEpId = featureEndPoints.get(featureName.replace("-", " ").toUpperCase())
							.split(";")[featureMap.get(scenarioTitle + "_" + endPoint) == null ? 0
									: featureMap.get(scenarioTitle + "_" + endPoint) - 1];
				} else {
					featureMap.put(scenarioTitle + "_" + endPoint,
							featureMap.get(scenarioTitle + "_" + endPoint) != null
									? featureMap.get(scenarioTitle + "_" + endPoint) + 1
									: 1);
					clientWithEpId = featureEndPoints.get(featureName.replace("-", " ").toUpperCase())
							.split(";")[featureMap.get(scenarioTitle + "_" + endPoint) - 1];
				}
			} else {
				if ((index != 1 && skipNextIteration) || StringUtils
						.equalsIgnoreCase(StringUtils.substringBetween(featureName, "((", "))"), "CLIENT")) {
					skipTest = true;
					Assert.fail();
				}
				String clientName = StringUtils.substringBetween(featureName, "((", "))");
				clientWithEpId = DatabaseUtil.getTopClientWithEpId(clientName);
				reportName = StringUtils.isEmpty(reportName) ? featureName.split("-")[0].trim() : reportName;
			}
		}
		if (!StringUtils.isEmpty(clientWithEpId) && StringUtils.contains(scenario.getName(), "@")
				&& StringUtils.isEmpty(Library.getEPValue(scenario.getName(), clientWithEpId))) {
			skipTest = true;
			skipNextIteration = true;
			Assert.fail();
		} else {
			if (StringUtils.isEmpty(reportName)) {
				reportName = featureName.split("-")[0].trim();
			}
		}
		Reports.startTest(reportName,
				"Feature Name : " + featureName.replace("-", " ") + " | " + scenario.getName()
						+ (!StringUtils.contains(scenario.getName(), "@") ? scenarioTitle
								: (scenarioTitle + " " + index + " for " + iterationFor)));
	}
	
	
	
//	@Given("^Launching (.*) application")
//	public void launching(String type) {
//		try {
//			launchapp=type;
//		}catch(Exception e) {
//			
//		}
//	}

	@Given("^I launch the (.*) application")
	public static void launchApp(String appName) throws IOException {
//		launchapp=type;
		try {
			logger.info("Launch Application: " + appName);
//			initialSetUp(scenario);
			driver = DriverBase.getDriver();
			Reports.pass("Successfully launched the application " + appName);
		} catch (Exception e) {
			e.printStackTrace();
			if (!StringUtils.equals(e.getMessage(), "TestCase Ran as Cucumber Feature with ((Client))")) {
				Reports.fail("Unable to Launch the Application.", e.getMessage());
			}
			Assert.fail();
		}
	}
	
	@Given("^I Relaunch the (.*) application")
	public void relaunch(String appName) throws IOException {
		try {
			logger.info("Launch Application: " + appName);
			initialSetUp(scenario);
//			driver.findElement(By.xpath("//android.widget.Button[contains(@text,'menu')]")).click();
//			driver.findElement(By.xpath("(//android.view.View[contains(@text,'Dashboard')])[1]")).click();
//			driver = DriverBase.getDriver();
//			Reports.pass("Successfully launched the application " + appName);
		} catch (Exception e) {
//			e.printStackTrace();
//			if (!StringUtils.equals(e.getMessage(), "TestCase Ran as Cucumber Feature with ((Client))")) {
//				Reports.fail("Unable to Launch the Application.", e.getMessage());
//			}
//			Assert.fail();
		}
	}

	/**
	 * Navigate to url.
	 * 
	 * @param page the page
	 * @throws IOException Signals that an I/O exception has occurred.
	 */

	@Given("^I Navigate to RockEnterprise Page$")
	public static void navigateToUrl() throws IOException {
		try {
			lastSessionDriver = driver;
			driver = DriverType.valueOf("CHROME").getWebDriverObject();
			logger.info("Navigate to RockEnterprise page");
			ChromeOptions options = new ChromeOptions();
			options.setPageLoadStrategy(PageLoadStrategy.EAGER);
			driver.get(AppData.getProperty("appUrl"));
			driver.manage().window().maximize();
			String currentUrl = driver.getCurrentUrl();
			String pageTitle=driver.getTitle();
			if(pageTitle.equalsIgnoreCase("AI-Driven Recruitment Automation and Reskilling Platform")) {
//			if (StringUtils.equals(currentUrl, AppData.getProperty("appUrl"))) {
				Reports.pass("Rock Enterprise application successfully launched");
			} else {
				throw new Exception("Navigated to " + currentUrl);
			}
			Thread.sleep(2000);
			StepDefs.jsclickOnObject("clk_HP_broucher_closebutton","", "");
		} catch (Exception e) {
			Reports.fail("Unable to Launch the browser or navigate to the desired url.", e.getMessage());
//			Assert.fail();
		}
	}
	
	
	@Given("^I open the RI Admin Page$")
	public static void riAdmin() throws Throwable {
		try {
			
			StepDefs.switchToWeb();
			
			ChromeOptions options = new ChromeOptions();
			options.setPageLoadStrategy(PageLoadStrategy.EAGER);

			driver.get("http://riadmin-qa.s3-website.ap-south-1.amazonaws.com/#/sessions/signin");
			driver.manage().window().maximize();
			Library.login();
		} catch (Exception e) {
			Reports.fail("Unable to Launch the browser or navigate to the desired url.", e.getMessage());
//			Assert.fail();
		}
	}
	@Given("^I Navigates to (.*) Page$")
	public void navigatetoriadmin(String page) throws IOException {
		try {
			logger.info("Launch to " + page);
			ChromeOptions options = new ChromeOptions();
			options.setPageLoadStrategy(PageLoadStrategy.EAGER);
			driver.get(AppData.getProperty("riadmin"));
			driver.manage().window().maximize();
			String currentUrl = driver.getCurrentUrl();
			if (StringUtils.equals(currentUrl, AppData.getProperty("riadmin"))) {
				Reports.pass("Browser should open");
				Reports.pass("user should launch application");
				Reports.pass("user should land in home page ");
			} else {
				throw new Exception("Navigates to " + currentUrl);
			}
		} catch (Exception e) {
			Reports.fail("Unable to Launch the browser or navigate to the desired url.", e.getMessage());
//			Assert.fail();
		}
	}
	
	@When("^I wait for next step (.*) milli seconds$")
	public void waiting(int wait) throws Throwable {
		try {
			Thread.sleep(wait);
		} catch (Exception e) {

		}

	}
	




	/**
	 * Enter dynamic text.
	 * 
	 * @param object   the object
	 * @param property the property
	 */
	@When("^I Enter (.*) as (.*) then (.*)$")
	public static void enterText(String object, String property, String expected) {
		try {
			if (!StringUtils.isEmpty(TestDataReader.getProperty(property))
					&& !StringUtils.isEmpty(TestDataReader.getProperty(expected))) {
				property = TestDataReader.getProperty(property);
				System.out.println(property);
				expected = TestDataReader.getProperty(expected);
			}
			Library.enterText(object, property, expected);
		} catch (Exception e) {
//			Assert.fail();
		}
	}

//	@SuppressWarnings({ "deprecation", "rawtypes" })
	@When("^I Enter static OTP as (.*)$")
	public static void enterOTP(String user ) {
		try {
			
			String otp = user;
				for (int i = 0; i < otp.length(); i++) {
					if (i != otp.length() - 1) {
						Library.getElement("txt_EnterOTP" + (i + 1)).sendKeys("" + otp.charAt(i));
						
					} else {
						Library.getElement("txt_EnterOTP" + (i + 1)).click();
						Library.getElement("txt_EnterOTP" + (i + 1)).sendKeys("" + otp.charAt(i));
						((AndroidDriver) driver).pressKeyCode(16);
					}
				}
			
			Reports.pass("User should able to enter OTP number");
		} catch (Exception e) {
			
//			Assert.fail();
		}
	}

	/**
	 * Login.
	 * 
	 * @param userName the user name
	 * @param password the password
	 */
	@When("^I login to application with (.*),(.*)$")
	public void login(String userName, String password) {
		try {
			String dbUserName = TestDataReader.getProperty(userName);
			String dbPassword = TestDataReader.getProperty(password);
			if (!StringUtils.isEmpty(dbUserName)) {
				userName = dbUserName;
			}

			if (!StringUtils.isEmpty(dbPassword)) {
				password = dbPassword;
			}
//            Library.enterText("userName", userName);
//            Library.enterText("password", password);
//            clickOnObject("login", "button");
		} catch (Exception e) {
			Assert.fail();
		}
	}

	/**
	 * Select value.
	 * 
	 * @param object   the object
	 * @param property the property
	 */
	@When("^I Select (.*) value as (.*)$")
	public void selectValue(String object, String property) {
		try {
			String dbProperty = TestDataReader.getProperty(property);
			if (!StringUtils.isEmpty(dbProperty)) {
				property = dbProperty;
			}
			if (StringUtils.containsIgnoreCase(object, "date")) {
				Library.selectDate(object, property);
			} else {
				Library.selectByText(object, property);
			}
		} catch (Exception e) {
			Assert.fail();
		}
	}

	/**
	 * Choose options.
	 * 
	 * @param object   the object
	 * @param property the property
	 */
	@When("^I Choose (.*) value as (.*)$")
	public void chooseOptions(String object, String property) {
		try {
			String dbProperty = TestDataReader.getProperty(property);
			if (!StringUtils.isEmpty(dbProperty)) {
				property = dbProperty;
			}
			Library.chooseOptions(object, property);
		} catch (Exception e) {
			Assert.fail();
		}
	}

	/**
	 * Switch value.
	 * 
	 * @param object   the object
	 * @param property the property
	 */
	@When("^I Switch (.*) value to (.*)$")
	public void switchValue(String object, String property) {
		try {
			String dbProperty = TestDataReader.getProperty(property);
			if (!StringUtils.isEmpty(dbProperty)) {
				property = dbProperty;
			}
			Library.switchValue(object, property);
		} catch (Exception e) {
			Assert.fail();
		}
	}

	/**
	 * Select check box.
	 * 
	 * @param type   the type
	 * @param object the object
	 */
	@Given("^I (.*) (.*) checkbox$")
	public void selectCheckBox(String type, String object) {
		try {
			if (StringUtils.equals(type, "Select")) {
				Library.selectCheckBox(object);
			} else {
				Library.unSelectCheckBox(object);
			}
		} catch (Exception e) {
			Assert.fail();
		}
	}

	/**
	 * Click on object.
	 * 
	 * @param object the object
	 * @param type   the type
	 */

	@When("^I Click on (.*) (.*) then (.*)$")
	public void clickOnObject(String object, String type, String expected) throws IOException {
		try {
			if (!StringUtils.isEmpty(TestDataReader.getProperty(expected))) {
				expected = TestDataReader.getProperty(expected);
			}
			Library.click(object, expected);
		} catch (Exception e) {
//			Assert.fail();
		}
	}

	@When("^I Click from the (.*) (.*) (.*) then (.*)$")
	public void scrollAndClick(String object, String value, String type, String expected) throws IOException {
		try {
			if (!StringUtils.isEmpty(TestDataReader.getProperty(expected))) {
				expected = TestDataReader.getProperty(expected);
			}

			Library.mobileClick(object, value, expected);
		} catch (Exception e) {
//			Assert.fail();
		}
	}
	

	/**
	 * Verify object exist.
	 * 
	 * @param object the object
	 */
	@Then("^I Verify (.*) is Exist then (.*)$")
	public static void VerifyObjectExist(String object, String expected) {
		try {
			if (!StringUtils.isEmpty(TestDataReader.getProperty(expected))) {
				expected = TestDataReader.getProperty(expected);
			}
			Library.verifyStaticObjectExist(object, 60);
			if (expected.equalsIgnoreCase("")) {

			} else {
				Reports.pass(expected);
			}

		} catch (Exception e) {
//			Assert.fail();
		}
	}

	/**
	 * Verify drop down options.
	 * 
	 * @param object the object
	 * @param option the option
	 */
	@Then("^I Verify (.*) DropDown Options Contains (.*)$")
	public void VerifyDropDownOptions(String object, String option) {
		try {
			String dbOption = TestDataReader.getProperty(option);
			if (!StringUtils.isEmpty(dbOption)) {
				option = dbOption;
			}
			Library.VerifyDropDownOptions(object, option);
		} catch (Exception e) {
			Assert.fail();
		}
	}

	/**
	 * Select dropdown wth txt.
	 * 
	 * @param Object      the object
	 * @param txtToSelect the txt to select
	 * @throws Throwable the throwable
	 */
	@When("^I Select ARS (.*) as (.*)$")
	public static void selectDropdownWthTxt(String Object, String option) throws Throwable {
		try {
			logger.info("Selecting Object " + Object);
			String dbOption = TestDataReader.getProperty(option);
			if (!StringUtils.isEmpty(dbOption)) {
				option = dbOption;
			}
			Library.selectDropDownWithText(Object, option);
		} catch (Exception e) {
			Assert.fail();
		}

	}

	/**
	 * Enter text with random string.
	 * 
	 * @param object   the object
	 * @param property the property
	 */
	@When("^I input (.*) as (.*)$")

	public void enterTextWithRandomString(String object, String property) {
		try {
			String dbProperty = TestDataReader.getProperty(property);
			if (!StringUtils.isEmpty(dbProperty)) {
				property = dbProperty;
			}
			logger.info("Enter text into " + object + " as " + property);
			Library.enterTextWithRandomString(object, property);
			Reports.pass("Enter randomtext into " + object + " as " + property);
		} catch (Exception e) {
			Assert.fail();
		}
	}

	/**
	 * Validate text.
	 * 
	 * @param objectName the object name
	 * @param property   the property
	 * @throws Throwable the throwable
	 */
	
	
//	@Then("^I validate (.*) value as (.*) then (.*)$")
//	public static void validateText(String objectName, String property, String expected) throws Throwable {
//		try {
//			if (!StringUtils.isEmpty(TestDataReader.getProperty(property))
//					&& !StringUtils.isEmpty(TestDataReader.getProperty(expected))) {
//				property = TestDataReader.getProperty(property);
//				expected = TestDataReader.getProperty(expected);
//			}
//			logger.info("validate text " + objectName + " as " + property);
//
//			String totalRisk_Actval = Library.getElement(objectName).getText();
//			if (totalRisk_Actval.startsWith(property)) {
////				Reports.pass(expected);
//				if (expected.equalsIgnoreCase("")) {
//
//				} else {
//					Reports.pass(expected);
//				}
//			} else {
//				exception = "Text validation fails " + objectName + " as " + property;
//				Reports.fail("Expected result:" + expected + "<br/>" + "Actual result  :" + property + " is displaying",
//						null);
//			}
//
//		} catch (Exception e) {
//			exception = "Text validation fails " + objectName + " as " + property;
//			Reports.fail(property, null);
//		}
//	}
	
	
	@Then("^I validate (.*) value as (.*) then (.*)$")
	public void validateText(String objectName, String property, String expected) throws Throwable {
	try {
	if (!StringUtils.isEmpty(TestDataReader.getProperty(property))
	&& !StringUtils.isEmpty(TestDataReader.getProperty(expected))) {
	property = TestDataReader.getProperty(property);
	expected = TestDataReader.getProperty(expected);

	}
	Library.validateText(objectName, property, expected);

	} catch (Exception e) {
	exception = "Text validation fails " + objectName + " as " + property;
	// Assert.fail(exception);
	}
	}

	
	/**
	 * 
	 * Text Validation
	 */
//	@Then("^I validate (.*) then (.*)")
//	public void validate(String objectName, String expected) {
//		try {
//			if ( !StringUtils.isEmpty(TestDataReader.getProperty(expected))) {
//				
//				expected = TestDataReader.getProperty(expected);
//			}
//			
//			Library.validate(objectName, expected);
//			
//		}catch(Exception e){
//			
//		}
//	}

	/**
	 * Select option.
	 * 
	 * @param object   the object
	 * @param property the property
	 */
	@When("^I Select (.*) option as (.*)$")
	public void selectOption(String object, String property) {
		try {
			if (!StringUtils.isEmpty(TestDataReader.getProperty(property))) {
				property = TestDataReader.getProperty(property);
			}
			Library.selectOption(object, property);
		} catch (Exception e) {
			Assert.fail();
		}
	}

	/**
	 * Verify email modify.
	 * 
	 * @param strUserName the str user name
	 * @throws Throwable the throwable
	 */
	@Given("^I Recieve notification Email for Modify Request as (.*)$")
	public void verifyEmailModify(String strUserName) throws Throwable {
		try {
			String strUser = strUserName.replace("UserName", "").replace("Username", "");
			strUser = "MOD" + strUser;
			EmailUtil.validateEmail(strUser);
		} catch (Exception e) {
			logger.info("Exception has occured: " + e.getStackTrace());
		}
	}

	/**
	 * Verify email remove.
	 * 
	 * @param strUserName the str user name
	 * @throws Throwable the throwable
	 */
	@Given("^I Recieve notification Email for Remove Request as (.*)$")
	public void verifyEmailRemove(String strUserName) throws IOException {
		try {
			String strUser = strUserName.replace("UserName", "").replace("Username", "");
			strUser = "REM" + strUser;
			EmailUtil.validateEmail(strUser);
		} catch (Exception e) {
			logger.info("Exception has occured: " + e.getStackTrace());
		}
	}

	/**
	 * Verify pagination.
	 * 
	 * @param table the table
	 * @throws Throwable the throwable
	 */
	@Then("^I verify pagination for (.*)$")
	public void verifyPagination(String table) throws IOException {
		try {
			Library.verifyPagination(table);
		} catch (Exception e) {
			Assert.fail();
		}
	}

	/**
	 * Verify sorting.
	 * 
	 * @param table the table
	 * @throws Throwable the throwable
	 */
	@Then("^I verify columns sorting order for (.*)$")
	public void verifySorting(String table) throws Throwable {
		try {
			Library.verifySorting(table);
		} catch (Exception e) {
			Assert.fail();
		}
	}

	/**
	 * Verify information icon.
	 * 
	 * @param table  the table
	 * @param column the column
	 * @param info   the info
	 * @throws Throwable the throwable
	 */
	@Then("^I Verify icon information of (.*) is equal to (.*)$")
	public void VerifyInformationIcon(String object, String property) throws Throwable {
		try {
			String dbProperty = TestDataReader.getProperty(property);
			if (!StringUtils.isEmpty(dbProperty)) {
				property = dbProperty;
			}
			Library.VerifyInformationIcon(object, property);
		} catch (Exception e) {
			Assert.fail();
		}
	}
	

	/**
	 * 
	 *   This method is using  for storing and getting the text
	 *  
	 */

	String text;

	@Then("^I get the text (.*)$")
	public void getText(String objectName) throws Throwable {
		try {

			Library.getText(objectName);
		} catch (Exception e) {

		}
	}
	
	@When("^Switch to Browser$")
	public static void switchToWeb()throws Throwable {
		lastSessionDriver = driver;
		driver = DriverType.valueOf("CHROME").getWebDriverObject();
	}
	
	@When("^Switch to Mobile$")
	public void switchToMobile()throws Throwable {
		if(lastSessionDriver != null) {
			driver = lastSessionDriver;
		} else {
			driver = DriverBase.getDriver();
		}
	}
	
	/**Rock Hiring ID */
	 static String HiringID = "";
	 static String HiringIDLink ;

	@Given("^I get the Hiring ID from Rock Interview application$")
	public static void hiringID() throws IOException {
		try {
			if(StringUtils.isEmpty(HiringID)) {
				logger.info("Launch Application: Rock Interview application");
				driver = DriverBase.getDriver();
				Reports.pass("Successfully launched the application Rock Interview application");
				
				Library.getElement("btn_menu").click();
				Library.getElement("btn_menu_RockHiringID").click();
				
				HiringID = Library.getElement("txt_RockHiringID").getText();
			} else {
				logger.info("Hiring Id value is taken from the prevoius scenario");
			}
			Reports.pass("Successfully copied Rock  Hiring ID ");
		}
		catch (Exception e) {
			Reports.fail("Unable to copy Rock  Hiring ID ", e.getMessage());
		}
	}
	
	/*
	 * 
	 *  LAUNCHING ROCK HIRING ID LINK 
	 * 
	 */
	
	@When("^I Launch the Rock Hiring ID page$")
	public static void LaunchHringinWeb() throws IOException {
		try {
//			lastSessionDriver = driver;
//			driver = DriverType.valueOf("CHROME").getWebDriverObject();
			ChromeOptions options = new ChromeOptions();
			options.setPageLoadStrategy(PageLoadStrategy.EAGER);
			HiringIDLink = "https://reqa.rockinterview.in/hiring-id?hiringId=" + HiringID;
			System.out.println(HiringIDLink);
			driver.get(HiringIDLink);
			driver.manage().window().maximize();
//			Thread.sleep(10000);
			Reports.pass("Navigate to Rock Hiring Page");
		} catch (Exception e) {
			Reports.fail("Unable to Launch the  Rock Hiring Page", e.getMessage());
//			Assert.fail();
		}
	}
	
	
	

	
	@Given("^I Launch the WebApp Page$")
	public static void navigatetorewebapp() throws Throwable {
		try {
			
			StepDefs.switchToWeb();
			
			logger.info("Launch to WebApp Page" );
			ChromeOptions options = new ChromeOptions();
			options.setPageLoadStrategy(PageLoadStrategy.EAGER);
			driver.get(AppData.getProperty("rewebapp"));
			driver.manage().window().maximize();
			String currentUrl = driver.getCurrentUrl();
			
//			Rock Interview | Career Transformation App
//			System.out.println(driver.getTitle()); 
			
			if (StringUtils.equals(currentUrl, AppData.getProperty("rewebapp"))) {
				Reports.pass("Rock interview webapp successfully launched");
			} else {
				throw new Exception("Navigated to " + currentUrl);
			}
		} catch (Exception e) {
			Reports.fail("Unable to Launch the browser or navigate to the desired url.", e.getMessage());
		}
	}
	
	@When("^I Switch and Click to (.*) (.*) then (.*)$")
	public static void SwitchToNewWindow(String object, String type, String expected) {
		try {
			if (!StringUtils.isEmpty(TestDataReader.getProperty(expected))) {
				expected = TestDataReader.getProperty(expected);
			}
			String parentWindow = driver.getWindowHandle();
			for (String childWindowHandle : driver.getWindowHandles()) 
			{
				if(!childWindowHandle.equalsIgnoreCase(parentWindow))
				{
					driver.switchTo().window(childWindowHandle);
					Library.click(object, expected);
					driver.switchTo().window(parentWindow);
				}
			}
			if (expected.equalsIgnoreCase("")) {

			} else {
			Reports.pass(expected);
			}
		} catch (Exception e) {

		}
	}


	@When("^I Enter into Iframe (.*) with (.*)$")
//	public static void enterIntoIframe(String object, String data) {
		public static void enterIntoIframe() {
		try {
			driver.switchTo().frame(0);
//			Library.enterText(object, data, "");
//			System.out.println("Data Entered successfully");
			
		} catch (Exception e) {

		}
	}
	
	@When("^I Click to (.*) (.*) then (.*)$")
	public static void jsclickOnObject(String object, String type, String expected) {
		try {
			if (!StringUtils.isEmpty(TestDataReader.getProperty(expected))) {
				expected = TestDataReader.getProperty(expected);
			}
//			 Actions builder = new Actions(driver);
//		        builder.moveToElement(Library.getElement(object)).click(Library.getElement(object));
//		        builder.perform();
			JavascriptExecutor executor = (JavascriptExecutor) driver;
//			executor.executeScript("arguments[0].sendkeys()", Library.getElement(object,expected));
			executor.executeScript("arguments[0].click()", Library.getElement(object, expected));
			if(expected.equalsIgnoreCase("")) {
				
			}else {
			Reports.pass(expected);
			}
//			Library.click(object,expected);
		} catch (Exception e) {
//			Assert.fail();
		}
	}
	
	@Then("^I Verify object is Present$")
	public static void VerifyObjectPresent(String object) {
		try {
			
			WebElement element=Library.getElement(object);
			if(element.isDisplayed()) {
				
			}else {
				Reports.fail("Object is not Found", null);
			}

		} catch (Exception e) {
//			Assert.fail();
		}
	}


}
