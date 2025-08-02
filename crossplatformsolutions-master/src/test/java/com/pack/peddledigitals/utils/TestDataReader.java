package com.pack.peddledigitals.utils;

import static com.pack.peddledigitals.stepdefs.StepDefs.clientWithEpId;

import java.io.BufferedReader;
import java.io.FileReader;
import java.util.HashMap;
import java.util.logging.Logger;

import org.apache.commons.lang.StringUtils;

/**
 * The Class TestDataReader.
 */
public class TestDataReader {

    /** The logger. */
    static Logger logger = Logger.getLogger(TestDataReader.class.getName());

    public static String dataSource;

    public static DatabaseUtil db = new DatabaseUtil();
    /** The data. */
    public static HashMap<String, Object> data = null;

    static {
        /** The br. */
        BufferedReader br = null;
        if (data == null) {
            data = new HashMap<>();
            try {
                String csvSplitBy = AppData.getProperty("csvSplitBy");
                String[] files = AppData.getProperty("testData").split(";");

                for (String file : files) {
                    logger.info("Fetching the data from " + file + " ...");
                    String line = "";
                    br = new BufferedReader(
                            new FileReader(System.getProperty("user.dir") + "/src/test/resources/" + file));
                    String[] colHeader = br.readLine().split(csvSplitBy);

                    while ((line = br.readLine()) != null) {
                        String[] rows = line.split(csvSplitBy);
                        for (int i = 1; i < rows.length; i++) {
                            data.put(rows[0].trim().toUpperCase().replaceAll(" ", "_") + "_"
                                    + colHeader[i].trim().toUpperCase().replaceAll(" ", "_"), handleDoubleQuotes(rows[i]));
                        }
                    }
                }
            } catch (Exception e) {
                logger.info(e.getMessage());
            }
        }
    }
    
    public static String handleDoubleQuotes(String value) {
        value = value.replace("\"\"", "\"").replace("$$", ",");
        int index = value.indexOf("\"", 0);
        if (index == 0) {
            value = value.replaceFirst("\"", "");
        }
        index = value.indexOf("\"", value.length() - 1);
        if (index != -1 && index == value.length() - 1) {
            value = value.substring(0, value.length() - 1);
        }
        return value;
    }

    public static String getProperty(String property) {
        String testData = "";
        if (StringUtils.isEmpty(clientWithEpId)) {
            testData = (String) data.get(property.replaceAll(" ", "_").toUpperCase().trim());
        } else {
            testData = DatabaseUtil.getTestData(clientWithEpId, property);
        }

        if (StringUtils.isEmpty(testData)) {
            testData = (String) data.get(property.replaceAll(" ", "_").toUpperCase().trim());
        }
        return testData;
    }
}
