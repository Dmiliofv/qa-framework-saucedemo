package com.diego.tests;

import com.diego.base.BaseTest;
import com.diego.pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class LoginDataDrivenTest extends BaseTest {

    @DataProvider(name = "usuariosInvalidos")
    public Object[][] usuariosInvalidos() {
        return new Object[][] {
                // usuario,            contraseña,      mensaje esperado
                {"locked_out_user",   "secret_sauce",  "locked out"},
                {"standard_user",     "mal_password",  "do not match"},
                {"usuario_falso",     "secret_sauce",  "do not match"},
                {"",                  "secret_sauce",  "Username is required"},
                {"standard_user",     "",              "Password is required"},
                {"STANDARD_USER",     "secret_sauce",  "do not match"}
        };
    }

    @Test(dataProvider = "usuariosInvalidos")
    public void loginInvalidoMuestraError(String user, String pass, String mensajeEsperado) {
        LoginPage login = new LoginPage(driver);
        login.login(user, pass);
        Assert.assertTrue(login.getErrorMessage().contains(mensajeEsperado),
                "Mensaje real: " + login.getErrorMessage());
    }
}