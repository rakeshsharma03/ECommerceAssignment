package com.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.utility.WaitUtility;

public class OrderConfirmationPage {

    WebDriver driver;
    WaitUtility wait;

    public OrderConfirmationPage(WebDriver driver) {

        this.driver = driver;
        PageFactory.initElements(driver, this);
        wait = new WaitUtility(driver);

    }

    @FindBy(xpath = "//input[@value='Confirm']")
    WebElement confirmOrder;

    @FindBy(xpath = "//strong[normalize-space()='Your order has been successfully processed!']")
    WebElement successMessage;

    @FindBy(xpath = "//input[@value='Continue']")
    WebElement continueButton;

    @FindBy(xpath = "//a[normalize-space()='Log out']")
    WebElement logoutButton;

    public void clickConfirmOrder() {

        wait.waitForClickable(confirmOrder).click();

    }

    public boolean verifyOrderSuccess() {

        return wait.waitForVisibility(successMessage).isDisplayed();

    }

    public void clickContinue() {

        wait.waitForClickable(continueButton).click();

    }

    public void logout() {

        wait.waitForClickable(logoutButton).click();

    }

}