package com.diego.tests;

import com.diego.base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;

public class SmokeTest extends BaseTest {

    @Test
    public void laPaginaDeLoginCarga() {
        Assert.assertEquals(driver.getTitle(), "Swag Labs");
    }
}