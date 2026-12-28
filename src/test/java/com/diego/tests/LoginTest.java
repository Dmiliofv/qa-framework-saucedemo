package com.diego.tests;

import com.diego.base.BaseTest;
import com.diego.pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {

    @Test
    public void loginExitoso() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("standard_user", "secret_sauce");
        Assert.assertTrue(driver.getCurrentUrl().contains("inventory"),
                "Después del login debería estar en la página de inventario");
    }

    @Test
    public void loginConUsuarioBloqueado() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("locked_out_user", "secret_sauce");
        Assert.assertTrue(loginPage.getErrorMessage().contains("locked out"),
                "Debería mostrar el mensaje de usuario bloqueado");
    }
}