package com.transport.aqa.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CartPage extends BasePage {
    private final By checkoutBtn = By.id("checkout");
    private final By cartItems   = By.className("cart_item");

    public CartPage(WebDriver driver) { super(driver); }
    public int itemsCount() { return driver.findElements(cartItems).size(); }
    public CheckoutPage startCheckout() {
        click(checkoutBtn);
        return new CheckoutPage(driver);
    }

    // Удаление товара из корзины
    public void removeItemFromCart() {
        click(By.cssSelector(".cart_item .cart_button"));
    }
}
