package com.transport.aqa.pages;

import com.transport.aqa.components.HeaderComponent;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePage extends BasePage {
    private final HeaderComponent header;
    private final By inventoryList = By.className("inventory_list");

    public HomePage(WebDriver driver) {
        super(driver);
        this.header = new HeaderComponent(driver);
    }

    public boolean isLoaded() { return waitVisible(inventoryList).isDisplayed(); }
    public HeaderComponent header() { return header; }

    public HomePage selectFirstOffer() {
        click(By.cssSelector(".inventory_item:first-child button"));
        return this;
    }

    public RouteSearchPage openRouteSearch() { return new RouteSearchPage(driver); }

    public void addOfferByIndex(int index) {
        click(By.cssSelector(".inventory_item:nth-child(" + (index + 1) + ") button"));
    }
}
