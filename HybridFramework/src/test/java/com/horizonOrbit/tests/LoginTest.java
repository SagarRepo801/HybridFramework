package com.horizonOrbit.tests;

import org.testng.annotations.Test;
import org.testng.annotations.Test;
import org.testng.annotations.Test;
import org.testng.annotations.Test;

import com.horizonOrbit.base.TestBase;
import com.horizonOrbit.pages.LoginPage;

import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Step;




@Epic("Login Module")
@Feature("Valid Login")
public class LoginTest extends TestBase {
  
    @Test(description = "Verify login with valid credentials")
    @Step("Login with username: {username} and password: {password}")
    public void validLoginTest() {
        LoginPage login = new LoginPage(driver);
        login.login("demoUser", "demoPass");
        // add assertions
    }
}
