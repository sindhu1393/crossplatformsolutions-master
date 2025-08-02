package com.pack.peddledigitals.runner;

import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

import com.pack.peddledigitals.stepdefs.StepDefs;
import com.pack.peddledigitals.utils.Reports;

import cucumber.api.CucumberOptions;

public class CustomRunner {
    @CucumberOptions(features = "src/test/resources/Features", glue = "com/pack/peddledigitals/stepdefs", format = {
            "pretty", "html:target/featuretest/test-output", "json:target/featuretest/json_output/cucumber.json",
            "junit:target/featuretest/junit_xml/cucumber.xml" }, monochrome = true, strict = true, dryRun = false)

    public class Runner extends CustomAbstractTestNGCucumberTests {
        @BeforeClass
        public void setup() throws Exception {
            StepDefs.reportName = "report-summary";
        }

        @AfterClass
        public void teardown() throws Exception {
            Reports.finishTest();
        }
    }

}
