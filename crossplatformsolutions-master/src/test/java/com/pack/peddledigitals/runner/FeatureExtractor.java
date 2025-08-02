package com.pack.peddledigitals.runner;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

import com.pack.peddledigitals.utils.AppData;
import com.pack.peddledigitals.utils.DatabaseUtil;
import com.pack.peddledigitals.utils.ExcelReaderUtil;

public class FeatureExtractor {

    public ArrayList<String> featureList = new ArrayList<>();
    public ArrayList<String> moduleList = new ArrayList<>();
    public static Map<String, String> featureEndPoints = new HashMap<>();
    ExcelReaderUtil excel = new ExcelReaderUtil(
            System.getProperty("user.dir") + AppData.getProperty("testSuiteDriver"));
    String[] feature;
    String[] modules;

    /**
     * This method should read Test Suite Driver and get the list of feature names in array
     * @return
     */
    public String[] getFeatures() {
        modules = getRunnableModules();
        for (int i = 0; i < modules.length; i++) {
            String sheetName = modules[i].split(",")[0];
            String endpointList = DatabaseUtil.getEndpoints(modules[i].split(",")[1]);
            int rows = excel.getRowCount(sheetName);
            if (Boolean.parseBoolean(AppData.getProperty("runAllFeaturesAgainstEPInSequentialOrder"))) {
                for (int k = 0; k < endpointList.split(";").length; k++) {
                    for (int rNum = 2; rNum <= rows; rNum++) {
                        String featureName = excel.getCellData(sheetName, "FeatureName", rNum);
                        String runMode = excel.getCellData(sheetName, "Runmode", rNum);
                        if (runMode.equalsIgnoreCase("YES")) {
                            featureEndPoints.put(featureName.replace("-", " ").toUpperCase(), endpointList);
                            featureList.add(featureName);
                        }
                    }
                }
            } else {
                for (int rNum = 2; rNum <= rows; rNum++) {
                    String featureName = excel.getCellData(sheetName, "FeatureName", rNum);
                    String runMode = excel.getCellData(sheetName, "Runmode", rNum);
                    if (runMode.equalsIgnoreCase("YES")) {
                        featureEndPoints.put(featureName.replace("-", " ").toUpperCase(), endpointList);
                        for (int k = 0; k < endpointList.split(";").length; k++) {
                            featureList.add(featureName);
                        }
                    }
                }
            }

        }
        feature = featureList.stream().toArray(String[]::new);
        return feature;
    }

    public String[] getRunnableModules() {
        String sheetName = AppData.getProperty("masterSheetName");
        int rows = excel.getRowCount(sheetName);
        for (int rNum = 2; rNum <= rows; rNum++) {
            String moduleName = excel.getCellData(sheetName, "ModulesID", rNum);
            String runMode = excel.getCellData(sheetName, "Runmode", rNum);
            if (runMode.equalsIgnoreCase("YES")) {
                String client = excel.getCellData(sheetName, "Client", rNum);
                moduleList.add(moduleName + "," + client);
            }
        }
        modules = moduleList.stream().toArray(String[]::new);
        return modules;
    }

}
