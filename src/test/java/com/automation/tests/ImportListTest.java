package com.automation.tests;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.automation.base.BaseTest;
import com.automation.pages.ImportListPage;
import com.automation.pages.LoginPage;

public class ImportListTest extends BaseTest {

    LoginPage loginPage;
    ImportListPage listPage;

    @BeforeMethod
    public void setUp() throws Exception {

        setup();

        openUrl("https://app.getcalley.com/Login.aspx");

        Thread.sleep(5000);

        loginPage = new LoginPage(driver);
    }

    @Test
    public void importListTest() throws Exception {

        // Login

        loginPage.enterEmail("sagi2@gmail.com");

        Thread.sleep(2000);

        loginPage.enterPassword("Password@123");

        Thread.sleep(2000);

        loginPage.clickLogin();

        System.out.println("Login Successful");

        Thread.sleep(5000);

        // Open Add New List page

        openUrl("https://app.getcalley.com/AddStandardListV2.aspx");

        Thread.sleep(5000);

        listPage = new ImportListPage(driver);

        // Enter List Name

        listPage.enterListName("Tester1");

        Thread.sleep(2000);

        // Upload CSV

        String csvPath = System.getProperty("user.dir") + "\\numbers.csv";
        listPage.uploadCSV(csvPath);

        Thread.sleep(3000);

        listPage.clickUpload();

        Thread.sleep(5000);

        // Map Fields

        listPage.selectFirstName();

        Thread.sleep(2000);

        listPage.selectPhone();

        Thread.sleep(2000);

        listPage.selectNotes();

        Thread.sleep(2000);

        // Import

        listPage.clickImport();

        System.out.println("Contacts Imported Successfully");

        Thread.sleep(10000);
    }

    @AfterMethod
    public void tearDownTest() {

        tearDown();
    }
}