package com.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

import com.utility.WaitUtility;

public class SearchPage {

    WebDriver driver;
    WaitUtility wait;

    public SearchPage(WebDriver driver) {

        this.driver = driver;
        PageFactory.initElements(driver, this);
        wait = new WaitUtility(driver);

    }

    @FindBy(id = "small-searchterms")
    WebElement searchBox;

    @FindBy(xpath = "//input[@value='Search']")
    WebElement searchButton;

    @FindBy(id = "products-orderby")
    WebElement sortDropdown;

    public void searchProduct(String product) {

        wait.waitForVisibility(searchBox).clear();
        wait.waitForVisibility(searchBox).sendKeys(product);

        wait.waitForClickable(searchButton).click();

    }

    public boolean verifySearchPage() {

        wait.waitForUrlContains("search");

        return driver.getCurrentUrl().contains("search");

    }

    public void sortByNameAToZ() {

        Select select = new Select(wait.waitForVisibility(sortDropdown));

        select.selectByVisibleText("Name: A to Z");

    }

    public void sortByPriceLowToHigh() {

        Select select = new Select(wait.waitForVisibility(sortDropdown));

        select.selectByVisibleText("Price: Low to High");

    }

    public void sortByPriceHighToLow() {

        Select select = new Select(wait.waitForVisibility(sortDropdown));

        select.selectByVisibleText("Price: High to Low");

    }

}