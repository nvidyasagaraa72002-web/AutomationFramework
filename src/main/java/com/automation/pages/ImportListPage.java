package com.automation.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.support.ui.Select;

public class ImportListPage {

    WebDriver driver;

    public ImportListPage(WebDriver driver) {

        this.driver = driver;
    }

    // Locators

    By listNameField =
            By.id("ContentPlaceHolder1_txtlistname");

    By fileUploadField =
            By.id("ContentPlaceHolder1_fileUpload");

    By uploadButton =
            By.id("ContentPlaceHolder1_btnUpload");

    By column1Dropdown =
            By.id("ddlbelongto_1");

    By column2Dropdown =
            By.id("ddlbelongto_2");

    By column3Dropdown =
            By.id("ddlbelongto_3");

    By importButton =
            By.id("ContentPlaceHolder1_btnUpload");


    // Methods

    public void enterListName(String listName) {

        driver.findElement(listNameField)
              .sendKeys(listName);

        System.out.println("List Name Entered");
    }

    public void uploadCSV(String filePath) {

        driver.findElement(fileUploadField)
              .sendKeys(filePath);

        System.out.println("CSV File Uploaded");
    }

    public void clickUpload() {

        WebElement uploadBtn =
                driver.findElement(uploadButton);

        JavascriptExecutor js =
                (JavascriptExecutor) driver;

        js.executeScript("arguments[0].click();", uploadBtn);

        System.out.println("Upload Button Clicked");
    }

    public void selectFirstName() {

        Select select =
                new Select(driver.findElement(column1Dropdown));

        select.selectByVisibleText("FirstName");

        System.out.println("FirstName Selected");
    }

    public void selectPhone() {

        Select select =
                new Select(driver.findElement(column2Dropdown));

        select.selectByVisibleText("Phone");

        System.out.println("Phone Selected");
    }

    public void selectNotes() {

        Select select =
                new Select(driver.findElement(column3Dropdown));

        select.selectByVisibleText("Notes");

        System.out.println("Notes Selected");
    }

    public void clickImport() {

        WebElement importBtn =
                driver.findElement(importButton);

        JavascriptExecutor js =
                (JavascriptExecutor) driver;

        js.executeScript("arguments[0].click();", importBtn);

        System.out.println("Import Button Clicked");
    }
}