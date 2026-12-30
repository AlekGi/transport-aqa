package com.transport.aqa.tests;

import com.transport.aqa.core.BaseTest;
import com.transport.aqa.core.ConfigReader;
import com.transport.aqa.pages.CartPage;
import com.transport.aqa.pages.HomePage;
import com.transport.aqa.pages.LoginPage;
import com.transport.aqa.pages.RouteSearchPage;
import org.openqa.selenium.JavascriptExecutor;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

public class CartTest extends BaseTest {

    private HomePage home;

    @BeforeMethod
    public void login() {
        home = new LoginPage(driver).login(
                ConfigReader.get("user.login"),
                ConfigReader.get("user.password"));
        // Очищаем корзину до теста
        ((JavascriptExecutor) driver).executeScript("window.localStorage.removeItem('cart-contents');");
        driver.navigate().refresh();
    }

    @AfterMethod
    public void removingItemsCart() {
        ((JavascriptExecutor) driver).executeScript("window.localStorage.removeItem('cart-contents');");
    }

    @Test(description = "Успешное добавление товара в корзину")
    public void addItemCart() {
        // Проверяем, что корзина изначально пуста (или очищаем)
        assertThat(home.header().cartItemsCount())
                .as("Корзина должна быть пуста до теста").isEqualTo(0);

        // Добавляем товар
        home.selectFirstOffer();

        // Открываем корзину
        CartPage cart = new CartPage(driver);

        // Проверяем количество
        assertThat(cart.itemsCount())
                .as("Добавленных товаров должно быть 1")
                .isEqualTo(1);
    }

    @Test(description = "Удаление товара из корзины")
    public void removeItemsCart() {
        // Открываем корзину
        CartPage cart = new RouteSearchPage(driver).openCart();

        // Добавляем товар
        home.selectFirstOffer();

        // Удаляем товар
        cart.removeItemFromCart();

        // Проверяем количество
        assertThat(cart.itemsCount())
                .as("Добавленных товаров быть не должно")
                .isEqualTo(0);
    }

    @Test(description = "Добавление 2-х товаров в корзину")
    public void addMultiplyCart() throws InterruptedException {
        // Добавляем товары
        home.addOfferByIndex(0);
        home.addOfferByIndex(1);

        // Открываем корзину
        CartPage cart = new RouteSearchPage(driver).openCart();

        // Проверяем количество
        assertThat(cart.itemsCount())
                .as("Добавленных товаров должно быть 2")
                .isEqualTo(2);
    }

    @Test(description = "Удаление 2-х товаров из корзины")
    public void removeMultiplyItemsCart() throws InterruptedException {
        // Добавляем товары
        home.addOfferByIndex(0);
        home.addOfferByIndex(1);

        // Открываем корзину
        CartPage cart = new RouteSearchPage(driver).openCart();

        // Удаляем товары
        cart.removeItemFromCart();
        cart.removeItemFromCart();

        // Проверяем количество
        assertThat(cart.itemsCount())
                .as("Добавленных товаров быть не должно")
                .isEqualTo(0);
    }

    @Test(description = "Сохранение товара в корзине после релогина")
    public void continueShoppingWhenRelogin() {
        // Добавляем товар в корзину
        home.selectFirstOffer();
        assertThat(home.header().cartItemsCount())
                .as("В корзине должен быть 1 товар после добавления")
                .isEqualTo(1);

        // Выходим из аккаунта
        home.header().logout();

        // Логинимся снова
        home = new LoginPage(driver).login(
                ConfigReader.get("user.login"),
                ConfigReader.get("user.password"));

        // Проверяем, что товар сохранился
        assertThat(home.header().cartItemsCount())
                .as("Товар должен сохраниться в корзине после релогина")
                .isEqualTo(1);
    }
}
