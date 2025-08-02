package com.pack.peddledigitals.drivers;

import java.net.MalformedURLException;
import java.net.URL;
import java.util.HashMap;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.ie.InternetExplorerDriver;
import org.openqa.selenium.ie.InternetExplorerOptions;
import org.openqa.selenium.remote.CapabilityType;
import org.openqa.selenium.remote.DesiredCapabilities;

import com.pack.peddledigitals.utils.AppData;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.remote.MobileCapabilityType;
import io.github.bonigarcia.wdm.WebDriverManager;

/**
 * The Enum DriverType.
 */
public enum DriverType implements DriverSetup {

    /** The firefox. */
    FIREFOX {
        public WebDriver getWebDriverObject() {
            WebDriverManager.firefoxdriver().setup();
            FirefoxOptions options = new FirefoxOptions();
            if (HEADLESS) {
                options.addArguments("headless");
            }
            return new FirefoxDriver(options);
        }
    },

    /** The chrome. */
    CHROME {
        public WebDriver getWebDriverObject() {
            System.setProperty("webdriver.chrome.driver", "../Drivers/chromedriver.exe");
            HashMap<String, Object> chromePreferences = new HashMap<>();
            chromePreferences.put("credentials_enable_service", false);
            chromePreferences.put("profile.password_manager_enabled", false);

            ChromeOptions options = new ChromeOptions();
            if (HEADLESS) {
                options.addArguments("headless");
            }
            options.setExperimentalOption("prefs", chromePreferences);
            options.setExperimentalOption("excludeSwitches", new String[]{"enable-automation"});   

            WebDriverManager.chromedriver().setup();
            return new ChromeDriver(options);
        }
    },

    /** The ie. */
    IE {
        public WebDriver getWebDriverObject() {
            WebDriverManager.iedriver().setup();
            InternetExplorerOptions options = new InternetExplorerOptions();
            options.setCapability(CapabilityType.ForSeleniumServer.ENSURING_CLEAN_SESSION, true);
            options.setCapability(InternetExplorerDriver.ENABLE_PERSISTENT_HOVERING, true);
            options.setCapability(InternetExplorerDriver.REQUIRE_WINDOW_FOCUS, true);
            return new InternetExplorerDriver(options);
        }
    },

    /** Android Mobile. */
    ANDROID {
        public WebDriver getWebDriverObject() {
            DesiredCapabilities caps = new DesiredCapabilities();
            caps.setCapability(MobileCapabilityType.DEVICE_NAME, AppData.properties.getProperty("deviceName"));
            caps.setCapability(MobileCapabilityType.PLATFORM_NAME, AppData.properties.getProperty("platformName"));
            caps.setCapability(MobileCapabilityType.PLATFORM_VERSION,
                    AppData.properties.getProperty("platformVersion"));
            caps.setCapability(MobileCapabilityType.AUTOMATION_NAME, "UiAutomator2");
            caps.setCapability("appPackage", AppData.properties.getProperty("appPackage"));
            caps.setCapability("appActivity", AppData.properties.getProperty("appActivity"));
            caps.setCapability("noReset", "true");
            caps.setCapability("unicodeKeyboard", "false");
            caps.setCapability("resetKeyboard", "true");            
            
//            caps.setCapability("noReset", true);

            try {
                return new AndroidDriver<>(new URL(AppData.properties.getProperty("appiumServerUrl")), caps);
            } catch (MalformedURLException e) {
                e.printStackTrace();
                return null;
            }
        }
    };

    /**
     * 
     */
    @Override
    public String toString() {
        return super.toString().toLowerCase();
    }

    /** The Constant HEADLESS. */
    public final static boolean HEADLESS = Boolean.valueOf(AppData.properties.getProperty("headless"));
}