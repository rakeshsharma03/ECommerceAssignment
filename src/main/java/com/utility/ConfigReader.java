package com.utility;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ConfigReader {

    Properties properties;

    public ConfigReader() {

        properties = new Properties();

        try {
            FileInputStream file = new FileInputStream(
                    "C:\\AutomationTesting\\ECommerce-Application\\src\\main\\resources\\config.properties");

            properties.load(file);

        } catch (IOException e) {
            e.printStackTrace();
        }

    }
    
    public String getLoginExcelPath() {
        return properties.getProperty("loginExcelPath");
    }

    public String getBillingExcelPath() {
        return properties.getProperty("billingExcelPath");
    }

    public String getBrowser() {
        return properties.getProperty("browser");
    }

    public String getUrl() {
        return properties.getProperty("url");
    }

    public String getUsername() {
        return properties.getProperty("username");
    }

    public String getPassword() {
        return properties.getProperty("password");
    }

    public int getImplicitWait() {
        return Integer.parseInt(properties.getProperty("implicitWait"));
    }

    public int getExplicitWait() {
        return Integer.parseInt(properties.getProperty("explicitWait"));
    }

    public boolean isHeadless() {
        return Boolean.parseBoolean(properties.getProperty("headless"));
    }

    public String getScreenshotPath() {
        return properties.getProperty("screenshotPath");
    }

    public String getReportPath() {
        return properties.getProperty("reportPath");
    }
    public String getFramework() {
        return properties.getProperty("framework");
    }

    public String getTester() {
        return properties.getProperty("tester");
    }
    
    public String getFirstName() {
        return properties.getProperty("firstname");
    }

    public String getLastName() {
        return properties.getProperty("lastname");
    }

    public String getEmail() {
        return properties.getProperty("email");
    }

    public String getCompany() {
        return properties.getProperty("company");
    }

    public String getCountry() {
        return properties.getProperty("country");
    }

    public String getState() {
        return properties.getProperty("state");
    }

    public String getCity() {
        return properties.getProperty("city");
    }

    public String getAddress1() {
        return properties.getProperty("address1");
    }

    public String getAddress2() {
        return properties.getProperty("address2");
    }

    public String getZipCode() {
        return properties.getProperty("zipcode");
    }

    public String getPhone() {
        return properties.getProperty("phone");
    }

    public String getFax() {
        return properties.getProperty("fax");
    }
}