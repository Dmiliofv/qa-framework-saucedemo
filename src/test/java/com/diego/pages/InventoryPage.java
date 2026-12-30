package com.diego.pages;

import java.time.Duration;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class InventoryPage {

    private WebDriver driver;
    private WebDriverWait wait;

    // Locators
    private By pageTitle = By.className("title");
    private By inventoryItems = By.className("inventory_item");
    private By cartBadge = By.className("shopping_cart_badge");
    private By cartLink = By.className("shopping_cart_link");

    public InventoryPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public String getTitle() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(pageTitle)).getText();
    }

    public int getProductCount() {
        List<WebElement> items = driver.findElements(inventoryItems);
        return items.size();
    }

    // Recibe el id del producto, por ejemplo "sauce-labs-backpack"
    public void addProductToCart(String productId) {
        By addButton = By.id("add-to-cart-" + productId);
        By removeButton = By.id("remove-" + productId);
        wait.until(ExpectedConditions.elementToBeClickable(addButton)).click();
        // Confirma que el clic sí terminó: el botón cambia a "Remove"
        wait.until(ExpectedConditions.visibilityOfElementLocated(removeButton));
    }


    public String getCartCount() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(cartBadge)).getText();
    }

    public void goToCart() {
        driver.findElement(cartLink).click();
    }
}