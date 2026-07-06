package com.test;

import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.utility.ExcelUtility;
import com.utility.LoggerUtility;
import com.base.BaseTest;
import com.pages.HomePage;
import com.pages.LoginPage;

@Listeners(com.utility.TestListener.class)
public class HomeTest extends BaseTest {

    HomePage home;
    LoginPage login;

    @BeforeMethod
    public void loginApplication() throws Exception {

        LoggerUtility.logger.info("========== Login Started ==========");

        ExcelUtility excel = new ExcelUtility(
                config.getLoginExcelPath(),
                "Login");

        LoggerUtility.logger.info("Reading Login Credentials from Excel");

        String username = excel.getCellData(1, 0);
        String password = excel.getCellData(1, 1);

        login = PageFactory.initElements(driver, LoginPage.class);

        login.login(username, password);

        LoggerUtility.logger.info("Login Successful");

    }

    @Test
    public void verifyHomePage() {

        try {

            LoggerUtility.logger.info("========== Home Page Test Started ==========");

            home = PageFactory.initElements(driver, HomePage.class);

            LoggerUtility.logger.info("Verifying Home Page");

            Assert.assertTrue(home.verifyHomePage());

            LoggerUtility.logger.info("Home Page Verified Successfully");

            LoggerUtility.logger.info("========== Home Page Test Completed ==========");

        } catch (Exception e) {

            LoggerUtility.logger.error("Home Page Test Failed", e);

            throw e;

        }

    }

    @Test
    public void verifyLogout() {

        try {

            LoggerUtility.logger.info("========== Logout Test Started ==========");

            home = PageFactory.initElements(driver, HomePage.class);

            LoggerUtility.logger.info("Clicking Logout Button");

            home.logout();

            LoggerUtility.logger.info("Logout Successful");

            LoggerUtility.logger.info("========== Logout Test Completed ==========");

        } catch (Exception e) {

            LoggerUtility.logger.error("Logout Test Failed", e);

            throw e;

        }

    }

}