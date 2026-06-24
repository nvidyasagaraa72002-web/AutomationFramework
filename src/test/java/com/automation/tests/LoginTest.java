package com.automation.tests;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.automation.base.BaseTest;
import com.automation.pages.LoginPage;

public class LoginTest extends BaseTest {

    LoginPage loginPage;

    @BeforeMethod
    public void setUp() throws Exception {

        setup();

        openUrl("https://app.getcalley.com/Login.aspx");

        Thread.sleep(5000);

        loginPage = new LoginPage(driver);
    }

    @Test
    public void loginTest() throws Exception {

        loginPage.enterEmail("sagi2@gmail.com");

        Thread.sleep(2000);

        loginPage.enterPassword("Password@123");

        Thread.sleep(2000);

        loginPage.clickLogin();

        System.out.println("Login Successful");

        Thread.sleep(10000);
    }

    @AfterMethod
    public void tearDownTest() {

        tearDown();
    }
}