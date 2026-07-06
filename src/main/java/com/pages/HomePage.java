package com.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.utility.WaitUtility;

public class HomePage {

    WebDriver driver;
    WaitUtility wait;

    public HomePage(WebDriver driver) {

        this.driver = driver;
        PageFactory.initElements(driver, this);
        wait = new WaitUtility(driver);

    }

    // Locator

    @FindBy(className = "ico-logout")
    WebElement logoutLink;

    // Methods

    public boolean verifyHomePage() {

        return wait.waitForVisibility(logoutLink).isDisplayed();

    }

    public void logout() {

        wait.waitForClickable(logoutLink).click();

    }

}