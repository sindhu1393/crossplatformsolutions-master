package com.pack.peddledigitals.drivers;

import org.openqa.selenium.WebDriver;

/**
 * The Class DriverBase.
 */
public class DriverBase {

    /**
     * Gets the driver.
     * @return the driver
     */
    public static WebDriver getDriver() {
        return new DriverFactory().getDriver();
    }
}