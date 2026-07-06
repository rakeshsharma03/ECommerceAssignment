package com.base;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import com.utility.ConfigReader;

public class BaseTest {

    public static  WebDriver driver;
    protected ConfigReader config;

    @BeforeMethod
    public void setup() {

         config = new ConfigReader();

        driver = BrowserFactory.BrowserOptions(
                driver,
                config.getBrowser(),
                config.getUrl()
        );

    }

    @AfterMethod
    public void tearDown() throws Exception {

        if (driver != null) {
            BrowserFactory.EndBrowser(driver);
        }

    }
}