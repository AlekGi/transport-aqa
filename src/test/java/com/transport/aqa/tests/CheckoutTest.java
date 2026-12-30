package com.transport.aqa.tests;

import com.transport.aqa.core.BaseTest;
import com.transport.aqa.core.ConfigReader;
import com.transport.aqa.pages.*;
import org.testng.annotations.Test;

import static org.assertj.core.api.Assertions.assertThat;

public class CheckoutTest extends BaseTest {

    @Test(description = "Полный флоу: выбор маршрута → корзина → оформление")
    public void fullBookingFlow() {
        HomePage home = new LoginPage(driver).login(
                ConfigReader.get("user.login"),
                ConfigReader.get("user.password"));

        home.selectFirstOffer();

        CartPage cart = home.openRouteSearch().openCart();
        assertThat(cart.itemsCount()).isEqualTo(1);

        CheckoutPage checkout = cart.startCheckout();
        checkout.fillPassengerData("Ivan", "Petrov", "123456")
                .confirmBooking();

        assertThat(checkout.confirmationText())
                .isEqualTo("Thank you for your order!");
    }
}
