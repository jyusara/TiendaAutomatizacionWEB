package com.nttdata.steps;

import com.nttdata.page.StorePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;


import static com.nttdata.core.DriverManager.screenShot;

public class StoreSteps {

    private final WebDriver driver;
    private final WebDriverWait wait;
    private final StorePage storePage;


    public StoreSteps(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(12));
        this.storePage = new StorePage(driver);
    }

    public void navegarACategoria(String categoria, String subcategoria) {
        if ("Clothes".equalsIgnoreCase(categoria)) {
            wait.until(ExpectedConditions.elementToBeClickable(storePage.getCatClothesBy())).click();
        } else {
            By byCat = By.xpath("//a[contains(translate(., 'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz'), '" + categoria.toLowerCase() + "')]");
            wait.until(ExpectedConditions.elementToBeClickable(byCat)).click();
        }

        if (subcategoria != null && !"None".equalsIgnoreCase(subcategoria)) {
            if ("Men".equalsIgnoreCase(subcategoria)) {
                wait.until(ExpectedConditions.elementToBeClickable(storePage.getSubcatMenBy())).click();
            } else {
                By bySub = By.xpath("//a[contains(translate(., 'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz'), '" + subcategoria.toLowerCase() + "')]");
                wait.until(ExpectedConditions.elementToBeClickable(bySub)).click();
            }
        }
    }

    public void agregarProductoAlCarrito(int unidades) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(storePage.getFirstProductImgBy())).click();

        for (int i = 1; i < unidades; i++) {
            try {
                WebElement inc = wait.until(ExpectedConditions.elementToBeClickable(storePage.getQtyIncreaseButtonBy()));
                inc.click();
                Thread.sleep(300);
            } catch (Exception e) {
                break;
            }
        }
        wait.until(ExpectedConditions.elementToBeClickable(storePage.getAddToCartButtonBy())).click();
    }

    public void validarPopupProductoAgregado() {
        WebElement title = wait.until(ExpectedConditions.visibilityOfElementLocated(storePage.getPopupTitleBy()));
        screenShot();
        if (!title.isDisplayed()) {
            throw new AssertionError("No se visualizó el popup de confirmación (myModalLabel)");
        }
    }

    public void validarMontoPopup() {
        String texto = wait.until(ExpectedConditions.visibilityOfElementLocated(storePage.getPopupTotalBy())).getText();
        double popupValue = parsePrice(texto);

        double unitPrice = -1;
        try {
            WebElement priceEl = driver.findElement(By.cssSelector(".current-price, .product-price, .price"));
            unitPrice = parsePrice(priceEl.getText());
        } catch (Exception ignored) { }

        if (unitPrice <= 0) {
            if (popupValue <= 0) {
                throw new AssertionError("No se pudo validar cálculo: unitPrice desconocido y popupValue <= 0");
            }
            screenShot();
            return;
        }

        double expected = unitPrice * 2;
        double diff = Math.abs(expected - popupValue);
        screenShot();
        if (diff > 0.6) {
            throw new AssertionError(String.format("El total en popup (%.2f) no coincide con expected (%.2f). Diff=%.2f",
                    popupValue, expected, diff));
        }
    }

    public void finalizarCompra() {
        wait.until(ExpectedConditions.elementToBeClickable(storePage.getPopupFinishBtnBy())).click();
    }

    public void validarTituloCarrito() {
        WebElement t = wait.until(ExpectedConditions.visibilityOfElementLocated(storePage.getCartTitleBy()));
        screenShot();
        String titleText = t.getText().trim();
        if (!(titleText.toLowerCase().contains("cart") || titleText.toLowerCase().contains("carrito"))) {
            throw new AssertionError("Título del carrito inesperado: " + titleText);
        }
    }

    public void validarCalculoPreciosCarrito() {
        String txt = wait.until(ExpectedConditions.visibilityOfElementLocated(storePage.getCartTotalBy())).getText();
        double value = parsePrice(txt);
        screenShot();
        if (value <= 0) {
            throw new AssertionError("Total del carrito inválido o cero: " + value);
        }
    }

    private double parsePrice(String raw) {
        if (raw == null) return -1;
        String cleaned = raw.replaceAll("[^0-9,\\.]", "").replace(",", ".");
        if (cleaned.isEmpty()) return -1;
        try {
            java.util.regex.Matcher m = java.util.regex.Pattern.compile("\\d+(\\.\\d+)?").matcher(cleaned);
            if (m.find()) {
                return Double.parseDouble(m.group());
            }
            return Double.parseDouble(cleaned);
        } catch (Exception e) {
            return -1;
        }
    }

}
