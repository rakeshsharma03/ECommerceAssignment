package com.test;

import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.utility.ExcelUtility;
import com.utility.LoggerUtility;
import com.base.BaseTest;
import com.pages.CartPage;
import com.pages.LoginPage;
import com.pages.ProductPage;
import com.pages.SearchPage;

@Listeners(com.utility.TestListener.class)
public class AddToCartTest extends BaseTest {

    LoginPage login;
    SearchPage search;
    ProductPage product;
    CartPage cart;

    @BeforeMethod
    public void loginApplication() throws Exception {

        LoggerUtility.logger.info("========== Login Started ==========");

        ExcelUtility excel = new ExcelUtility(
                config.getLoginExcelPath(),
                "Login");

        LoggerUtility.logger.info("Reading Login Credentials from Excel");

        login = PageFactory.initElements(driver, LoginPage.class);

        login.login(
                excel.getCellData(1, 0),
                excel.getCellData(1, 1));

        LoggerUtility.logger.info("Login Successful");
    }

    @Test
    public void verifyAddToCart() {

        try {

            LoggerUtility.logger.info("========== Add To Cart Test Started ==========");

            search = PageFactory.initElements(driver, SearchPage.class);
            cart = PageFactory.initElements(driver, CartPage.class);
            product = PageFactory.initElements(driver, ProductPage.class);

            LoggerUtility.logger.info("Searching Product : computer");

            search.searchProduct("computer");

            Assert.assertTrue(search.verifySearchPage());

            LoggerUtility.logger.info("Search Page Verified");
            
            LoggerUtility.logger.info("Sorting Product By Price : Low To High");

            search.sortByPriceLowToHigh();

            LoggerUtility.logger.info("Sorting Completed Successfully");

            LoggerUtility.logger.info("========== Search And Sort Test Completed ==========");

            LoggerUtility.logger.info("Opening Product Details Page");

            cart.clickFirstAddToCart();

            Assert.assertTrue(product.verifyProductPage());

            LoggerUtility.logger.info("Product Details Page Verified");

            LoggerUtility.logger.info("Adding Product To Cart");

            product.clickFinalAddToCart();

            Assert.assertTrue(cart.verifySuccessMessage());

            LoggerUtility.logger.info("Product Successfully Added");

            LoggerUtility.logger.info("Opening Shopping Cart");

            cart.openShoppingCart();

            Assert.assertTrue(cart.verifyProductInCart());

            LoggerUtility.logger.info("Product Verified In Shopping Cart");

            LoggerUtility.logger.info("========== Add To Cart Test Completed Successfully ==========");

        } catch (Exception e) {

            LoggerUtility.logger.error("Add To Cart Test Failed", e);

            throw e;
        }
    }
}