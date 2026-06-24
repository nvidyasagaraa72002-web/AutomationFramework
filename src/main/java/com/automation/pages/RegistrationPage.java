package com.automation.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.JavascriptExecutor;

public class RegistrationPage {

    WebDriver driver;

    public RegistrationPage(WebDriver driver) {
        this.driver = driver;
    }

    // Locators

    By nameField = By.id("txtName");
    By emailField = By.id("txtEmail");
    By passwordField = By.id("txtPassword");
    By phoneField = By.id("txt_mobile");
    By termsCheckbox = By.id("checkbox-signup");
    By signUpButton = By.id("btnSignUp");

    // Methods

    public void enterName(String name) {

        WebElement element = driver.findElement(nameField);

        element.click();
        element.clear();
        element.sendKeys(name);

        System.out.println("Name Entered");
    }

    public void enterEmail(String email) {

        WebElement element = driver.findElement(emailField);

        element.click();
        element.clear();
        element.sendKeys(email);

        System.out.println("Email Entered");
    }

    public void enterPassword(String password) {

        WebElement element = driver.findElement(passwordField);

        element.click();
        element.clear();
        element.sendKeys(password);

        System.out.println("Password Entered");
    }

    public void enterPhone(String phone) {

        WebElement element = driver.findElement(phoneField);

        element.click();
        element.clear();
        element.sendKeys(phone);

        System.out.println("Phone Entered");
    }

    public void acceptTerms() {

        WebElement checkbox =
                driver.findElement(termsCheckbox);

        JavascriptExecutor js =
                (JavascriptExecutor) driver;

        js.executeScript(
                "arguments[0].scrollIntoView(true);",
                checkbox);

        js.executeScript(
                "arguments[0].click();",
                checkbox);

        System.out.println("Terms Checkbox Selected");
    }

    public void clickSignUp() {

        WebElement signUp =
                driver.findElement(signUpButton);

        JavascriptExecutor js =
                (JavascriptExecutor) driver;

        js.executeScript(
                "arguments[0].click();",
                signUp);

        System.out.println("Sign Up Button Clicked");
    }
}