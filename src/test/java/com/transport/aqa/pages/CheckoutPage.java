package com.transport.aqa.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CheckoutPage extends BasePage {
    private final By firstName   = By.id("first-name");
    private final By lastName    = By.id("last-name");
    private final By postalCode  = By.id("postal-code");
    private final By continueBtn = By.id("continue");
    private final By finishBtn   = By.id("finish");
    private final By successMsg  = By.className("complete-header");

    public CheckoutPage(WebDriver driver) { super(driver); }

    public CheckoutPage fillPassengerData(String first, String last, String zip) {
        type(firstName, first);
        type(lastName, last);
        type(postalCode, zip);
        click(continueBtn);
        return this;
    }

    public CheckoutPage confirmBooking() {
        click(finishBtn);
        return this;
    }

    public String confirmationText() { return text(successMsg); }
}
