package com.automation.tests;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.automation.base.BaseTest;
import com.automation.pages.RegistrationPage;
import com.automation.utils.ExcelUtils;

public class RegistrationTest extends BaseTest {

    RegistrationPage registrationPage;
    ExcelUtils excel;

    @BeforeMethod
    public void setUp() throws Exception {

        setup();

        openUrl("https://app.getcalley.com/registration.aspx");

        Thread.sleep(5000);

        registrationPage = new RegistrationPage(driver);

        excel = new ExcelUtils("testdata/TestData.xlsx", "Registration");
    }

    @Test
    public void registrationTest() throws Exception {

        int rows = excel.getRowCount();

        for (int i = 1; i < rows; i++) {

            String name = excel.getCellData(i, 0);
            String email = excel.getCellData(i, 1);
            String password = excel.getCellData(i, 2);
            String phone = excel.getCellData(i, 3);

            registrationPage.enterName(name);

            Thread.sleep(2000);

            registrationPage.enterEmail(email);

            Thread.sleep(2000);

            registrationPage.enterPassword(password);

            Thread.sleep(2000);

            registrationPage.enterPhone(phone);

            Thread.sleep(2000);

            registrationPage.acceptTerms();

            System.out.println("Please solve reCAPTCHA manually");

            Thread.sleep(20000);

            registrationPage.clickSignUp();

            System.out.println("Registration Submitted for : " + name);

            Thread.sleep(10000);

            // Only continue if there is another user
            if (i < rows - 1) {

                driver.navigate().to("https://app.getcalley.com/registration.aspx");

                Thread.sleep(5000);

                registrationPage = new RegistrationPage(driver);
            }

        }

        excel.closeWorkbook();

    }

    @AfterMethod
    public void tearDownTest() {

        tearDown();

    }
}