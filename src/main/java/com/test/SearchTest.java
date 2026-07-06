package com.test;

import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.utility.ExcelUtility;
import com.utility.LoggerUtility;
import com.base.BaseTest;
import com.pages.LoginPage;
import com.pages.SearchPage;

@Listeners(com.utility.TestListener.class)
public class SearchTest extends BaseTest {

    LoginPage login;
    SearchPage search;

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
    public void verifySearchProduct() {

        try {

            LoggerUtility.logger.info("========== Search Product Test Started ==========");

            search = PageFactory.initElements(driver, SearchPage.class);

            LoggerUtility.logger.info("Searching Product : computer");

            search.searchProduct("computer");

            Assert.assertTrue(search.verifySearchPage());

            LoggerUtility.logger.info("Search Completed Successfully");

            LoggerUtility.logger.info("========== Search Product Test Completed ==========");

        } catch (Exception e) {

            LoggerUtility.logger.error("Search Product Test Failed", e);

            throw e;

        }

    }

    @Test
    public void verifySearchAndSort() {

        try {

            LoggerUtility.logger.info("========== Search And Sort Test Started ==========");

            search = PageFactory.initElements(driver, SearchPage.class);

            LoggerUtility.logger.info("Searching Product : computer");

            search.searchProduct("computer");

            Assert.assertTrue(search.verifySearchPage());

            LoggerUtility.logger.info("Search Successful");

            LoggerUtility.logger.info("Sorting Product By Price : Low To High");

            search.sortByPriceLowToHigh();

            LoggerUtility.logger.info("Sorting Completed Successfully");

            LoggerUtility.logger.info("========== Search And Sort Test Completed ==========");

        } catch (Exception e) {

            LoggerUtility.logger.error("Search And Sort Test Failed", e);

            throw e;

        }

    }

}