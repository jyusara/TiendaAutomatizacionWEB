package com.nttdata.stepsdefinitions;

import com.nttdata.steps.LoginStoreSteps;
import com.nttdata.steps.StoreSteps;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.Assert;
import org.openqa.selenium.WebDriver;

import static com.nttdata.core.DriverManager.getDriver;
import static com.nttdata.core.DriverManager.screenShot;

public class StoreStepdef {

    private WebDriver driver;
    private LoginStoreSteps loginSteps;
    private StoreSteps storeSteps;

    @Given("estoy en la página de la tienda")
    public void estoyEnLaPáginaDeLaTienda() {
        driver = getDriver();
        loginSteps = new LoginStoreSteps(driver);
        storeSteps = new StoreSteps(driver);

        driver.get("https://qalab.bensg.com/store/pe/");
        screenShot();

    }

    @And("me logueo con mi usuario {string} y clave {string}")
    public void meLogueoConMiUsuarioYClave(String usuario, String clave) {
        try {
            loginSteps.abrirFormularioLogin();
            screenShot();

            loginSteps.ingresarCredenciales(usuario, clave);
            screenShot();

            loginSteps.confirmarLogin();
            screenShot();

            if (!loginSteps.isLoginSuccessful()) {
                Assert.fail("Inicio de sesión FALLIDO con credenciales: " + usuario + " / " + clave);
            }
        } catch (AssertionError ae) {
            throw ae;
        } catch (Exception e) {
            Assert.fail("Error durante el proceso de login: " + e.getMessage());
        }
    }

    @When("navego a la categoria {string} y subcategoria {string}")
    public void navegoALaCategoriaYSubcategoria(String categoria, String subcategoria) {
        try {
            storeSteps.navegarACategoria(categoria, subcategoria);
            screenShot();
        } catch (Exception e) {
            Assert.fail("No se pudo navegar a la categoría/subcategoría: " + categoria + " / " + subcategoria
                    + " -> " + e.getMessage());
        }
    }

    @And("agrego {int} unidades del primer producto al carrito")
    public void agregoUnidadesDelPrimerProductoAlCarrito(int unidades) {
        try {
            storeSteps.agregarProductoAlCarrito(unidades);
            screenShot();
        } catch (Exception e) {
            Assert.fail("Fallo al agregar producto al carrito: " + e.getMessage());
        }
    }

    @Then("valido en el popup la confirmación del producto agregado")
    public void validoEnElPopupLaConfirmaciónDelProductoAgregado() {
        try {
            storeSteps.validarPopupProductoAgregado();
            screenShot();
        } catch (AssertionError ae) {
            throw ae;
        } catch (Exception e) {
            Assert.fail("No se mostró el popup de confirmación: " + e.getMessage());
        }
    }

    @And("valido en el popup que el monto total sea calculado correctamente")
    public void validoEnElPopupQueElMontoTotalSeaCalculadoCorrectamente() {
        try {
            storeSteps.validarMontoPopup();
            screenShot();
        } catch (AssertionError ae) {
            throw ae;
        } catch (Exception e) {
            Assert.fail("La validación del monto en el popup falló: " + e.getMessage());
        }
    }

    @When("finalizo la compra")
    public void finalizoLaCompra() {
        try {
            storeSteps.finalizarCompra();
            screenShot();
        } catch (Exception e) {
            Assert.fail("No se pudo finalizar la compra / ir al carrito: " + e.getMessage());
        }
    }

    @Then("valido el titulo de la pagina del carrito")
    public void validoElTituloDeLaPaginaDelCarrito() {
        try {
            storeSteps.validarTituloCarrito();
            screenShot();
        } catch (AssertionError ae) {
            throw ae;
        } catch (Exception e) {
            Assert.fail("Validación del título del carrito falló: " + e.getMessage());
        }
    }

    @And("vuelvo a validar el calculo de precios en el carrito")
    public void vuelvoAValidarElCalculoDePreciosEnElCarrito() {
        try {
            storeSteps.validarCalculoPreciosCarrito();
            screenShot();
        } catch (AssertionError ae) {
            throw ae;
        } catch (Exception e) {
            Assert.fail("Validación del cálculo de precios en el carrito falló: " + e.getMessage());
        }
    }
}
