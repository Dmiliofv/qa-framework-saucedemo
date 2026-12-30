package com.diego.tests;

import com.diego.base.BaseTest;
import com.diego.pages.CartPage;
import com.diego.pages.InventoryPage;
import com.diego.pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class CartTest extends BaseTest {

    @Test
    public void agregarDosProductosAlCarrito() {
        LoginPage login = new LoginPage(driver);
        login.login("standard_user", "secret_sauce");

        InventoryPage inventory = new InventoryPage(driver);
        Assert.assertEquals(inventory.getTitle(), "Products");
        Assert.assertEquals(inventory.getProductCount(), 6);

        inventory.addProductToCart("sauce-labs-backpack");
        inventory.addProductToCart("sauce-labs-bike-light");
        Assert.assertEquals(inventory.getCartCount(), "2");

        inventory.goToCart();
        CartPage cart = new CartPage(driver);
        Assert.assertEquals(cart.getItemCount(), 2);
        Assert.assertTrue(cart.isProductInCart("Sauce Labs Backpack"));
    }
}