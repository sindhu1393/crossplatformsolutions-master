package com.pack.peddledigitals.drivers;

import static com.pack.peddledigitals.drivers.DriverType.CHROME;

import org.apache.commons.lang3.StringUtils;
import org.openqa.selenium.WebDriver;

import com.pack.peddledigitals.utils.AppData;

/**
 * A factory for creating Driver objects.
 */
public class DriverFactory {

    /**
     * Gets the driver.
     * @return the driver	
     */
    public WebDriver getDriver() {
        DriverType driverType = CHROME;
        String browser = AppData.properties.getProperty("browser");
        if (StringUtils.equalsIgnoreCase(AppData.properties.getProperty("applicationType"), "MOBILE APP")) {
            try {
                driverType = DriverType.valueOf(AppData.properties.getProperty("platformName").toUpperCase());
            } catch (Exception exception) {
                throw exception;
            }
        } else {
            try {
                driverType = DriverType.valueOf(browser.toUpperCase());
            } catch (Exception exception) {
                throw exception;
            }
        }
        return driverType.getWebDriverObject();
    }
}
