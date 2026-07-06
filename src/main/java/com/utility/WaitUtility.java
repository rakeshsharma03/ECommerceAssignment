package com.utility;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WaitUtility {

    WebDriver driver;
    WebDriverWait wait;

    public WaitUtility(WebDriver driver) {

        this.driver = driver;

        wait = new WebDriverWait(driver, Duration.ofSeconds(20));

    }

    // Wait using By Locator

    public WebElement waitForVisibility(By locator) {

        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(locator));

    }

    public WebElement waitForClickable(By locator) {

        return wait.until(
                ExpectedConditions.elementToBeClickable(locator));

    }

    // Wait using WebElement (For PageFactory)

    public WebElement waitForVisibility(WebElement element) {

        return wait.until(
                ExpectedConditions.visibilityOf(element));

    }

    public WebElement waitForClickable(WebElement element) {

        return wait.until(
                ExpectedConditions.elementToBeClickable(element));

    }

    // Wait for URL

    public void waitForUrlContains(String url) {

        wait.until(
                ExpectedConditions.urlContains(url));

    }

    // Wait for Title

    public void waitForTitleContains(String title) {

        wait.until(
                ExpectedConditions.titleContains(title));

    }

    // Wait for Invisibility

    public void waitForInvisibility(By locator) {

        wait.until(
                ExpectedConditions.invisibilityOfElementLocated(locator));

    }

    // Wait for Alert

    public void waitForAlert() {

        wait.until(
                ExpectedConditions.alertIsPresent());

    }

    // Wait for Frame

    public void waitForFrame(By locator) {

        wait.until(
                ExpectedConditions.frameToBeAvailableAndSwitchToIt(locator));

    }

}