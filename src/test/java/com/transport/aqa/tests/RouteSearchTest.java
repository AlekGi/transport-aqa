package com.transport.aqa.tests;

import com.transport.aqa.core.BaseTest;
import com.transport.aqa.core.ConfigReader;
import com.transport.aqa.pages.HomePage;
import com.transport.aqa.pages.LoginPage;
import com.transport.aqa.pages.RouteSearchPage;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import static org.assertj.core.api.Assertions.assertThat;

public class RouteSearchTest extends BaseTest {

    private RouteSearchPage searchPage;

    @BeforeMethod
    public void login() {
        new LoginPage(driver).login(
                ConfigReader.get("user.login"),
                ConfigReader.get("user.password"));
        searchPage = new HomePage(driver).openRouteSearch();
    }

    @Test(description = "Список доступных маршрутов не пуст")
    public void offersListNotEmpty() {
        assertThat(searchPage.offersCount()).isGreaterThan(0);
    }

    @Test(description = "Добавление маршрута в корзину")
    public void addOfferToCart() {
        int before = searchPage.openCart().itemsCount();
        new HomePage(driver).openRouteSearch()
                .addOfferByName("Sauce Labs Backpack");
        int after = new HomePage(driver).openRouteSearch().openCart().itemsCount();

        assertThat(after).isEqualTo(before + 1);
    }
}
