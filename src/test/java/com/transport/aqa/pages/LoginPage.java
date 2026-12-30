package com.transport.aqa.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage extends BasePage {
    private final By usernameField = By.id("user-name");
    private final By passwordField = By.id("password");
    private final By loginBtn      = By.id("login-button");
    private final By errorMsg      = By.cssSelector("h3[data-test='error']");

    public LoginPage(WebDriver driver) { super(driver); }

    public HomePage login(String user, String pass) {
        type(usernameField, user);
        type(passwordField, pass);
        click(loginBtn);
        return new HomePage(driver);
    }

    public LoginPage loginWithInvalidCredentials(String user, String pass) {
        type(usernameField, user);
        type(passwordField, pass);
        click(loginBtn);
        return this;
    }

    public String getErrorMessage() { return text(errorMsg); }
}
