package com.pack.peddledigitals.utils;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.HashMap;
import java.util.Hashtable;
import java.util.logging.Logger;

import org.apache.commons.collections.MapUtils;
import org.apache.commons.lang3.StringUtils;

import com.pack.peddledigitals.libraries.Library;
import com.pack.peddledigitals.stepdefs.StepDefs;

public class DatabaseUtil {

    public static Connection conn = null;
    public static Statement stmt;
    public static ResultSet results = null;
    public static String DB_URL = AppData.getProperty("DB_URL");
    public static String DB_USER = AppData.getProperty("DB_USER");
    public static String DB_PASSWORD = AppData.getProperty("DB_PASSWORD");
    public static String DBdriver = AppData.getProperty("DBdriver");
    public static int columnCount;
    public static int rowCount;
    public static String value;
    public static HashMap<String, Object> epData = new HashMap<>();
    public static HashMap<String, String> epInfo = new HashMap<>();
    public Hashtable<String, String> dataTable;
    public static String DBTableEPList = "endpointlist";
    public static String DBTableEPConfig = "endpointconfig";
    public static int size;
    public static String clientName;
    public static String endPointName;
    public static String IdNumber;
    public static String strDynamicAttributes;

    static Logger logger = Logger.getLogger(Library.class.getName());

    /**
     * Static Block to query EPlist table
     */
    static {
        if (conn == null && MapUtils.isEmpty(epData)) {
            try {
                getConnection();
                String query = "SELECT * FROM " + DBTableEPList + " Where Run='Yes'";
                results = stmt.executeQuery(query);
                while (results.next()) {
                    clientName = results.getString("Client");
                    IdNumber = results.getString("Id");
                    fetchEndPointInfo(IdNumber);
                    for (String entry : epInfo.keySet()) {
                        epData.put((IdNumber + "_" + clientName + "_" + entry).toUpperCase().replace(" ", "_"),
                                epInfo.get(entry));
                    }
                }
            } catch (Exception e) {
                logger.info(e.getMessage());
            }
        }
    }

    public static void getConnection() throws Exception {
        if (conn == null) {
            Class.forName(DBdriver).newInstance();
            conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
            stmt = conn.createStatement();
        }
    }

    public static void closeConnection() throws Exception {
        if (results != null) {
            results.close();
        }

        if (stmt != null) {
            stmt.close();
        }

        if (conn != null) {
            conn.close();
        }
    }

    /**
     * To retrieve EP info
     * @param id
     * @return
     */
    public static void fetchEndPointInfo(String idNumber) {
        try {
            getConnection();
            String query = "Select *  from " + DBTableEPConfig + " Where EpId = '" + idNumber + "'";
            results = stmt.executeQuery(query);
            while (results.next()) {
                epInfo.put(results.getString("AttributeName"), results.getString("AttributeValue"));
            }
        } catch (Exception e) {
            logger.info(e.getMessage());
        }
    }

    public static void fetchEndPointId(String idNumber) {
        try {
            getConnection();
            String query = "Select *  from " + DBTableEPList;
            results = stmt.executeQuery(query);
            while (results.next()) {
                epInfo.put(results.getString("AttributeName"), results.getString("AttributeValue"));
            }
        } catch (Exception e) {
            logger.info(e.getMessage());
        }
    }

    public static String getTopClientWithEpId(String clientName) {
        try {
            getConnection();
            String query = "Select Id from " + DBTableEPList + " Where Run='Yes' And Client = '" + clientName
                    + "' LIMIT 1";
            results = stmt.executeQuery(query);
            if (results.next()) {
                return results.getString("Id") + "_" + clientName;
            }
        } catch (Exception e) {
            logger.info(e.getMessage());
        }
        return null;
    }

    /**
     * To get test data
     * @param endpoint
     * @param property
     * @return
     */
    public static String getTestData(String endpoint, String property) {
        String testData = "";
        try {
            testData = epData.get((endpoint + "_" + property).toUpperCase().trim().replaceAll(" ", "_")).toString();
            logger.info("Test Data is :" + testData + " For the property :" + property);
        } catch (Exception e) {
            testData = "";
        }
        return testData;
    }

    /**
     * To get endpoints from epData list
     * @param client
     * @return
     */
    public static String getEndpoints(String clientName) {
        String clientWithEPList = "";
        for (String client : clientName.split(";")) {
            for (String key : epData.keySet()) {
                if (StringUtils.containsIgnoreCase(key, "_" + client + "_")) {
                    if (!StringUtils.containsIgnoreCase(clientWithEPList, key.substring(0, key.lastIndexOf("_")))) {
                        clientWithEPList = clientWithEPList + ";" + key.substring(0, key.lastIndexOf("_"));
                    }
                }
            }
        }
        return StringUtils.isNotEmpty(clientWithEPList) ? clientWithEPList.substring(1, clientWithEPList.length()) : "";
    }

    /**
     * To get ID value from String clientWithEndPoint
     * @return ID
     */
    public static String getIDFromclientWithEndPoint() {
        String strId = StepDefs.clientWithEpId;
        String[] strIdArray = strId.split("_");
        strId = strIdArray[1].trim();
        return strId;
    }
}