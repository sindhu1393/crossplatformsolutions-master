package com.pack.peddledigitals.utils;

import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

import org.apache.commons.io.FileUtils;
import org.apache.commons.lang3.StringUtils;
import org.apache.log4j.Logger;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.testng.asserts.SoftAssert;

import com.pack.peddledigitals.libraries.Library;
import com.pack.peddledigitals.stepdefs.StepDefs;
import com.relevantcodes.extentreports.ExtentReports;
import com.relevantcodes.extentreports.ExtentTest;
import com.relevantcodes.extentreports.LogStatus;

/**
 * The Class Reports.
 */
public class Reports {

    public static Logger logger = Logger.getLogger(Reports.class.getName());

    /** The extent. */
    public static ExtentReports extent;

    /** The test. */
    public static ExtentTest test;

    /** The config. */
    public static Map<String, String> config;

    /** The report file. */
    public static String reportFile;

    /** The fail count. */
    public static int failCount = 0;

    /** Soft Assertion *. */
    public static SoftAssert softAssert;

    public static Map<String, String> testMap;

    public static String testCaseName;

    public static String screenShortFolder;

    /**
     * To create the new report.
     * @param reportFolder the report folder
     * @param tcName the tc name
     * @throws Exception the exception
     */
    public static void createNewReport(String tcName) throws Exception {
        File fileDirectry = new File(System.getProperty("user.dir") + "/" + AppData.getProperty("report_folder")
                + "/report-" + Library.getDate());
        if (!fileDirectry.exists()) {
            fileDirectry.mkdir();
        }
        screenShortFolder = System.getProperty("user.dir") + "/" + AppData.getProperty("report_folder") + "/report-"
                + Library.getDate();
        reportFile = screenShortFolder + "/" + tcName + "_" + Library.getDate("hhMMsss") + ".html";
        extent = new ExtentReports(reportFile, true);
        testMap = new HashMap<String, String>();
    }

    /**
     * To add the test in report.
     * @param reportFolder the report folder
     * @param reportName the tc name
     * @param description the description
     * @param iteration the iteration
     * @throws Exception the exception
     */
    public static void startTest(String reportName, String scenarioName) throws Exception {
        if (extent == null) {
            createNewReport(reportName);
        }

        if (scenarioName != null) {
            testCaseName = scenarioName;
            test = extent.startTest(scenarioName);
            testMap.put(testCaseName, "PASS");
        }
    }

    /**
     * To define the success message.
     * @param message the message
     * @throws IOException
     */
    public static void pass(String message) throws IOException {
        logger.info(message);
        test.log(LogStatus.PASS, message);
        if (StringUtils.equalsIgnoreCase(AppData.getProperty("screenshortForSuccessStep"), "Yes")) {
            String file_path = screenShortFolder + "/screenshots/" + Library.getDate("hhMMsss") + "_Pass" + ".jpg";
            File scrFile = ((TakesScreenshot) StepDefs.driver).getScreenshotAs(OutputType.FILE);
            FileUtils.copyFile(scrFile, new File(file_path));
            test.log(LogStatus.INFO, "Snapshot below: " + test.addScreenCapture(file_path));
        }
    }

    /**
     * To define the Failure message.
     * @param message the message
     * @throws IOException
     */
    public static void fail(String message, String cause) throws IOException {
        logger.info(message + " Reason: " + cause);
        test.log(LogStatus.FAIL, message);
        testMap.put(testCaseName, "FAIL");
        String file_path = screenShortFolder + "/screenshots/" + Library.getDate("hhMMsss") + "_Fail" + ".jpg";
        if (StepDefs.driver != null) {
            File scrFile = ((TakesScreenshot) StepDefs.driver).getScreenshotAs(OutputType.FILE);
            FileUtils.copyFile(scrFile, new File(file_path));
            test.log(LogStatus.INFO, cause + "\n Snapshot below: " + test.addScreenCapture(file_path));
        } else {
            test.log(LogStatus.INFO, cause);
        }
        failCount++;
    }

    public static void warning(String message) throws IOException {
        test.log(LogStatus.WARNING, message);
        String file_path = screenShortFolder + "/screenshots/" + Library.getDate("hhMMsss") + "_Warning" + ".jpg";
        File scrFile = ((TakesScreenshot) StepDefs.driver).getScreenshotAs(OutputType.FILE);
        FileUtils.copyFile(scrFile, new File(file_path));
        test.log(LogStatus.INFO, "Snapshot below: " + test.addScreenCapture(file_path));
    }

    /**
     * To define the finishWithfail.
     * @param message the message
     * @throws IOException
     */
    public static void finishWithfail(String message) throws IOException {
        test.log(LogStatus.FAIL, message);
        testMap.put(testCaseName, "FAIL");
        failCount++;
    }

    /**
     * To define the Skip message.
     * @param tcName the tc name
     * @param iteration the iteration
     */
    public static void skip(String tcName, int iteration) {
        info(testCaseName + " Run mode has been mentioned as 'No'");
        testMap.put(testCaseName, "SKIP");
        test.log(LogStatus.SKIP, "Run mode has been mentioned as 'No'");
    }

    /**
     * To complete the report.
     * @throws Exception
     */
    public static void finishTest() throws Exception {
        extent.endTest(test);
        extent.flush();
        if (failCount != 0) {
            softAssert = new SoftAssert();
            softAssert.fail();
        }
    }

    /**
     * To print the regular output.
     * @param message the message
     */
    public static void info(String message) {
        logger.info(message);
    }
}