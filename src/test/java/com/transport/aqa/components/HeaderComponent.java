package com.transport.aqa.components;

import com.transport.aqa.pages.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HeaderComponent extends BasePage {
    private final By cartLink  = By.className("shopping_cart_link");
    private final By cartBadge = By.className("shopping_cart_badge");
    private final By menuBtn   = By.id("react-burger-menu-btn");

    public HeaderComponent(WebDriver driver) { super(driver); }

    public void openCart() { click(cartLink); }

    public int cartItemsCount() {
        if (driver.findElements(cartBadge).isEmpty()) return 0;
        return Integer.parseInt(text(cartBadge));
    }

    public void openMenu() { click(menuBtn); }

    public void logout() {
        openMenu();
        click(By.id("logout_sidebar_link"));
    }
}
