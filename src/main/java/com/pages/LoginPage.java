package com.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.utility.WaitUtility;


public class LoginPage {

    WebDriver driver;
    WaitUtility wait;

    public LoginPage(WebDriver driver) {

        this.driver = driver;
        PageFactory.initElements(driver, this);
        wait = new WaitUtility(driver);

    }

    // Locators

    @FindBy(className = "ico-login")
    WebElement loginLink;

    @FindBy(id = "Email")
    WebElement email;

    @FindBy(id = "Password")
    WebElement password;

    @FindBy(xpath = "(//input[@value='Log in'])[1]")
    WebElement loginButton;

    // Methods

    public void clickLoginLink() {

        wait.waitForClickable(loginLink).click();

    }

    public void enterEmail(String userEmail) {

        wait.waitForVisibility(email).clear();
        wait.waitForVisibility(email).sendKeys(userEmail);

    }

    public void enterPassword(String userPassword) {

        wait.waitForVisibility(password).clear();
        wait.waitForVisibility(password).sendKeys(userPassword);

    }

    public void clickLoginButton() {

        wait.waitForClickable(loginButton).click();

    }

    public void login(String userEmail, String userPassword) {

        clickLoginLink();
        enterEmail(userEmail);
        enterPassword(userPassword);
        clickLoginButton();

    }

    public boolean isLoginSuccessful() {

        wait.waitForUrlContains("demowebshop");

        return driver.getCurrentUrl()
                .equals("https://demowebshop.tricentis.com/");

    }

}