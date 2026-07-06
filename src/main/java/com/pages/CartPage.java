package com.pages;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.utility.WaitUtility;

public class CartPage {

    WebDriver driver;
    WaitUtility wait;

    public CartPage(WebDriver driver) {

        this.driver = driver;
        PageFactory.initElements(driver, this);
        wait = new WaitUtility(driver);

    }

    @FindBy(xpath = "(//input[@value='Add to cart'])[1]")
    WebElement firstAddToCart;

    @FindBy(xpath = "//a[normalize-space()='shopping cart']")
    WebElement shoppingCart;

    @FindBy(css = "table.cart")
    WebElement cartProduct;

    @FindBy(xpath = "//span[@class='product-unit-price']")
    WebElement unitPrice;

    @FindBy(xpath = "//input[contains(@class,'qty-input')]")
    WebElement quantity;

    @FindBy(xpath = "//span[@class='product-subtotal']")
    WebElement totalPrice;

    @FindBy(css = "div.bar-notification.success")
    WebElement successMessage;

    public void clickFirstAddToCart() {

        wait.waitForVisibility(firstAddToCart);

        JavascriptExecutor js = (JavascriptExecutor) driver;

        js.executeScript("arguments[0].scrollIntoView({block:'center'});", firstAddToCart);

        wait.waitForClickable(firstAddToCart).click();

    }

    public boolean verifySuccessMessage() {

        return wait.waitForVisibility(successMessage).isDisplayed();

    }

    public void openShoppingCart() {

        wait.waitForClickable(shoppingCart).click();

    }

    public double getUnitPrice() {

        String price = wait.waitForVisibility(unitPrice).getText();

        System.out.println("Unit Price = " + price);

        price = price.replace("$", "").replace(",", "").trim();

        return Double.parseDouble(price);

    }

    public int getQuantity() {

        String qty = quantity.getAttribute("value");

        System.out.println("Quantity = " + qty);

        return Integer.parseInt(qty);

    }

    public double getTotalPrice() {

        String total = wait.waitForVisibility(totalPrice).getText();

        System.out.println("Total = " + total);

        total = total.replace("$", "").replace(",", "").trim();

        return Double.parseDouble(total);

    }

    public boolean verifyPriceCalculation() {

        double expected = getUnitPrice() * getQuantity();

        double actual = getTotalPrice();

        return Math.abs(expected - actual) < 0.01;

    }

    public boolean verifyProductInCart() {
      	wait.waitForVisibility(cartProduct);

        return wait.waitForVisibility(cartProduct).isDisplayed();

    }

}