package com.nttdata.steps;

import com.nttdata.page.LoginStorePage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import static com.nttdata.core.DriverManager.screenShot;

public class LoginStoreSteps {

    private final WebDriver driver;
    private final WebDriverWait wait;
    private final LoginStorePage loginPage;



    public LoginStoreSteps(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(12));
        this.loginPage = new LoginStorePage(driver);
    }

    public void abrirFormularioLogin() {
        wait.until(ExpectedConditions.elementToBeClickable(loginPage.getBtnAbrirLoginBy())).click();
    }

    public void ingresarCredenciales(String usuario, String clave) {
        WebElement email = wait.until(ExpectedConditions.visibilityOfElementLocated(loginPage.getInputEmailBy()));
        email.clear();
        email.sendKeys(usuario);

        WebElement pass = wait.until(ExpectedConditions.visibilityOfElementLocated(loginPage.getInputPasswordBy()));
        pass.clear();
        pass.sendKeys(clave);
    }

    public void confirmarLogin() {
        wait.until(ExpectedConditions.elementToBeClickable(loginPage.getBtnSubmitLoginBy())).click();
        // esperar que procese
        try { Thread.sleep(900); } catch (InterruptedException ignored) {}
    }

    public boolean isLoginSuccessful() {
        try {
            return wait.withTimeout(Duration.ofSeconds(8))
                    .until(ExpectedConditions.visibilityOfElementLocated(loginPage.getLocatorUserNameAfterLoginBy()))
                    .isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public void verificarInicioSesionOFail() {
        screenShot();
        if (!isLoginSuccessful()) {
            throw new AssertionError("No se detectó el nombre de usuario después del login - login NO exitoso");
        }
    }


}
