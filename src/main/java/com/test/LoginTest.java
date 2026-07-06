package com.test;

import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.utility.ExcelUtility;
import com.utility.LoggerUtility;
import com.base.BaseTest;
import com.pages.LoginPage;

@Listeners(com.utility.TestListener.class)
public class LoginTest extends BaseTest {

    @Test
    public void verifyLogin() throws Exception {
    	
    	LoggerUtility.logger.info("Clicked Login");

    	

        ExcelUtility excel = new ExcelUtility(
                config.getLoginExcelPath(),
                "Login");
        
        LoggerUtility.logger.info("Entered Username");

    

        String username = excel.getCellData(1, 0);
        
    	LoggerUtility.logger.info("Entered Password");

   
        String password = excel.getCellData(1, 1);

        LoginPage login =
                PageFactory.initElements(driver, LoginPage.class);

        login.login(username, password);

        Assert.assertTrue(login.isLoginSuccessful());
     	LoggerUtility.logger.info("Login Successful");

    }

}