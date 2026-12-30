package com.transport.aqa.pages;

import com.transport.aqa.components.HeaderComponent;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class RouteSearchPage extends BasePage {
    private final HeaderComponent header;
    private final By offers = By.className("inventory_item");

    public RouteSearchPage(WebDriver driver) {
        super(driver);
        this.header = new HeaderComponent(driver);
    }

    public int offersCount() { return driver.findElements(offers).size(); }

    public RouteSearchPage addOfferByName(String name) {
        By addBtn = By.xpath(
                "//div[@class='inventory_item'][.//div[text()='" + name + "']]//button");
        click(addBtn);
        return this;
    }

    public CartPage openCart() {
        header.openCart();
        return new CartPage(driver);
    }
}
