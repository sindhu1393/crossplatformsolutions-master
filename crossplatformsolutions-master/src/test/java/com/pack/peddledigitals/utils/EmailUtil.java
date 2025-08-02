package com.pack.peddledigitals.utils;

import java.io.IOException;
import java.util.Properties;
import java.util.logging.Logger;

import javax.mail.Address;
import javax.mail.BodyPart;
import javax.mail.Flags;
import javax.mail.Folder;
import javax.mail.Message;
import javax.mail.Message.RecipientType;
import javax.mail.MessagingException;
import javax.mail.Session;
import javax.mail.Store;
import javax.mail.internet.MimeMultipart;
import javax.mail.search.FlagTerm;

import org.apache.commons.lang3.StringUtils;

import com.pack.peddledigitals.libraries.Library;

/**
 * The Class AppData.
 */
public class EmailUtil {

    static Logger logger = Logger.getLogger(Library.class.getName());
    public static DatabaseUtil dbUtil = new DatabaseUtil();
    private static String strsubjectFromDB = "";
    private static String strToRecipFromDB = "";
    private static String strCCRecipFromDB = "";
    private static String strBodyFromDB = "";
    private static String strEmailID = "";
    private static String strEmailPass = "";
    private static String strSubData = "";
    private static String strGmailSub = "";
    private static String strGmailTo = "";
    private static String strGmailCC = "";
    private static String strGmailBody = "";
    private static String strUserName = "";

    // ***********************************************************************************************
    /**
     * To validate if the email details match to the expected values in DB
     * @param userType
     * @throws IOException
     * @throws InterruptedException
     */
    // ***********************************************************************************************
    public static void validateEmail(String userType) throws IOException, InterruptedException {

        // Wait for the email to arrive
        Thread.sleep(80000);

        strUserName = TestDataReader.getProperty(userType + "Username");
        strsubjectFromDB = TestDataReader.getProperty(userType + "Subject");
        strToRecipFromDB = TestDataReader.getProperty(userType + "ToRecipients");
        strCCRecipFromDB = TestDataReader.getProperty(userType + "CcRecipients");
        strBodyFromDB = TestDataReader.getProperty(userType + "Body");
        strEmailID = TestDataReader.getProperty(userType + "EmailID");
        strEmailPass = TestDataReader.getProperty(userType + "EmailPassword");

        // To login to gmail and populate data from Gmail
        populateDataFromGmail();

        // Validation of Email content & reporting
        if (strsubjectFromDB.equalsIgnoreCase(strGmailSub)) {
            Reports.pass("Subject line of the email matched successfully. Displayed subject is :" + strGmailSub);
            logger.info("Displayed subject is :" + strGmailSub);
        } else {

            Reports.fail("Mismatch in Subject Line", "Expected :" + strsubjectFromDB + "Actual :" + strGmailSub);
            logger.info("Displayed subject is :" + strGmailSub + "Expected subject is :" + strsubjectFromDB);
        }

        // Validate "To" Recipients
        if (strToRecipFromDB.equalsIgnoreCase(strGmailTo)) {
            Reports.pass("To recipients of the email matched successfully. Displayed recipients are :" + strGmailTo);
            logger.info("Displayed To recipients are :" + strGmailTo);
        } else {
            Reports.fail("Mismatch in To recipients", "Expected :" + strToRecipFromDB + "Actual :" + strGmailTo);
            logger.info("Displayed To recipients are :" + strGmailTo + "Expected To recipients :" + strToRecipFromDB);

        }

        // Validate "Cc" Recipients
        if (strCCRecipFromDB.equalsIgnoreCase(strGmailCC)) {
            Reports.pass("Cc recipients of the email matched successfully. Displayed recipients are :" + strGmailCC);
            logger.info("Displayed Cc recipients are :" + strGmailCC);
        } else {
            Reports.fail("Mismatch in Cc recipients", "Expected :" + strCCRecipFromDB + "Actual :" + strGmailCC);
            logger.info("Displayed Cc recipients are :" + strGmailCC + "Expected Cc recipients :" + strCCRecipFromDB);

        }

        // Validate Email Body
        if (strBodyFromDB.equalsIgnoreCase(strGmailBody)) {
            Reports.pass("Body of the email matched successfully. Displayed body is :" + strGmailBody);
            logger.info("Displayed email body is :" + strGmailBody);
        } else {
            Reports.fail("Mismatch in Email Body", "Expected :" + strBodyFromDB + "Actual :" + strGmailBody);
            logger.info("Displayed body is :" + strGmailBody + "Expected subject is :" + strBodyFromDB);

        }

    }

    /**
     * To populate Subject, To, Cc and Body from Gmail
     */
    private static void populateDataFromGmail() {
        try {
            String emailToLogin = strEmailID;
            String passwordToLogin = strEmailPass;
            Store store = gmailLogin(emailToLogin, passwordToLogin);
            Folder emailFolder = store.getFolder("Inbox");
            emailFolder.open(Folder.READ_WRITE);
            Message[] messages = emailFolder.search(new FlagTerm(new Flags(Flags.Flag.SEEN), false));
            Message message = (Message) messages[messages.length - 1];
            MimeMultipart mimeMultipart = (MimeMultipart) message.getContent();
            String mailBody = getTextFromMimeMultipart(mimeMultipart);
            strGmailBody = mailBody.split("<https")[0].replace("\n", "").replace("\r", "").trim();
            strGmailSub = message.getSubject();
            StringBuffer toReciepentsList = new StringBuffer();
            StringBuffer ccReciepentsList = new StringBuffer();
            for (Address addrs : message.getRecipients(RecipientType.TO)) {
                toReciepentsList.append(";" + (StringUtils.contains(addrs.toString(), "<")
                        ? StringUtils.substringBetween(addrs.toString(), "<", ">").trim()
                        : addrs.toString().trim()));
            }
            strGmailTo = toReciepentsList.toString().replace(";", "").trim();

            for (Address addrs : message.getRecipients(RecipientType.CC)) {
                ccReciepentsList.append(";" + (StringUtils.contains(addrs.toString(), "<")
                        ? StringUtils.substringBetween(addrs.toString(), "<", ">").trim()
                        : addrs.toString().trim()));
            }

            strGmailCC = ccReciepentsList.toString().replace(";", "").trim();
        } catch (Exception e) {
            e.getStackTrace();
        }

    }

    /**
     * Gets the text from mime multipart.
     * @param mimeMultipart the mime multipart
     * @return the text from mime multipart
     * @throws MessagingException the messaging exception
     * @throws IOException Signals that an I/O exception has occurred.
     */
    private static String getTextFromMimeMultipart(MimeMultipart mimeMultipart) throws MessagingException, IOException {
        String result = "";
        int count = mimeMultipart.getCount();
        for (int i = 0; i < count; i++) {
            BodyPart bodyPart = mimeMultipart.getBodyPart(i);
            if (bodyPart.isMimeType("text/plain")) {
                result = result + "" + bodyPart.getContent();
                break;
            } else if (bodyPart.isMimeType("text/html")) {
                String html = (String) bodyPart.getContent();
                result = result + "\n" + org.jsoup.Jsoup.parse(html).text();
            } else if (bodyPart.getContent() instanceof MimeMultipart) {
                result = result + getTextFromMimeMultipart((MimeMultipart) bodyPart.getContent());
            }
        }
        return result;
    }

    /**
     * Gmail login.
     * @return the store
     * @throws Exception the exception
     */
    private static Store gmailLogin(String emailId, String password) {
        System.out.println("Credentials while logging into gmail is " + emailId + " password is :" + password);
        try {
            if (!StringUtils.isEmpty(emailId) && !StringUtils.isEmpty(password)) {
                final String SSL_FACTORY = "javax.net.ssl.SSLSocketFactory";
                Properties props = System.getProperties();
                props.setProperty("mail.imap.socketFactory.class", SSL_FACTORY);
                props.setProperty("mail.imap.socketFactory.fallback", "false");
                props.setProperty("mail.imap.port", "993");
                props.setProperty("mail.imap.socketFactory.port", "993");
                Session session = Session.getDefaultInstance(System.getProperties(), null);
                Store store = session.getStore("imap");
                store.connect("imap.googlemail.com", 993, emailId, password);
                return store;
            } else {
                return null;
            }
        } catch (Exception e) {
            try {
                Reports.fail("Unable to login to Gmail account", "Please check the credentials" + e.getStackTrace());
                return null;
            } catch (IOException e1) {
                e1.printStackTrace();
                return null;
            }
        }
    }

    /**
     * To check if a String is empty or Null
     * @param strValue to be checked for
     * @return True if the String is empty or Null else return false
     */
    public static boolean isNullOrEmpty(String strValue) {
        if (strValue != null && !strValue.isEmpty())
            return false;
        return true;
    }

}
