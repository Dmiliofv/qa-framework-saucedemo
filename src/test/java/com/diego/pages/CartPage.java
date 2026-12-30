package com.diego.pages;

import java.time.Duration;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class CartPage {

    private WebDriver driver;
    private WebDriverWait wait;

    private By cartItems = By.className("cart_item");
    private By itemNames = By.className("inventory_item_name");
    private By checkoutButton = By.id("checkout");

    public CartPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public int getItemCount() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(checkoutButton));
        return driver.findElements(cartItems).size();
    }

    public boolean isProductInCart(String productName) {
        List<WebElement> names = driver.findElements(itemNames);
        for (WebElement name : names) {
            if (name.getText().equals(productName)) {
                return true;
            }
        }
        return false;
    }
}