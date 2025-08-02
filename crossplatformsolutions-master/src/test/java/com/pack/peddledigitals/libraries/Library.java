package com.pack.peddledigitals.libraries;

import static com.pack.peddledigitals.stepdefs.StepDefs.driver;
import static com.pack.peddledigitals.stepdefs.StepDefs.dynamicMap;

import java.awt.Toolkit;
import java.awt.datatransfer.DataFlavor;
import java.io.IOException;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.logging.Logger;


import org.apache.commons.lang3.RandomStringUtils;
import org.apache.commons.lang3.StringUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.interactions.touch.TouchActions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.pack.peddledigitals.stepdefs.StepDefs;
import com.pack.peddledigitals.utils.AppData;
import com.pack.peddledigitals.utils.DatabaseUtil;
import com.pack.peddledigitals.utils.ObjectReader;
import com.pack.peddledigitals.utils.Reports;
import com.pack.peddledigitals.utils.TestDataReader;

import cucumber.api.Scenario;
import cucumber.api.java.en.When;
import io.appium.java_client.MobileBy;
import io.appium.java_client.MobileElement;
import io.appium.java_client.TouchAction;

/**
 * The Class Library.
 */
public class Library {

	/** The logger. */
	static Logger logger = Logger.getLogger(Library.class.getName());

	/** The js. */
	static JavascriptExecutor js = (JavascriptExecutor) driver;

	/**
	 * Click.
	 * 
	 * @param object the object
	 * @throws Exception the exception
	 */

	public static void click(String object, String expected) throws Exception {
		try {
			logger.info("Trying to click on " + object);
			if (object.contains(">")) {
				String[] objectNames = object.split(">");
				for (int i = 0; i < objectNames.length; i++) {
					getElement(objectNames[i]).click();
				}
			} else {
				getElement(object).click();
			}
			if(expected.equalsIgnoreCase("")) {	
//				System.out.println("if");
				//No need to print anything
			}else {	
//				System.out.println("else");
			Reports.pass(expected);
			}
//            Reports.pass("Click on '" + object + "' button");
		} catch (Exception e) {
			Reports.fail("Expected result : " + expected + "<br/>" + "Actual Result :" + "Unable to Click on '" + object
					+ "' button", e.getMessage());
			throw e;
		}
	}
	
	public static void actionPerform(String object, String expectedMessage) throws Exception {
		try {
			logger.info("Tring to click on " + object);
			if (object.contains(">")) {
				String[] objectNames = object.split(">");
				for (int i = 0; i < objectNames.length; i++) {
					getElement(objectNames[i]).click();

				}
			} else {
//				getElement(object).click();
				WebElement element = getElement(object);
				Actions action = new Actions(driver);
//				action.moveToElement(element).build().perform();
				action.moveToElement(element).click().perform();

			}

			if (expectedMessage.equalsIgnoreCase("")) {

			} else {
				Reports.pass(expectedMessage);
			}


		} catch (Exception e) {
			Reports.fail("Unable to Click on '" + object + "' button", e.getMessage());
			throw e;
		}
	}

	public static void mobileClick(String object, String value, String expected) throws Exception {
		try {
			logger.info("Trying to click on " + object);
			if (object.contains(">")) {
				String[] objectNames = object.split(">");
				for (int i = 0; i < objectNames.length; i++) {
					getElement(objectNames[i]).click();
				}
			} else {

				if (value.startsWith("download")) {
					MobileElement radioGroup = (MobileElement) driver.findElement(
							MobileBy.AndroidUIAutomator("new UiScrollable(new UiSelector()).scrollIntoView("
									+ "new UiSelector().text(\"download\"));"));
     				radioGroup.click();
				} else if (value.startsWith("FAQ")) {
					MobileElement radioGroup = (MobileElement) driver.findElement(MobileBy.AndroidUIAutomator(
							"new UiScrollable(new UiSelector()).scrollIntoView(" + "new UiSelector().text(\"FAQ\"));"));
					radioGroup.click();

				} else if (value.startsWith("7995858559_resume_qa.docx")) {
					MobileElement radioGroup = (MobileElement) driver.findElement(
							MobileBy.AndroidUIAutomator("new UiScrollable(new UiSelector()).scrollIntoView("
									+ "new UiSelector().text(\"Jobs\"));"));
					radioGroup.click();
			} 
				else if (value.startsWith("Jobs")) {
					MobileElement radioGroup = (MobileElement) driver.findElement(
							MobileBy.AndroidUIAutomator("new UiScrollable(new UiSelector()).scrollIntoView("
									+ "new UiSelector().text(\"Jobs\"));"));
					radioGroup.click();
			} 
				else {
					MobileElement radioGroup = (MobileElement) driver.findElement(
							MobileBy.AndroidUIAutomator("new UiScrollable(new UiSelector()).scrollIntoView("
									+ "new UiSelector().text(\""+value+"\"));"));
     				radioGroup.click();
				}
			}

			Thread.sleep(1000);
			Reports.pass(expected);
		} catch (Exception e) {
			Reports.fail("Expected result : " + expected + "<br/>" + "Actual Result :" + "Unable to Click on '" + object
					+ "' button", e.getMessage());
			throw e;
		}
	}

	public static void login() throws Exception {
		try {
			String url = "http://riadmin-qa.s3-website.ap-south-1.amazonaws.com/#/sessions/signin";
			WebElement username = driver.findElement(By.id("username"));
			WebElement password = driver.findElement(By.name("password"));
			WebElement login = driver.findElement(By.xpath("//*[contains(text(),'Sign in ')]"));
			username.sendKeys("admin1@rockinterview.com");
			password.sendKeys("admin123@ri");
			login.click();
			String currentUrl = driver.getCurrentUrl();
			if (StringUtils.equals(currentUrl, url)) {
				Reports.pass("AdminPage should open");
			} else {
				throw new Exception("Navigated to " + currentUrl);
			}
		} catch (Exception e) {
//			Reports.fail("Unable to Click on '" + objName + "' " + type + " with given xpath " + xpath, e.getMessage());
			throw e;
		}
	}

	/**
	 * Click with xpath.
	 * 
	 * @param objName the obj name
	 * @param type    the type
	 * @param xpath   the xpath
	 * @throws Exception the exception
	 */
	public static void clickWithXpath(String objName, String type, String xpath) throws Exception {
		try {
			logger.info("Tring to click on " + objName);
			getElement(xpath).click();
			Reports.pass("Click on '" + objName + "' " + type);
		} catch (Exception e) {
			Reports.fail("Unable to Click on '" + objName + "' " + type + " with given xpath " + xpath, e.getMessage());
			throw e;
		}
	}

	/**
	 * Enter text.
	 * 
	 * @param object the object name
	 * @param text   the text
	 * @throws Exception the exception
	 */
	public static void enterText(String object, String text, String expected) throws Exception {
		try {
			logger.info("Tring to enter " + text + " on " + object);
			WebElement element = getElement(object);
			element.clear();
//            Thread.sleep(4000);
			element.sendKeys(text);
			if(expected.equalsIgnoreCase("")) {	

				//No need to print anything
			}else {	
			Reports.pass(expected);
			}

//			Reports.pass(expected[0]);
//            Reports.pass("Enter text into '" + object + "' as '" + text + "'");

			if (!StringUtils.equalsIgnoreCase(AppData.properties.getProperty("applicationType"), "MOBILE APP")) {

				verifyObjectValue(object, "value", text);
			}
		} catch (Exception e) {

			Reports.fail("Expected result : " + expected + "<br/>" + "Actual Result :" + "Unable to Enter text into '"
					+ object + "' as '" + text + "'", e.getMessage());
			throw e;
		}
	}
	
	public static void enterText1(String object, String text) throws Exception {
		try {
			logger.info("Tring to enter " + text + " on " + object);
			WebElement element = getElement(object);
			element.clear();
			element.sendKeys(text + Keys.ARROW_DOWN + Keys.ENTER);
//			Actions builder = new Actions(driver);        
//			builder.sendKeys();
//			element.sendKeys(Keys.ARROW_DOWN,Keys.ENTER);
//			element.sendKeys(Keys.ENTER);
			
//			Reports.pass("Pass");
		} catch (Exception e) {
			Reports.fail("Unable to Enter text into '" + object + "' as '" + text + "'", e.getMessage());

		}
	}

	/**
	 * Enter textin multi select.
	 * 
	 * @param object the object
	 * @param text   the text
	 * @throws Exception the exception
	 */
	public static void enterTextInMultiSelect(String object, String text) throws Exception {
		try {
			logger.info("Trying to enter " + text + " on " + object);
			WebElement element = getElement(object);
			element.click();
			if (verifyStaticObjectExist("PopulatedList", 1)) {
				String[] data = text.split(",");
				for (String dt : data) {
					logger.info("Trying to enter '" + dt + "' on '" + object + "'");
					element.sendKeys(text + Keys.ENTER);
					Reports.pass("Enter text into '" + object + "' as '" + text + "'");
					if (StringUtils.equalsIgnoreCase(getElement("PopulatedList").getText(), "No matches found")) {
						throw new Exception("Entered Text '" + dt + "' Doesn't Exist in the populated list");
					}
				}
			} else {
				element.clear();
				element.sendKeys(text);
				Reports.pass("Enter text into '" + object + "' as '" + text + "'");
			}
		} catch (Exception e) {
			Reports.fail("Unable to Enter text into '" + object + "' as '" + text + "'", e.getMessage());
			throw e;
		}
	}

	/**
	 * Clear multiline text.
	 * 
	 * @param object the object
	 * @throws Exception the exception
	 */
	public static void clearMultilineText(String object) throws Exception {
		try {
			logger.info("Trying to clear all the selected values from Multi select Object " + object);
			getElement(object);
			List<WebElement> elements = null;
			if (verifyObjectExistWithXpath(ObjectReader.getProperty(object.toUpperCase() + "_XPATH") + "/li/a", 1)) {
				elements = getElementsWithXpath(ObjectReader.getProperty(object.toUpperCase() + "_XPATH") + "/li/a");
				for (WebElement element : elements) {
					element.click();
					clearMultilineText(object);
				}
			}
		} catch (Exception e) {
			Reports.fail("Unable to Clear the text in '" + object + "'", e.getMessage());
			throw e;
		}
	}
	
	
//*** Hiring id paste ***
	
	public static void longpress() throws Exception {
		try {
			TouchActions action = new TouchActions(driver);
	    	WebElement paste = Library.getElementWithXpath("//android.widget.EditText");
	    			
	    	action.longPress(paste);
	    	action.perform();
	    	action.release();
	    	Thread.sleep(1000);
	    	
		} catch (Exception e) {
			Reports.fail("Unable to do longpress '", e.getMessage());
			throw e;
		}
	}
	
	
	
	
	

	/**
	 * Verify object exist.
	 * 
	 * @param object the object
	 * @param wait   the wait
	 * @return true, if successful
	 */
	public static boolean verifyStaticObjectExist(String object, int wait) {
		try {
			logger.info("Script is wait untill the object '" + object + "' found");
			waitForElementExist(By.xpath(ObjectReader.getProperty(object.toUpperCase() + "_XPATH")), wait);
			return true;

		} catch (Exception e) {
			return false;
		}
	}

	/**
	 * Verify object exist.
	 * 
	 * @param xpath the xpath
	 * @param wait  the wait
	 * @return true, if successful
	 */
	public static boolean verifyObjectExistWithXpath(String xpath, int wait) {
		try {
			logger.info("Script is wait untill the object with xpath " + xpath + " found");
			waitForElementExist(By.xpath(xpath), wait);
//			waitForElementExist(By.xpath(xpath), wait);
			return true;
		} catch (Exception e) {
			return false;
		}
	}

	/**
	 * Dobleclick.
	 * 
	 * @param object the object
	 * @throws Exception the exception
	 */
	public static void dobleclick(String object) throws Exception {
		try {
			logger.info("Script is trying to double click on " + object);
			Actions action = new Actions(driver);
			action.moveToElement(getElement(object)).build().perform();
			action.doubleClick(getElement(object)).build().perform();
		} catch (Exception e) {
			Reports.fail("Unable to double click on '" + object + "'", e.getMessage());
			throw e;
		}
	}

	/**
	 * Select by text.
	 * 
	 * @param object the object
	 * @param text   the text
	 * @throws Exception the exception
	 */
	public static void selectByText(String object, String text) throws Exception {
		try {
			logger.info("Trying to select the value " + text + " in " + object);
			WebElement element = getElement(object);
			if (StringUtils.equalsIgnoreCase(element.getTagName(), "SELECT")) {
				Select select = new Select(element);
				select.selectByVisibleText(text);
				Reports.pass("Select value into '" + object + "' as '" + text + "'");
			} else {
				Actions actions = new Actions(driver);
				actions.moveToElement(element).click().build().perform();
				getElementWithXpath(ObjectReader.getProperty("DROPDOWNINPUTBOX_XPATH")).sendKeys(text);
				Thread.sleep(1000);
				getElementWithXpath(ObjectReader.getProperty("DROPDOWNINPUTBOX_XPATH")).sendKeys(Keys.ENTER);
				Reports.pass("Select value into '" + object + "' as '" + text + "'");
				if (!StringUtils.equalsIgnoreCase(AppData.properties.getProperty("applicationType"), "MOBILE APP")) {
					verifyObjectValue(object, "text", text);
				}
			}
		} catch (Exception e) {
			Reports.fail("Unable to 'Select' value into '" + object + "' as " + text, e.getMessage());
			throw e;
		}
	}

	/**
	 * To select dropdown with Text.
	 * 
	 * @param object      the object
	 * @param txtToSelect the txt to select
	 * @throws Exception the exception
	 */
	public static void selectDropDownWithText(String object, String txtToSelect) throws Exception {
		WebDriverWait wait = new WebDriverWait(driver, 15);
		Actions action = new Actions(driver);
		WebElement selectCtrl = wait.until(ExpectedConditions.elementToBeClickable(getElement(object)));
		action.moveToElement(selectCtrl).click().sendKeys(txtToSelect).sendKeys(Keys.ENTER).build().perform();
		Thread.sleep(1000);
	}

	/**
	 * Select text by index.
	 * 
	 * @param object the object
	 * @param index  the index
	 * @throws Exception the exception
	 */
	public static void selectTextByIndex(String object, int index) throws Exception {
		try {
			logger.info("Trying to select the index " + index + " in " + object);
			Select select = new Select(getElement(object));
			select.selectByIndex(index);
			Reports.pass("Selected the value using index '" + index + "' in " + object);
		} catch (Exception e) {
			Reports.fail("Unable to Select value into '" + object + "' using index " + index, e.getMessage());
			throw e;
		}
	}

	/**
	 * Choose options.
	 * 
	 * @param object  the object
	 * @param options the options
	 * @throws Exception the exception
	 */
	public static void chooseOptions(String object, String options) throws Exception {
		try {
			logger.info("Trying to choose the options " + options + " in " + object);
			getElement(object).click();
			String searchBox = ObjectReader.getProperty(object.toUpperCase() + "_XPATH")
					+ "/following-sibling::ul//input[@placeholder='Search']";
			for (String option : options.split(";")) {
				getElementWithXpath(searchBox).clear();
				getElementWithXpath(searchBox).sendKeys(option);
				String checkbox = ObjectReader.getProperty(object.toUpperCase() + "_XPATH")
						+ "/following-sibling::ul/li//label[text()=' "
						+ (StringUtils.equalsIgnoreCase(option.trim(), "Select all") ? " " + option.trim()
								: option.trim())
						+ "']/input";
				getElementWithXpath(checkbox).click();
			}
			getElement(object).click();
			Reports.pass("Choose options into '" + object + "' as '" + options + "'");
		} catch (Exception e) {
			Reports.fail("Unable to 'Choose' options into '" + object + "' as " + options, e.getMessage());
			throw e;
		}
	}

	/**
	 * Select check box.
	 * 
	 * @param object the object name
	 * @throws Exception the exception
	 */
	public static void selectCheckBox(String object) throws Exception {
		try {
			logger.info("Trying to select the checkbox " + object);
			if (StringUtils.isEmpty(getProperty(object, "class"))) {
				getElement(object).click();
				if (StringUtils.isEmpty(getProperty(object, "class"))) {
					Reports.warning("Checkbox has not selected");
				}
			}
			Reports.pass(object + " checkbox has Selected");
		} catch (Exception e) {
			Reports.fail("Unable to 'Select' the checkbox '" + object + "'", e.getMessage());
			throw e;
		}
	}

	/**
	 * Un select check box.
	 * 
	 * @param object the object name
	 * @throws Exception the exception
	 */
	public static void unSelectCheckBox(String object) throws Exception {
		try {
			logger.info("Trying to unselect the checkbox '" + object + "'");
			if (!StringUtils.isEmpty(getProperty(object, "class"))) {
				getElement(object).click();
				if (!StringUtils.isEmpty(getProperty(object, "class"))) {
					Reports.warning("'" + object + "' Checkbox has not 'UnSelected'");
				}
			}
			Reports.pass("'" + object + "' checkbox has 'UnSelected'");
		} catch (Exception e) {
			Reports.fail("Unable to 'UnSelect' the checkbox '" + object + "'", e.getMessage());
			throw e;
		}
	}

	/**
	 * Switch value.
	 * 
	 * @param object   the object
	 * @param property the property
	 * @throws Exception the exception
	 */
	public static void switchValue(String object, String property) throws Exception {
		try {
			logger.info("Trying to Switch the value of '" + object + "' to property");
			WebElement element = getElement(object);
			if ((StringUtils.equalsIgnoreCase(property, "ON") || StringUtils.equalsIgnoreCase(property, "OK"))
					&& StringUtils.containsIgnoreCase(element.getAttribute("class"), "switch-off")) {
				element.click();
				Reports.pass("'" + object + "' value is switched to " + property);
				if (StringUtils.containsIgnoreCase(element.getAttribute("class"), "switch-off")) {
					Reports.warning("Switch button has not flipped to ON/OK");
				}
			} else if ((StringUtils.equalsIgnoreCase(property, "OFF")
					|| StringUtils.equalsIgnoreCase(property, "CANCEL"))
					&& StringUtils.containsIgnoreCase(element.getAttribute("class"), "switch-on")) {
				element.click();
				Reports.pass("'" + object + "' value is switched to " + property);
				if (StringUtils.containsIgnoreCase(element.getAttribute("class"), "switch-on")) {
					Reports.warning("Switch button has not flipped to OFF/CANCEL");
				}
			}
		} catch (Exception e) {
			Reports.fail("Unable to Switch the value of '" + object + "' to '" + property + "'", e.getMessage());
			throw e;
		}
	}

	/**
	 * Gets the property.
	 * 
	 * @param object    the object name
	 * @param attribute the property
	 * @return the property
	 * @throws Exception the exception
	 */
	public static String getProperty(String object, String attribute) throws Exception {
		try {
			WebElement element = getElement(object);
			logger.info("Trying to fetch the '" + attribute + "' attribute value of '" + object + "'");
			if (StringUtils.equalsAnyIgnoreCase(attribute, "Text")) {
				return element.getText();
			} else {
				return element.getAttribute(attribute);
			}
		} catch (Exception e) {
			Reports.fail("Unable to get the '" + attribute + "' attribute value of '" + object + "'", e.getMessage());
			throw e;
		}
	}

	/**
	 * Gets the property with xpath.
	 * 
	 * @param object    the object
	 * @param attribute the attribute
	 * @return the property with xpath
	 * @throws Exception the exception
	 */
	public static String getPropertyWithXpath(String object, String attribute) throws Exception {
		try {
			WebElement element = getElementWithXpath(object);
			logger.info("Trying to fetch the '" + attribute + "' attribute value of '" + object + "'");
			if (StringUtils.equalsAnyIgnoreCase(attribute, "Text")) {
				return element.getText();
			} else {
				return element.getAttribute(attribute);
			}
		} catch (Exception e) {
			Reports.fail("Unable to get the '" + attribute + "' attribute value of '" + object + "'", e.getMessage());
			throw e;
		}
	}

	/**
	 * Verify object value.
	 * 
	 * @param object        the object name
	 * @param propName      the prop name
	 * @param expectedValue the expected value
	 * @throws Exception the exception
	 */
	public static void verifyObjectValue(String object, String propName, String expectedValue) throws Exception {
		logger.info("Verifying the '" + object + "' " + propName + " value");
		String actValue = getProperty(object, propName);
		if (StringUtils.containsIgnoreCase(actValue, expectedValue)) {
			Reports.pass("The '" + propName + "' of the '" + object + "' is '" + expectedValue + "'");
		} else {
			Reports.fail("The '" + propName + "' of the '" + object + "' should be '" + expectedValue
					+ "' But Actual value is '" + actValue + "'", "");
		}
	}

	/**
	 * Verify object value with xpath.
	 * 
	 * @param object        the object name
	 * @param xpath         the xpath
	 * @param propName      the prop name
	 * @param expectedValue the expected value
	 * @throws Exception the exception
	 */
	public static void verifyObjectValueWithXpath(String object, String xpath, String propName, String expectedValue)
			throws Exception {
		logger.info("Verifying the '" + object + "' " + propName + " value");
		String actValue = "";
		if (StringUtils.equalsIgnoreCase(propName, "text")) {
			actValue = getElementWithXpath(xpath).getText();
		} else {
			actValue = getElementWithXpath(xpath).getAttribute(propName);
		}
		if (StringUtils.containsIgnoreCase(actValue, expectedValue)) {
			Reports.pass("Value of the Object '" + object + "' is " + expectedValue);
		} else {
			Reports.fail("Value of the Object '" + object + "' should be '" + expectedValue + "' But Actual value is '"
					+ actValue + "'", "");
		}
	}

	/**
	 * Verify object exist with xpath.
	 * 
	 * @param object the object
	 * @param type   the type
	 * @param xpath  the xpath
	 * @param wait   the wait
	 * @throws IOException Signals that an I/O exception has occurred.
	 */
	public static void verifyObjectExistWithXpath(String object, String type, String xpath, int wait)
			throws IOException {
		logger.info("Verifying the '" + object + "' is present or not");
		try {
			logger.info("Script is wait untill the object '" + object + "' found");
			waitForElementExist(By.xpath(xpath), wait);
			Reports.pass(object + " " + type + " is present");
		} catch (Exception e) {
			Reports.fail(object + " " + type + " is not present", e.getMessage());
		}
	}

	/**
	 * Gets the element.
	 * 
	 * @param objectName the object name
	 * @param condition  the condition
	 * @return the element
	 * @throws Exception the exception
	 */
	public static WebElement getElement(String objectName, String... condition) throws Exception {
		objectName = objectName.trim().toUpperCase();
		String dynamicXpath = ObjectReader.getProperty(objectName + "_DYNAMIC_XPATH");
		String xpath = ObjectReader.getProperty(objectName + "_XPATH");
		String htmlId = ObjectReader.getProperty(objectName + "_HTMLID");
		String cssSelector = ObjectReader.getProperty(objectName + "_CSS_SELECTOR");
		String name = ObjectReader.getProperty(objectName + "_NAME");
		String className = ObjectReader.getProperty(objectName + "_CLASSNAME");
		String linkText = ObjectReader.getProperty(objectName + "_LINKTEXT");
		String partialLinkText = ObjectReader.getProperty(objectName + "_PARTIAL_LINKTEXT");

		if (!StringUtils.isEmpty(xpath) && !StringUtils.isEmpty(htmlId) && !StringUtils.isEmpty(cssSelector)
				&& !StringUtils.isEmpty(name) && !StringUtils.isEmpty(className) && !StringUtils.isEmpty(linkText)
				&& !StringUtils.isEmpty(partialLinkText)) {
			throw new Exception("None of the Object properties has been specified");
		}

		try {
			if (!StringUtils.isEmpty(dynamicXpath)) {
				String pattern = StringUtils.substringBetween(dynamicXpath, "{{", "}}");
				dynamicXpath = StringUtils.replace(dynamicXpath, "{{" + pattern + "}}", dynamicMap.get(pattern));
				logger.info("Driver is trying to find the object using Dynamic Xpath property " + dynamicXpath);
				return waitForElementExist(By.xpath(dynamicXpath));
			}

			if (!StringUtils.isEmpty(xpath)) {
				logger.info("Driver is trying to find the object using Xpath property " + xpath);
				return waitForElementExist(By.xpath(xpath));
			}

			if (!StringUtils.isEmpty(htmlId)) {
				logger.info("Driver is trying to find the object using Id property " + htmlId);
				return waitForElementExist(By.id(htmlId));
			}

			if (!StringUtils.isEmpty(cssSelector)) {
				logger.info("Driver is trying to find the object using CSS Selector property " + cssSelector);
				return waitForElementExist(By.cssSelector(cssSelector));
			}

			if (!StringUtils.isEmpty(name)) {
				logger.info("Driver is trying to find the object using Name property " + name);
				return waitForElementExist(By.name(name));
			}

			if (!StringUtils.isEmpty(className)) {
				logger.info("Driver is trying to find the object using Class Name property " + className);
				return waitForElementExist(By.className(className));
			}

			if (!StringUtils.isEmpty(linkText)) {
				logger.info("Driver is trying to find the object using Link Text property " + linkText);
				return waitForElementExist(By.linkText(linkText));
			}

			if (!StringUtils.isEmpty(partialLinkText)) {
				logger.info("Driver is trying to find the object using Partial Link Text property " + partialLinkText);
				return waitForElementExist(By.partialLinkText(partialLinkText));
			}
			throw new Exception("Object could not be found with any given properties.");
		} catch (Exception e) {
			throw new Exception(e.getMessage());
		}
	}

	/**
	 * Gets the elements.
	 * 
	 * @param objectName  the object name
	 * @param objectValue the object value
	 * @return the elements
	 * @throws Exception the exception
	 */
	public static List<WebElement> getElements(String objectName, String... objectValue) throws Exception {
		objectName = objectName.trim().toUpperCase();
		String dynamicXpath = ObjectReader.getProperty(objectName + "_DYNAMIC_XPATH");
		String xpath = ObjectReader.getProperty(objectName + "_XPATH");
		String htmlId = ObjectReader.getProperty(objectName + "_HTMLID");
		String cssSelector = ObjectReader.getProperty(objectName + "_CSS_SELECTOR");
		String name = ObjectReader.getProperty(objectName + "_NAME");
		String className = ObjectReader.getProperty(objectName + "_CLASSNAME");
		String linkText = ObjectReader.getProperty(objectName + "_LINKTEXT");
		String partialLinkText = ObjectReader.getProperty(objectName + "_PARTIAL_LINKTEXT");

		if (!StringUtils.isEmpty(xpath) && !StringUtils.isEmpty(htmlId) && !StringUtils.isEmpty(cssSelector)
				&& !StringUtils.isEmpty(name) && !StringUtils.isEmpty(className) && !StringUtils.isEmpty(linkText)
				&& !StringUtils.isEmpty(partialLinkText)) {
			throw new Exception("None of the Object properties has been specified");
		}

		try {
			if (!StringUtils.isEmpty(dynamicXpath)) {
				String pattern = StringUtils.substringBetween(dynamicXpath, "${", "}");
				dynamicXpath = StringUtils.replace(dynamicXpath, "${" + pattern + "}", dynamicMap.get(pattern));
				logger.info("Driver is trying to find the object using Dynamic Xpath property " + dynamicXpath);
				return waitForElementsExist(By.xpath(dynamicXpath));
			}

			if (!StringUtils.isEmpty(xpath)) {
//				String pattern = StringUtils.substringBetween(dynamicXpath, "{{", "}}");
//				dynamicXpath = StringUtils.replace(dynamicXpath, "{{" + pattern + "}}", dynamicMap.get(pattern));
//				logger.info("Driver is trying to find the object using Dynamic Xpath property " + dynamicXpath);
//				return waitForElementsExist(By.xpath(dynamicXpath));
				logger.info("Driver is trying to find the object using Xpath property " + xpath);
				return waitForElementsExist(By.xpath(xpath), 2);
			}

			if (!StringUtils.isEmpty(htmlId)) {
				logger.info("Driver is trying to find the object using Id property " + htmlId);
				return waitForElementsExist(By.id(htmlId));
			}

			if (!StringUtils.isEmpty(cssSelector)) {
				logger.info("Driver is trying to find the object using CSS Selector property " + cssSelector);
				return waitForElementsExist(By.cssSelector(cssSelector));
			}

			if (!StringUtils.isEmpty(name)) {
				logger.info("Driver is trying to find the object using Name property " + name);
				return waitForElementsExist(By.name(name));
			}

			if (!StringUtils.isEmpty(className)) {
				logger.info("Driver is trying to find the object using Class Name property " + className);
				return waitForElementsExist(By.className(className));
			}

			if (!StringUtils.isEmpty(linkText)) {
				logger.info("Driver is trying to find the object using Link Text property " + linkText);
				return waitForElementsExist(By.linkText(linkText));
			}

			if (!StringUtils.isEmpty(partialLinkText)) {
				logger.info("Driver is trying to find the object using Partial Link Text property " + partialLinkText);
				return waitForElementsExist(By.partialLinkText(partialLinkText));
			}

			throw new Exception("Object could not be found with any given properties.");
		} catch (Exception e) {
			throw new Exception(e.getMessage());
		}
	}

	/**
	 * Gets the element with xpath.
	 * 
	 * @param xpath the xpath
	 * @return the element with xpath
	 * @throws Exception the exception
	 */
	public static WebElement getElementWithXpath(String xpath) throws Exception {
		if (!StringUtils.isEmpty(xpath)) {
			try {
				logger.info("Driver is trying to find the object using Xpath property " + xpath);
				return waitForElementExist(By.xpath(xpath));
			} catch (Exception e) {
				throw new Exception("Object could not be found with any given properties." + e.getMessage());
			}
		}
		return null;
	}

	/**
	 * Gets the element with xpath.
	 * 
	 * @param xpath the xpath
	 * @return the element with xpath
	 * @throws Exception the exception
	 */
	public static List<WebElement> getElementsWithXpath(String xpath) throws Exception {
		if (!StringUtils.isEmpty(xpath)) {
			try {
				logger.info("Driver is trying to find the object using Xpath property " + xpath);
				return waitForElementsExist(By.xpath(xpath));
			} catch (Exception e) {
				throw new Exception("Objects could not be found with any given properties." + e.getMessage());
			}
		}
		return null;
	}

	/**
	 * Wait for element exist.
	 * 
	 * @param object   the object
	 * @param waitTime the wait time
	 * @return the web element
	 * @throws Exception the exception
	 */
	public static WebElement waitForElementExist(By object, int... waitTime) throws Exception {
		long timeOut = Long.parseLong(AppData.getProperty("waitLongSeconds"));
		if (waitTime != null && waitTime.length != 0) {
			timeOut = waitTime[0];
		}
		WebDriverWait wait = new WebDriverWait(driver, timeOut);
		wait.until(ExpectedConditions.presenceOfElementLocated(object));
		scrollToViewObject(driver.findElement(object));
		return driver.findElement(object);
	}

	/**
	 * Wait for element exist.
	 * 
	 * @param object   the object
	 * @param waitTime the wait time
	 * @return the web element
	 * @throws Exception the exception
	 */
	public static List<WebElement> waitForElementsExist(By object, int... waitTime) throws Exception {
		long timeOut = Long.parseLong(AppData.getProperty("waitLongSeconds"));
		if (waitTime != null && waitTime.length != 0) {
			timeOut = waitTime[0];
		}
		WebDriverWait wait = new WebDriverWait(driver, timeOut);
		wait.until(ExpectedConditions.presenceOfElementLocated(object));
		scrollToViewObject(driver.findElement(object));
		return driver.findElements(object);
	}

	/**
	 * Scroll to view object.
	 * 
	 * @param element the element
	 * @throws Exception the exception
	 */
	public static void scrollToViewObject(WebElement element) throws Exception {
		Actions actions = new Actions(driver);
		actions.moveToElement(element);
		actions.perform();
	}

	/**
	 * Gets the date.
	 * 
	 * @return the date
	 */
	public static String getDate() {
		DateFormat dateFormat = new SimpleDateFormat("dd-MM-yyyy");
		Date currentDate = new Date();
		Calendar c = Calendar.getInstance();
		c.setTime(currentDate);
		Date time = c.getTime();
		String date = dateFormat.format(time);
		return date;
	}

	/**
	 * Gets the date.
	 * 
	 * @param format the format
	 * @return the date
	 */
	public static String getDate(String format) {
		return getDate(format, 0);
	}

	/**
	 * Format date.
	 * 
	 * @param date   the date
	 * @param format the format
	 * @return the string
	 */
//	@SuppressWarnings("deprecation")
	public static String formatDate(String date, String format) {
		SimpleDateFormat simpleDateFormat = new SimpleDateFormat(format);
		return simpleDateFormat.format(new Date(date));
	}

	/**
	 * Gets the date.
	 * 
	 * @param format the format
	 * @param future the future
	 * @return the date
	 */
	public static String getDate(String format, int future) {
		SimpleDateFormat simpleDateFormat = new SimpleDateFormat(format);
		Calendar calendar = Calendar.getInstance();
		calendar.add(Calendar.DATE, future);
		Date tomorrow = calendar.getTime();
		return simpleDateFormat.format(tomorrow);
	}

	/**
	 * Random string.
	 * 
	 * @param length     the length
	 * @param stringCase the string case
	 * @return the string
	 * @throws Exception the exception
	 */
	public static String randomString(int length, String... stringCase) throws Exception {
		String rndString = "";
		String letters = "";

		if (stringCase.length > 0) {
			if (StringUtils.equalsIgnoreCase("UCASE", stringCase[0])) {
				letters = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
			} else if (StringUtils.equalsIgnoreCase("LCASE", stringCase[0])) {
				letters = "abcdefghijklmnopqrstuvwxyz";
			} else {
				letters = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz";
			}
		} else {
			letters = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz";
		}

		for (int i = 0; i < length; i++) {
			double a = Math.random();
			int x = (int) (a * 100);

			if (letters.length() == 26) {
				if (x > 25 && x < 52) {
					x = x - 26;
				} else if (x > 51 && x < 78) {
					x = x - 52;
				} else if (x > 77 && x < 99) {
					x = x - 78;
				} else {
					x = 1;
				}
			} else {
				if (x > 51 && x < 78) {
					x = x - 26;
				} else if (x > 77 && x < 99) {
					x = x - 52;
				} else {
					x = 1;
				}
			}

			char letter = letters.charAt(x);
			rndString = rndString + String.valueOf(letter);
		}
		return rndString;
	}

	/**
	 * Random number.
	 * 
	 * @param length the length
	 * @return the string
	 * @throws Exception the exception
	 */
	public static String randomNumber(int length) throws Exception {
		String rndNumber = "";
		String numbers = "1234567890";

		for (int i = 0; i < length; i++) {
			double a = Math.random();
			int x = (int) (a * 10);

			if (x > 9) {
				x = x - 10;
			}
			char number = numbers.charAt(x);
			rndNumber = rndNumber + number;
		}
		return rndNumber;
	}

	/**
	 * Gets the feature file name.
	 * 
	 * @param scenario the scenario
	 * @return the feature file name
	 */
	public static String getFeatureFileName(Scenario scenario) {
		String rawFeatureName = scenario.getId().split(";")[0];
		return rawFeatureName.substring(0, 1).toUpperCase() + rawFeatureName.substring(1);
	}

	/**
	 * Enter text.
	 * 
	 * @param objectName the object name
	 * @param text       the text
	 * @throws Exception the exception
	 */
	public static void enterTextWithRandomString(String objectName, String text) throws Exception {
		String sRandomText = text + Library.getAlphaNumaricUsername();
		getElement(objectName).sendKeys(sRandomText);
		if (verifyStaticObjectExist("PopulatedList", 2)) {
			if (StringUtils.equalsIgnoreCase(getElement("PopulatedList").getText(), "No matches found")) {
				throw new Exception("Entered Text Doesn't Exist in the populated list");
			} else {
				getElement(objectName).sendKeys(Keys.ENTER + "" + Keys.ESCAPE);
			}
		}
	}

	/**
	 * To generate Username with Alpha Numaric characters.
	 * 
	 * @param strPrifix the str prifix
	 * @return : Alphanumeric user name
	 */
	public static String getRandomAlphaname(String strPrifix) {
		String username = RandomStringUtils.randomAlphabetic(8);
		username = "auto" + strPrifix + "_" + username;
		return username;
	}

	/**
	 * To generate Username with Alpha Numaric characters.
	 * 
	 * @return : Alphanumeric user name
	 */
	public static String getAlphaNumaricUsername() {
		String username = RandomStringUtils.randomAlphanumeric(5);
		username = "auto_" + username;
		return username;
	}

	/**
	 * To scroll to the bottom of the page.
	 */
	public static void scrollToBottom() {
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollTo(0, document.body.scrollHeight)");
	}

	/**
	 * To scroll to the bottom of the page.
	 */
	public static void scrollToTop() {
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollTo(0, 0)");
	}

	/**
	 * To select dropdown with Text.
	 * 
	 * @param object      the object
	 * @param txtToSelect the txt to select
	 * @throws Exception the exception
	 */
	public static void SelectDropDownWithTextAdvanced(String object, String txtToSelect) throws Exception {
		WebDriverWait wait = new WebDriverWait(driver, 15);
		Actions action = new Actions(driver);
		WebElement selectCtrl = wait.until(ExpectedConditions.elementToBeClickable(getElement(object)));
		Thread.sleep(1000);
		action.moveToElement(selectCtrl).click().build().perform();
		Thread.sleep(2000);
		driver.findElement(
				By.xpath("//div[@class='select2-result-label']" + "[contains(text(),'" + txtToSelect + "')]")).click();
		Thread.sleep(1000);
	}

	/**
	 * To check if the attribute is available.
	 * 
	 * @param strElementID the str element ID
	 * @param attribute    the attribute
	 * @return Ture if exist , false if attribute is absent
	 * @throws Exception the exception
	 */
	private static boolean isAttributePresent(String strElementID, String attribute) throws Exception {
		WebElement eleCheckBox = Library.getElement(strElementID);
		Boolean result = false;
		try {
			String value = eleCheckBox.getAttribute(attribute);
			if (value != null) {
				result = true;
			}
		} catch (Exception e) {
			return result;
		}
		return result;
	}
	public static void validateText(String objectName, String property, String expected) throws Exception {
		try {
		logger.info("validate text " + objectName + " as " + property);

		String totalRisk_Actval = getElement(objectName).getText();
		System.out.println("Printing " + totalRisk_Actval);
		System.out.println(property);
		if (totalRisk_Actval.contains(property)) {
		if (expected.equalsIgnoreCase("")) {

		} else {
		Reports.pass(expected);
		}
		// } else if (property.contains(getValue)) {
		// if (expected.equalsIgnoreCase("")) {
		//
		// } else {
		// Reports.pass(expected);
		// }
		// System.out.println(getValue);
		// Reports.pass(expected);
		} else {
		Reports.fail("Expected result:" + expected + "<br/>" + "Actual result  :" + property + " is displaying",
		null);
		}

		} catch (Exception e) {

		Reports.fail("Unable to text '" + objectName, e.getMessage());
		}
		}

	/**
	 * Click checkbox if not clicked.
	 * 
	 * @param strElementID the str element ID
	 * @param value        the value
	 * @throws Exception the exception
	 */
	public static void ClickCheckboxIfNotClicked(String strElementID, String value) throws Exception {
		if (isAttributePresent(strElementID, value)) {
			logger.info("Check Box : " + strElementID + "is Already Checked");
		} else {
			Library.getElement(strElementID).click();
		}
	}

	/**
	 * Verify drop down options.
	 * 
	 * @param object the object
	 * @param option the option
	 * @throws Exception the exception
	 */
	public static void VerifyDropDownOptions(String object, String option) throws Exception {
		try {
			String[] options = option.split(";");
			for (String opt : options) {
				boolean found = false;
				List<WebElement> elements = getElementsWithXpath(
						ObjectReader.getProperty(object.toUpperCase() + "_XPATH") + "/option");
				for (WebElement element : elements) {
					if (StringUtils.equalsIgnoreCase(element.getText(), opt)) {
						found = true;
						break;
					}
				}

				if (found) {
					Reports.pass(object + " DropDown Contains the '" + opt + "' Option");
				} else {
					Reports.fail(object + " DropDown Should Contains the '" + opt + "' Option", "But Doesn't Contains");
				}
			}
		} catch (Exception e) {
			Reports.fail("Unable to verify DropDown options", e.getMessage());
			throw e;
		}
	}

	/**
	 * Gets the EP value.
	 * 
	 * @param scenarioName the scenario name
	 * @param endPoint     the end point
	 * @return the EP value
	 * @throws Exception the exception
	 */
	public static String getEPValue(String scenarioName, String endPoint) throws Exception {
		if (StringUtils.contains(scenarioName, "@") && StringUtils.isNotEmpty(endPoint)) {
			return DatabaseUtil.getTestData(endPoint, scenarioName.toUpperCase()
					.substring(scenarioName.lastIndexOf(" "), scenarioName.length()).split("@")[1]);
		} else {
			return "";
		}
	}

	/**
	 * Select date.
	 * 
	 * @param object the object
	 * @param value  the value
	 * @throws Exception the exception
	 */
	public static void selectDate(String object, String value) throws Exception {
		try {
			logger.info("Trying to Select the " + object + " value as " + value);
			WebElement element = getElement(object);
			element.sendKeys(Keys.ESCAPE + "" + Keys.BACK_SPACE + "" + Keys.BACK_SPACE + "" + Keys.BACK_SPACE + ""
					+ Keys.BACK_SPACE + "" + Keys.BACK_SPACE + "" + Keys.BACK_SPACE + "" + Keys.BACK_SPACE + ""
					+ Keys.BACK_SPACE + "" + Keys.BACK_SPACE + "" + Keys.BACK_SPACE + "" + Keys.BACK_SPACE + ""
					+ Keys.BACK_SPACE + "" + Keys.BACK_SPACE + "" + Keys.BACK_SPACE + "" + Keys.BACK_SPACE
					+ value.trim());
			Reports.pass("Select '" + object + "' value as '" + value + "'");
			verifyObjectValue(object, "text", value);
		} catch (Exception e) {
			Reports.fail("Unable to Select the '" + object + "' value as '" + value + "'", e.getMessage());
			throw e;
		}
	}

	public static void validate(String objectName, String property, String expected) throws Exception {
		try {
			WebElement element = getElement(objectName);

			String Actualtext = element.getText();

			if (Actualtext.contains(getValue)) {

				Reports.pass(expected);

			} else {
				Reports.fail(
						"Expected result:" + expected + "<br/>" + "Actual result  :" + Actualtext + " is displaying",
						null);
			}
		} catch (Exception e) {

			Reports.fail("coudn't find " + objectName, e.getMessage());

		}
	}

	/**
	 * Select option.
	 * 
	 * @param object the object
	 * @param option the option
	 * @throws Exception the exception
	 */
	public static void selectOption(String object, String option) throws Exception {
		try {
			logger.info("Trying to select the radio button '" + object + "'option as '" + option + "'");
			String optionObject = ObjectReader.getProperty(object + "_XPATH") + "//label";
			String buttonObject = ObjectReader.getProperty(object + "_XPATH") + "//input[@type='radio']";
			List<WebElement> optionsTextlist = getElementsWithXpath(optionObject);
			List<WebElement> optionButtonlist = getElementsWithXpath(buttonObject);
			for (int i = 0; i < optionsTextlist.size(); i++) {
				if (StringUtils.containsIgnoreCase(optionsTextlist.get(i).getText(), option)) {
					Actions actions = new Actions(driver);
					actions.moveToElement(optionButtonlist.get(i));
					actions.click().perform();
					break;
				}
			}
			Reports.pass("'" + object + "' has selected the '" + option + "'");
		} catch (Exception e) {
			Reports.fail("Unable to Select the radio button '" + object + "' value as '" + option + "'",
					e.getMessage());
			throw e;
		}
	}

	/**
	 * Verify pagination.
	 * 
	 * @param table the table
	 * @throws Exception the exception
	 */
	public static void verifyPagination(String table) throws Exception {
		try {
			logger.info("Verifying the table pagination");
			int totalEntries = Integer.parseInt(
					StringUtils.substringBetween(getProperty("lblPaginationTotalPages", "Text"), "of ", " entries"));
			int currentPageRecords = 0;
			boolean testPass = true;
			Select dropDown = new Select(getElement("recordPerPage"));
			String recordsPerPageValue = TestDataReader.getProperty("RecordsPerPageValues");
			String recordsPerPageValues[] = recordsPerPageValue.split(";");
			for (String pageValue : recordsPerPageValues) {
				boolean flag = false;
				for (WebElement option : dropDown.getOptions()) {
					if (StringUtils.equalsIgnoreCase(option.getText(), pageValue)) {
						flag = true;
						break;
					}
				}
				if (!flag) {
					Reports.fail("Drop down should display the option with value '" + pageValue + "'",
							"But the Drop down doesn't contains the value '" + pageValue + "'");
					testPass = false;
				}
			}

			if (testPass) {
				Reports.pass("Drop down with '" + recordsPerPageValue + "' is displayed");
			}

			if (totalEntries == 0) {
				Reports.pass("Table Doesn't contains any records");
			} else {
				for (WebElement option : dropDown.getOptions()) {
					int totalPages = totalEntries / Integer.parseInt(option.getText());
					selectByText("recordPerPageContainer", option.getText());
					Thread.sleep(1000);
					while (!verifyStaticObjectExist("btnPaginationFirst", 2)) {
						getElement("btnPaginationPrev").click();
						Thread.sleep(1000);
					}
					getElement("btnPaginationFirst").click();
					Thread.sleep(1000);

					if (totalEntries < Integer.parseInt(option.getText())) {
						if (!verifyStaticObjectExist("btnDisabledPaginationPrev", 1)
								|| !verifyStaticObjectExist("btnDisabledPaginationNext", 1)) {
							Reports.fail(
									"In the pagination only 1 page should be displayed with disabled '<' and '>' buttons when drop down value selected as "
											+ option.getText(),
									"But the '<' and|or '>' button are not disabled");
							testPass = false;
						} else {
							Reports.pass(
									"In the pagination only 1 page is displayed with disabled '<' and '>' buttons when drop down value selected as "
											+ option.getText());
						}
					} else {
						if (verifyStaticObjectExist("btnDisabledPaginationNext", 1)) {
							Reports.fail(
									"In the pagination 1 and 2 values should be displayed with enabled '<' and '>' buttons when drop down value selected as "
											+ option.getText(),
									"But the '<' and|or '>' button are not enabled");
							testPass = false;
						} else {
							Reports.pass(
									"In the pagination 1 and 2 values are displayed with enabled '<' and '>' buttons when drop down value selected as "
											+ option.getText());
						}
					}

					if (totalPages != 0) {
						for (int i = 1; i <= totalPages; i++) {
							if (i == 1) {
								if (StringUtils.equals(getProperty("lblPaginationTotalPages", "Text"),
										"Showing 1 to " + option.getText() + " of " + totalEntries + " entries")) {
									Reports.pass("Message 'Showing 1 to " + option.getText() + " of " + totalEntries
											+ " entries' is displayed");
								} else {
									Reports.fail(
											"Message 'Showing 1 to " + option.getText() + " of " + totalEntries
													+ " entries' should be displayed",
											"But it displays '" + getProperty("lblPaginationTotalPages", "Text") + "'");
								}
							}
							currentPageRecords = getElementsWithXpath(
									ObjectReader.getProperty(table + "_XPATH") + "/tbody/tr").size();
							if (currentPageRecords != Integer.parseInt(option.getText())) {
								Reports.fail(
										"When Records Per Page is selected as " + option.getText() + ", Page numer " + i
												+ " should contains " + option.getText() + " records",
										"But it contains only " + currentPageRecords + " records");
								testPass = false;
							}
							if (verifyStaticObjectExist("btnPaginationNext", 1)) {
								getElement("btnPaginationNext").click();
								Thread.sleep(2000);
							}
						}
					}

					if (totalEntries % Integer.parseInt(option.getText()) != 0) {
						int lastPageRecords = totalEntries % Integer.parseInt(option.getText());
						if (lastPageRecords != getElementsWithXpath(
								ObjectReader.getProperty(table + "_XPATH") + "/tbody/tr").size()) {
							Reports.fail(
									"When Records Per Page is selected as " + option.getText()
											+ ", Last Page should contains " + option.getText() + " records",
									"But it contains only " + currentPageRecords + " records");
							testPass = false;
						}
					}
				}
				if (testPass) {
					Reports.pass("Pagination is successfull");
				}
			}
		} catch (Exception e) {
			Reports.fail("I verified pagination for all pages", e.getMessage());
			throw e;
		}
	}

	/**
	 * Verify sorting.
	 * 
	 * @param table the table
	 * @throws Exception the exception
	 */
	public static void verifySorting(String table) throws Exception {
		try {
			logger.info("Verifying the table sorting");
			boolean testPass = true;
			String commonHeader = "/thead/tr/th";
			String commonRow = "/tbody/tr/td";
			String specificRow = "/tbody/tr";

			List<WebElement> rows = null;
			List<WebElement> tableCloumns = getElementsWithXpath(
					ObjectReader.getProperty(table + "_XPATH") + commonHeader);

			int totalEntries = Integer.parseInt(
					StringUtils.substringBetween(getProperty("lblPaginationTotalPages", "Text"), "of ", " entries"));
			Select dropDown = new Select(getElement("recordPerPage"));
			String highestPageNumber = dropDown.getOptions().get(dropDown.getOptions().size() - 1).getText();
			if (totalEntries == 0) {
				Reports.pass("Table Doesn't contains any records");
			} else {
				selectByText("recordPerPageContainer", highestPageNumber);
				Thread.sleep(1000);
				int totalPages = totalEntries / Integer.parseInt(highestPageNumber);
				if (totalPages != 0) {
					for (int k = 1; k <= 2; k++) {
						for (int colIndex = 0; colIndex < tableCloumns.size(); colIndex++) {
							selectByText("recordPerPageContainer", highestPageNumber);
							Thread.sleep(1000);
							getElement("btnPaginationFirst").click();
							for (int i = 1; i <= totalPages; i++) {
								if (!StringUtils.contains(tableCloumns.get(colIndex).getAttribute("class"),
										"sorting_disabled")) {
									rows = getElementsWithXpath(ObjectReader.getProperty(table + "_XPATH") + commonRow
											+ "[" + (colIndex + 1) + "]");
									String sortingOrder = "";
									tableCloumns.get(colIndex).click();
									Thread.sleep(3000);

									ArrayList<String> rowDataList = new ArrayList<>();
									for (int rowIndex = 0; rowIndex < rows.size(); rowIndex++) {
										List<WebElement> rowList = driver.findElements(
												By.xpath(ObjectReader.getProperty(table + "_XPATH") + specificRow + "["
														+ (rowIndex + 1) + "]/td[" + (colIndex + 1) + "]/a"));
										if (rowList.size() == 0) {
											rowDataList.add(getElementWithXpath(
													ObjectReader.getProperty(table + "_XPATH") + specificRow + "["
															+ (rowIndex + 1) + "]/td[" + (colIndex + 1) + "]").getText()
																	.toLowerCase().replace("_", ""));
										} else {
											rowDataList.add(getPropertyWithXpath(
													ObjectReader.getProperty(table + "_XPATH") + specificRow + "["
															+ (rowIndex + 1) + "]/td[" + (colIndex + 1) + "]/a",
													"text").toLowerCase().replace("_", ""));
										}
									}

									List<String> sortedList = new ArrayList<>();
									sortedList.addAll(rowDataList);

									Collections.sort(sortedList);
									StringBuffer mismatchOrder = new StringBuffer("");
									for (int j = 0; j < sortedList.size(); j++) {
										if (!StringUtils.equals(sortedList.get(j), rowDataList.get(j))) {
											mismatchOrder.append(
													"; [" + sortedList.get(j) + ", " + rowDataList.get(j) + "]");
										}
									}

									if (StringUtils.contains(tableCloumns.get(colIndex).getAttribute("class"),
											"sorting_desc")) {
										sortingOrder = "Descending Order";
										Collections.reverse(sortedList);
									} else {
										sortingOrder = "Ascending Order";
									}
									if (!sortedList.equals(rowDataList)) {
										Reports.fail(
												"Verifying sorting order for the selected column '"
														+ tableCloumns.get(colIndex).getText() + "', it should be '"
														+ sortingOrder + "'",
												"Cause mismatches in Expected and Actaul values " + mismatchOrder);
										testPass = false;
									}
								}
								if (verifyStaticObjectExist("btnPaginationNext", 1)) {
									getElement("btnPaginationNext").click();
									Thread.sleep(2000);
								}
							}
						}
					}
				}

				if (totalEntries % Integer.parseInt(highestPageNumber) != 0) {
					for (int colIndex = 0; colIndex < tableCloumns.size(); colIndex++) {
						if (!StringUtils.contains(tableCloumns.get(colIndex).getAttribute("class"),
								"sorting_disabled")) {
							rows = getElementsWithXpath(ObjectReader.getProperty(table + "_XPATH") + commonRow + "["
									+ (colIndex + 1) + "]");
							String sortingOrder = "";
							tableCloumns.get(colIndex).click();
							Thread.sleep(3000);

							ArrayList<String> rowDataList = new ArrayList<>();
							for (int rowIndex = 0; rowIndex < rows.size(); rowIndex++) {
								List<WebElement> rowList = driver
										.findElements(By.xpath(ObjectReader.getProperty(table + "_XPATH") + specificRow
												+ "[" + (rowIndex + 1) + "]/td[" + (colIndex + 1) + "]/a"));
								if (rowList.size() == 0) {
									rowDataList.add(getElementWithXpath(ObjectReader.getProperty(table + "_XPATH")
											+ specificRow + "[" + (rowIndex + 1) + "]/td[" + (colIndex + 1) + "]")
													.getText().toLowerCase().replace("_", ""));
								} else {
									rowDataList.add(getPropertyWithXpath(ObjectReader.getProperty(table + "_XPATH")
											+ specificRow + "[" + (rowIndex + 1) + "]/td[" + (colIndex + 1) + "]/a",
											"text").toLowerCase().replace("_", ""));
								}
							}

							List<String> sortedList = new ArrayList<>();
							sortedList.addAll(rowDataList);

							Collections.sort(sortedList);
							StringBuffer mismatchOrder = new StringBuffer("");
							for (int j = 0; j < sortedList.size(); j++) {
								if (!StringUtils.equals(sortedList.get(j), rowDataList.get(j))) {
									mismatchOrder.append("; [" + sortedList.get(j) + ", " + rowDataList.get(j) + "]");
								}
							}

							if (StringUtils.contains(tableCloumns.get(colIndex).getAttribute("class"),
									"sorting_desc")) {
								sortingOrder = "Descending Order";
								Collections.reverse(sortedList);
							} else {
								sortingOrder = "Ascending Order";
							}
							if (!sortedList.equals(rowDataList)) {
								Reports.fail(
										"Verifying sorting order for the selected column '"
												+ tableCloumns.get(colIndex).getText() + "', it should be '"
												+ sortingOrder + "'",
										"Cause mismatches in expected and actual values " + mismatchOrder);
								testPass = false;
							}
						}
					}
				}
			}

			if (testPass) {
				Reports.pass("Verification for all columns sorting orders is successfull");
			}

		} catch (Exception e) {
			Reports.fail("I verified Sorting for all pages", "Verification failed due to " + e.getMessage());
			throw e;
		}
	}
	
	
	/**
	 * Verify information icon.
	 * 
	 * @param table  the table
	 * @param column the column
	 * @param info   the info
	 * @throws Exception the exception
	 */
	public static void VerifyInformationIcon(String table, String column, String info) throws Exception {
		try {
			logger.info("Verifying the table icon information");
			boolean testPass = true;
			String commonHeader = "/thead/tr/th";
			String commonRow = "/tbody/tr";
			int columnNumber = 0;

			List<WebElement> rows = null;
			List<WebElement> tableCloumns = getElementsWithXpath(
					ObjectReader.getProperty(table + "_XPATH") + commonHeader);
			int counter = 1;
			while (getElementsWithXpath(ObjectReader.getProperty(table + "_XPATH") + commonRow).size() <= 1) {
				if (getElementsWithXpath(ObjectReader.getProperty(table + "_XPATH") + commonRow).size() > 1
						|| counter == 90) {
					break;
				}
				Thread.sleep(1000);
				counter++;
			}

			int totalEntries = Integer.parseInt(
					StringUtils.substringBetween(getProperty("lblPaginationTotalPages", "Text"), "of ", " entries"));
			Select dropDown = new Select(getElement("recordPerPage"));
			String highestPageNumber = dropDown.getOptions().get(dropDown.getOptions().size() - 1).getText();
			if (totalEntries == 0) {
				Reports.pass("Table Doesn't contains any records");
			} else {
				selectByText("recordPerPageContainer", highestPageNumber);
				Thread.sleep(2000);
				int totalPages = totalEntries / Integer.parseInt(highestPageNumber);
				if (totalPages != 0) {
					rows = getElementsWithXpath(ObjectReader.getProperty(table + "_XPATH") + commonRow);

					for (int colIndex = 1; colIndex < tableCloumns.size(); colIndex++) {
						String colName = getPropertyWithXpath(
								(ObjectReader.getProperty(table + "_XPATH")) + commonHeader + "[" + colIndex + "]",
								"Text");
						if (StringUtils.equalsIgnoreCase(colName, column)) {
							columnNumber = colIndex;
							break;
						}
					}

					for (int i = 1; i <= totalPages; i++) {
						for (int rowIndex = 1; rowIndex < rows.size() - 1; rowIndex++) {
							String iconInfo = getPropertyWithXpath((ObjectReader.getProperty(table + "_XPATH"))
									+ "/tbody/tr[" + rowIndex + "]/td[" + columnNumber + "]//small[@class='popovers']",
									"data-content");
							if (!StringUtils.equalsAnyIgnoreCase(iconInfo, info)) {
								Reports.fail(
										"Verifying Icon Information for the Selected Column '" + column
												+ "', it should contains the information as'" + info,
										"But it contains information as '" + iconInfo + "'");
								testPass = false;
							}
						}

						if (verifyStaticObjectExist("btnPaginationNext", 1)) {
							getElement("btnPaginationNext").click();
							Thread.sleep(2000);
						}
					}
				}
			}

			if (totalEntries % Integer.parseInt(highestPageNumber) != 0) {
				rows = getElementsWithXpath(ObjectReader.getProperty(table + "_XPATH") + commonRow);
				for (int rowIndex = 1; rowIndex < rows.size() - 1; rowIndex++) {
					String iconInfo = getPropertyWithXpath((ObjectReader.getProperty(table + "_XPATH")) + "/tbody/tr["
							+ rowIndex + "]/td[" + columnNumber + "]//small[@class='popovers']", "data-content");
					if (!StringUtils.equalsAnyIgnoreCase(iconInfo, info)) {
						Reports.fail(
								"Verifying Icon Information for the Selected Column '" + column
										+ "', it should contains the information as'" + info,
								"But it contains information as '" + iconInfo + "'");
						testPass = false;
					}
				}
			}

			if (testPass) {
				Reports.pass("Verification for the information on " + column + " is succesfull");
			}
		} catch (Exception e) {
			Reports.fail("I verified Icon Information", "Verification failed due to " + e.getMessage());
			throw e;
		}
	}

	/**
	 * Verify information icon.
	 * 
	 * @param object the object
	 * @param info   the info
	 * @throws Exception the exception
	 */
	public static void VerifyInformationIcon(String object, String info) throws Exception {
		try {
			logger.info("Verifying the table icon information");
			String iconInfo = getProperty(object, "data-content");

			if (StringUtils.equalsAnyIgnoreCase(iconInfo, info)) {
				Reports.pass("Verifying Icon Information, it contains the information as'" + info + "'");
			} else {
				Reports.fail("Verifying Icon Information, it should contains the information as'" + info,
						"But it contains information as '" + iconInfo + "'");
			}
		} catch (Exception e) {
			Reports.fail("I verified Icon Information", "Verification failed due to " + e.getMessage());
			throw e;
		}
	}

	/**
	 * 
	 * This method is using for storing and getting the text
	 * 
	 */

	static String getValue;

	public static void getText(String object) throws Exception {
		try {
			Thread.sleep(2000);
			WebElement element = getElement(object);
			getValue = element.getAttribute("value");
//			System.out.println("get attribute "+getValue);
			if (getValue == null) {
				getValue = element.getText();
//				System.out.println("get text: "+getValue);
			}
			System.out.println(getValue);
			Reports.pass(getValue + " text displayed");

		} catch (Exception e) {

			Reports.fail("Unable to get text '" + object, e.getMessage());
		}
	}
	
	
//	public static void getelementclick(String object) throws Exception {
//		
//		driver.findElement(By.xpath(object)).click();
////		return null;
//
////		return waitForElementExist(By.xpath(object));
//
//	}

	/**
	 * Quit driver.
	 * 
	 * @throws InterruptedException
	 */
	public static void quitDriver() throws InterruptedException {
		if (null != StepDefs.driver) {
//			Thread.sleep(1000);
//        	driver.manage().timeouts().implicitlyWait(60, TimeUnit.SECONDS);
			StepDefs.driver.quit();
			StepDefs.driver = null;
		}
	}

	

}
