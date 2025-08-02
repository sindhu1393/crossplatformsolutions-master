package com.pack.peddledigitals.utils;

import java.net.URL;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;

import io.appium.java_client.remote.MobileCapabilityType;
import junit.framework.Assert;

public class WhatsApp {

	private WebDriver driver;

	@Before
	public void setUp() throws Exception {

		// set up appium and tell from where it can install the apk file from
		// computer to device
		DesiredCapabilities capabilities = new DesiredCapabilities();
		capabilities.setCapability("device", "Android");
		capabilities.setCapability("deviceName", "a071827e");
		capabilities.setCapability("udid", "a071827e");
		capabilities.setCapability("platformName", "Android");
		capabilities.setCapability("platformVersion", "9");
		capabilities.setCapability("appPackage", "com.whatsapp");
		capabilities.setCapability("appActivity", "com.whatsapp.HomeActivity");
		// The URL where the hub will start
		driver = new RemoteWebDriver(new URL("http://127.0.0.1:4723/wd/hub"),
				capabilities);

	}

	@After
	public void tearDown() throws Exception {
		driver.quit();
	}

	@Test
	public void whatsAppinstall() {
		// Find and click the accept button
		WebElement accept = driver.findElement(By
				.id("com.whatsapp:id/eula_accept"));
		accept.click();
		// Verify nect page title after you click accept button
		Assert.assertEquals("Verify your phone number",
				driver.findElement(By.id("android:id/action_bar_title"))
						.getText());
	}

}