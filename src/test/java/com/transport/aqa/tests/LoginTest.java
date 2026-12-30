package com.transport.aqa.tests;

import com.transport.aqa.core.BaseTest;
import com.transport.aqa.core.ConfigReader;
import com.transport.aqa.pages.HomePage;
import com.transport.aqa.pages.LoginPage;
import org.testng.annotations.Test;

import static org.assertj.core.api.Assertions.assertThat;

public class LoginTest extends BaseTest {

    @Test(description = "Успешный вход в систему")
    public void loginSuccess() {
        HomePage home = new LoginPage(driver).login(
                ConfigReader.get("user.login"),
                ConfigReader.get("user.password"));

        assertThat(home.isLoaded())
                .as("Должна открыться домашняя страница")
                .isTrue();
    }

    @Test(description = "Ошибка при неверных учётных данных")
    public void loginInvalidCredentials() {
        LoginPage login = new LoginPage(driver)
                .loginWithInvalidCredentials("wrong_user", "wrong_pass");

        assertThat(login.getErrorMessage())
                .contains("Username and password do not match");
    }
}
