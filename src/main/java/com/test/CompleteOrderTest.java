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
import com.pages.CheckoutPage;
import com.pages.LoginPage;
import com.pages.OrderConfirmationPage;
import com.pages.ProductPage;
import com.pages.SearchPage;

@Listeners(com.utility.TestListener.class)
public class CompleteOrderTest extends BaseTest {

    LoginPage login;
    SearchPage search;
    CartPage cart;
    ProductPage product;
    CheckoutPage checkout;
    OrderConfirmationPage order;

    @BeforeMethod
    public void loginApplication() throws Exception {

        LoggerUtility.logger.info("========== Login Started ==========");

        ExcelUtility loginExcel = new ExcelUtility(
                config.getLoginExcelPath(),
                "Login");

        LoggerUtility.logger.info("Reading Login Data from Excel");

        String username = loginExcel.getCellData(1, 0);
        String password = loginExcel.getCellData(1, 1);

        login = PageFactory.initElements(driver, LoginPage.class);

        login.login(username, password);

        LoggerUtility.logger.info("Login Successful");
    }

    @Test
    public void verifyCompleteOrder() throws Exception {

        LoggerUtility.logger.info("========== Complete Order Test Started ==========");

        ExcelUtility billingExcel = new ExcelUtility(
                config.getBillingExcelPath(),
                "Billing");

        LoggerUtility.logger.info("Reading Billing Details from Excel");

        search = PageFactory.initElements(driver, SearchPage.class);
        cart = PageFactory.initElements(driver, CartPage.class);
        product = PageFactory.initElements(driver, ProductPage.class);
        checkout = PageFactory.initElements(driver, CheckoutPage.class);
        order = PageFactory.initElements(driver, OrderConfirmationPage.class);

        LoggerUtility.logger.info("Searching Product : computer");

        search.searchProduct("computer");

        Assert.assertTrue(search.verifySearchPage());

        LoggerUtility.logger.info("Search Successful");
        
        LoggerUtility.logger.info("Sorting Product By Price : Low To High");

        search.sortByPriceLowToHigh();

        LoggerUtility.logger.info("Sorting Completed Successfully");

        LoggerUtility.logger.info("========== Search And Sort Test Completed ==========");

        LoggerUtility.logger.info("Opening Product Details Page");

        cart.clickFirstAddToCart();

        Assert.assertTrue(product.verifyProductPage());

        LoggerUtility.logger.info("Product Page Verified");

        LoggerUtility.logger.info("Adding Product To Cart");

        product.clickFinalAddToCart();

        Assert.assertTrue(cart.verifySuccessMessage());

        LoggerUtility.logger.info("Product Successfully Added");

        LoggerUtility.logger.info("Opening Shopping Cart");

        cart.openShoppingCart();

        Assert.assertTrue(cart.verifyProductInCart());

        LoggerUtility.logger.info("Shopping Cart Verified");

        LoggerUtility.logger.info("Verifying Price Calculation");

        Assert.assertTrue(cart.verifyPriceCalculation(),
                "Price calculation is incorrect");

        LoggerUtility.logger.info("Price Verification Successful");

        LoggerUtility.logger.info("Accepting Terms & Conditions");

        checkout.acceptTerms();

        LoggerUtility.logger.info("Proceeding To Checkout");

        checkout.clickCheckout();

        Assert.assertTrue(checkout.verifyCheckoutPage());

        LoggerUtility.logger.info("Checkout Page Opened");

        LoggerUtility.logger.info("Entering Billing Address");

        checkout.enterBillingAddress(

                billingExcel.getCellData(1, 0),
                billingExcel.getCellData(1, 1),
                billingExcel.getCellData(1, 2),
                billingExcel.getCellData(1, 3),
                billingExcel.getCellData(1, 4),
                billingExcel.getCellData(1, 5),
                billingExcel.getCellData(1, 6),
                billingExcel.getCellData(1, 7),
                billingExcel.getCellData(1, 8),
                billingExcel.getCellData(1, 9),
                billingExcel.getCellData(1, 10)

        );

        LoggerUtility.logger.info("Billing Address Entered Successfully");

        checkout.clickBillingContinue();
        LoggerUtility.logger.info("Billing Continue Clicked");

        checkout.clickShippingContinue();
        LoggerUtility.logger.info("Shipping Address Continued");

        checkout.clickShippingMethodContinue();
        LoggerUtility.logger.info("Shipping Method Selected");

        checkout.clickPaymentMethodContinue();
        LoggerUtility.logger.info("Payment Method Selected");

        checkout.clickPaymentInfoContinue();
        LoggerUtility.logger.info("Payment Information Continued");

        LoggerUtility.logger.info("Confirming Order");

        order.clickConfirmOrder();

        Assert.assertTrue(order.verifyOrderSuccess());

        LoggerUtility.logger.info("Order Successfully Placed");

        order.clickContinue();

        LoggerUtility.logger.info("Returned To Home Page");

        LoggerUtility.logger.info("========== Complete Order Test Finished Successfully ==========");

    }

}