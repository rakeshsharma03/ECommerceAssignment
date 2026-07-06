package com.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

import com.utility.WaitUtility;

public class CheckoutPage {

    WebDriver driver;
    WaitUtility wait;

    public CheckoutPage(WebDriver driver) {

        this.driver = driver;
        PageFactory.initElements(driver, this);
        wait = new WaitUtility(driver);

    }

    @FindBy(id = "termsofservice")
    WebElement termsOfService;

    @FindBy(id = "checkout")
    WebElement checkoutButton;

    @FindBy(id = "BillingNewAddress_FirstName")
    WebElement firstName;

    @FindBy(id = "BillingNewAddress_LastName")
    WebElement lastName;

    @FindBy(id = "BillingNewAddress_Email")
    WebElement email;

    @FindBy(id = "BillingNewAddress_Company")
    WebElement company;

    @FindBy(id = "BillingNewAddress_CountryId")
    WebElement country;

    @FindBy(id = "BillingNewAddress_City")
    WebElement city;

    @FindBy(id = "BillingNewAddress_Address1")
    WebElement address1;

    @FindBy(id = "BillingNewAddress_Address2")
    WebElement address2;

    @FindBy(id = "BillingNewAddress_ZipPostalCode")
    WebElement zipCode;

    @FindBy(id = "BillingNewAddress_PhoneNumber")
    WebElement phone;

    @FindBy(id = "BillingNewAddress_FaxNumber")
    WebElement fax;

    @FindBy(xpath = "//input[@onclick='Billing.save()']")
    WebElement billingContinue;

    @FindBy(xpath = "//input[@onclick='Shipping.save()']")
    WebElement shippingContinue;

    @FindBy(xpath = "//input[@class='button-1 shipping-method-next-step-button']")
    WebElement shippingMethod;

    @FindBy(xpath = "//input[@class='button-1 payment-method-next-step-button']")
    WebElement paymentMethod;

    @FindBy(xpath = "//input[@class='button-1 payment-info-next-step-button']")
    WebElement paymentInfo;

    public void acceptTerms() {

        wait.waitForClickable(termsOfService).click();

    }

    public void clickCheckout() {

        wait.waitForClickable(checkoutButton).click();

    }

    public boolean verifyCheckoutPage() {

        wait.waitForUrlContains("onepagecheckout");

        return driver.getCurrentUrl().contains("onepagecheckout");

    }

    public void enterBillingAddress(String fName,
                                    String lName,
                                    String mail,
                                    String comp,
                                    String countryName,
                                    String cityName,
                                    String add1,
                                    String add2,
                                    String zip,
                                    String phoneNo,
                                    String faxNo) {

        wait.waitForVisibility(firstName).clear();
        firstName.sendKeys(fName);

        wait.waitForVisibility(lastName).clear();
        lastName.sendKeys(lName);

        wait.waitForVisibility(email).clear();
        email.sendKeys(mail);

        wait.waitForVisibility(company).clear();
        company.sendKeys(comp);

        new Select(wait.waitForVisibility(country))
                .selectByVisibleText(countryName);

        wait.waitForVisibility(city).clear();
        city.sendKeys(cityName);

        wait.waitForVisibility(address1).clear();
        address1.sendKeys(add1);

        wait.waitForVisibility(address2).clear();
        address2.sendKeys(add2);

        wait.waitForVisibility(zipCode).clear();
        zipCode.sendKeys(zip);

        wait.waitForVisibility(phone).clear();
        phone.sendKeys(phoneNo);

        wait.waitForVisibility(fax).clear();
        fax.sendKeys(faxNo);

    }

    public void clickBillingContinue() {

        wait.waitForClickable(billingContinue).click();

    }

    public void clickShippingContinue() {

        wait.waitForClickable(shippingContinue).click();

    }

    public void clickShippingMethodContinue() {

        wait.waitForClickable(shippingMethod).click();

    }

    public void clickPaymentMethodContinue() {

        wait.waitForClickable(paymentMethod).click();

    }

    public void clickPaymentInfoContinue() {

        wait.waitForClickable(paymentInfo).click();

    }

}