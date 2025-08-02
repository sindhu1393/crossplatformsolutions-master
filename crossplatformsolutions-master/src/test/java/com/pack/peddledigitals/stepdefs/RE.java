package com.pack.peddledigitals.stepdefs;

import java.io.IOException;

import com.pack.peddledigitals.libraries.Library;
import com.pack.peddledigitals.utils.Reports;

import cucumber.api.java.en.When;

public class RE {
	
	@When("^I download the RE profile resume$")
	public static void downloadResume() throws IOException {
		try {
			Library.click("clk_DownloadResume", "");
			Thread.sleep(2000);
			
			Reports.pass("Successfully download RE profile resume ");
		} catch (Exception e) {
			Reports.fail("Unable to download RE profile resume", e.getMessage());
		}
	}

}
