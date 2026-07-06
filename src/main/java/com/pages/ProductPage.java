package com.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.utility.WaitUtility;

public class ProductPage {

    WebDriver driver;
    WaitUtility wait;

    public ProductPage(WebDriver driver) {

        this.driver = driver;
        PageFactory.initElements(driver, this);
        wait = new WaitUtility(driver);

    }

    @FindBy(xpath = "//input[contains(@id,'add-to-cart-button')]")
    WebElement addToCartButton;

    public boolean verifyProductPage() {

        wait.waitForUrlContains("build-your-cheap-own-computer");

        return driver.getCurrentUrl().contains("build-your-cheap-own-computer");

    }

    public void clickFinalAddToCart() {

        wait.waitForClickable(addToCartButton).click();

    }

}