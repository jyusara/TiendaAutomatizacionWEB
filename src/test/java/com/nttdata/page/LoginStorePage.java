package com.nttdata.page;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;


public class LoginStorePage {

    private final WebDriver driver;


    private final By btnAbrirLogin = By.xpath("//*[@id='_desktop_user_info']/div/a/span");
    private final By inputEmail = By.id("field-email");
    private final By inputPassword = By.id("field-password");
    private final By btnSubmitLogin = By.id("submit-login");
    private final By locatorUserNameAfterLogin = By.xpath("//*[@id='_desktop_user_info']/div/a[2]/span");

    public LoginStorePage(WebDriver driver) {
        this.driver = driver;
    }


    public By getBtnAbrirLoginBy() { return btnAbrirLogin; }
    public By getInputEmailBy() { return inputEmail; }
    public By getInputPasswordBy() { return inputPassword; }
    public By getBtnSubmitLoginBy() { return btnSubmitLogin; }
    public By getLocatorUserNameAfterLoginBy() { return locatorUserNameAfterLogin; }


    public void clickAbrirLogin() {
        driver.findElement(btnAbrirLogin).click();
    }

    public void setEmail(String email) {
        driver.findElement(inputEmail).clear();
        driver.findElement(inputEmail).sendKeys(email);
    }

    public void setPassword(String pass) {
        driver.findElement(inputPassword).clear();
        driver.findElement(inputPassword).sendKeys(pass);
    }

    public void clickSubmitLogin() {
        driver.findElement(btnSubmitLogin).click();
    }
}
