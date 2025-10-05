package com.nttdata.page;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

/**
 * Page Object que contiene los localizadores y pequeñas acciones/consultas.
 */
public class StorePage {

    private final WebDriver driver;

    private final By catClothes = By.id("category-3");
    private final By subcatMen = By.xpath("//*[@id='category-4']/a");

    private final By firstProductImg = By.xpath("//*[@data-id-product='1']//img");
    private final By qtyIncreaseButton = By.xpath("//*[@id='add-to-cart-or-refresh']/div[2]/div/div[1]/div/span[3]/button[1]/i");
    private final By addToCartButton = By.xpath("//*[@id='add-to-cart-or-refresh']/div[2]/div/div[2]/button");

    private final By popupTitle = By.id("myModalLabel");
    private final By popupTotal = By.xpath("//*[@id='blockcart-modal']/div/div/div[2]/div/div[2]/div/p[4]");
    private final By popupFinishBtn = By.xpath("//*[@id='blockcart-modal']/div/div/div[2]/div/div[2]/div/div/a");

    private final By cartTitle = By.xpath("//*[@id='main']/div/div[1]/div/div[1]");
    private final By cartTotal = By.xpath("//*[@id='main']/div/div[2]/div[1]/div[1]/div[2]");

    public StorePage(WebDriver driver) {
        this.driver = driver;
    }

    public By getCatClothesBy() { return catClothes; }
    public By getSubcatMenBy() { return subcatMen; }
    public By getFirstProductImgBy() { return firstProductImg; }
    public By getQtyIncreaseButtonBy() { return qtyIncreaseButton; }
    public By getAddToCartButtonBy() { return addToCartButton; }
    public By getPopupTitleBy() { return popupTitle; }
    public By getPopupTotalBy() { return popupTotal; }
    public By getPopupFinishBtnBy() { return popupFinishBtn; }
    public By getCartTitleBy() { return cartTitle; }
    public By getCartTotalBy() { return cartTotal; }

    public void clickCategoryClothes() {
        driver.findElement(catClothes).click();
    }

    public void clickSubcategoryMen() {
        driver.findElement(subcatMen).click();
    }

    public void clickFirstProductImage() {
        driver.findElement(firstProductImg).click();
    }

    public void clickIncreaseQty() {
        driver.findElement(qtyIncreaseButton).click();
    }

    public void clickAddToCart() {
        driver.findElement(addToCartButton).click();
    }

    public String getPopupTotalText() {
        return driver.findElement(popupTotal).getText();
    }

    public boolean isPopupTitleVisible() {
        return driver.findElement(popupTitle).isDisplayed();
    }

    public void clickPopupFinishBtn() {
        driver.findElement(popupFinishBtn).click();
    }

    public String getCartTitleText() {
        return driver.findElement(cartTitle).getText();
    }

    public String getCartTotalText() {
        return driver.findElement(cartTotal).getText();
    }
}
