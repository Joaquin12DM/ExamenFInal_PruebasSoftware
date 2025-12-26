package edu.pe.cibertec.steps;

import edu.pe.cibertec.config.AppiumConfig;
import edu.pe.cibertec.pages.CartPage;
import edu.pe.cibertec.pages.CheckoutPage;
import edu.pe.cibertec.pages.HomePage;
import edu.pe.cibertec.pages.LoginPage;
import edu.pe.cibertec.pages.ProductDetailPage;
import io.appium.java_client.android.AndroidDriver;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import static org.junit.jupiter.api.Assertions.*;

public class CheckoutSteps {

    private AndroidDriver driver;
    private CheckoutPage checkoutPage;
    private CartPage cartPage;
    private HomePage homePage;
    private LoginPage loginPage;
    private ProductDetailPage productDetailPage;

    // HOOKS

    @Before("@checkout")
    public void setUp() {
        driver = AppiumConfig.getDriver();
        checkoutPage = new CheckoutPage(driver);
        cartPage = new CartPage(driver);
        homePage = new HomePage(driver);
        loginPage = new LoginPage(driver);
        productDetailPage = new ProductDetailPage(driver);
    }

    @After("@checkout")
    public void tearDown() {
        if (driver != null) {
            AppiumConfig.quitDriver();
        }
    }

    @Given("que el usuario tiene productos en el carrito")
    public void queElUsuarioTieneProductosEnElCarrito() {
        try {
            if (!homePage.isHomePageDisplayed()) {
                loginPage.login("admin@test.com", "123456");
                Thread.sleep(1000);
            }

            String productName = "Laptop HP Pavilion";

            assertTrue(homePage.isProductDisplayed(productName),
                    "El producto no está disponible en la página principal");

            homePage.clickProduct(productName);
            Thread.sleep(1000);

            assertTrue(productDetailPage.isProductDetailDisplayed(),
                    "No se pudo acceder a la página de detalle del producto");

            productDetailPage.ClickAddToCart();
            Thread.sleep(1000);

            assertTrue(productDetailPage.isProductAddedMessageDisplayed(),
                    "No se muestra el mensaje de producto agregado al carrito");

            productDetailPage.goBack();
            Thread.sleep(800);

            homePage.clickCartTab();
            Thread.sleep(1000);

            assertTrue(cartPage.isCartDisplayed(), "No se pudo acceder al carrito");
            assertTrue(cartPage.hasProductsInCart(), "El carrito no tiene productos");
        } catch (Exception e) {
            fail("Error al preparar productos en el carrito: " + e.getMessage());
        }
    }

    @When("procede al checkout")
    public void procedeAlCheckout() {
        try {
            cartPage.clickProceedToCheckout();
            Thread.sleep(1000);

            assertTrue(checkoutPage.isCheckoutPageDisplayed(),
                    "No se pudo acceder a la página de checkout");
        } catch (Exception e) {
            fail("Error al proceder al checkout: " + e.getMessage());
        }
    }

    @When("ingresa los datos de envio")
    public void ingresaLosDatosDeEnvio() {
        try {
            checkoutPage.enterShippingAddress("La Esperanza");
            Thread.sleep(500);

            checkoutPage.selectPaymentMethod("contraentrega");
            Thread.sleep(500);
        } catch (Exception e) {
            fail("Error al ingresar datos de envío: " + e.getMessage());
        }
    }

    @When("confirma la compra")
    public void confirmaLaCompra() {
        try {
            checkoutPage.confirmPurchase();
            Thread.sleep(2000);
        } catch (Exception e) {
            fail("Error al confirmar la compra: " + e.getMessage());
        }
    }

    @Then("deberia ver el mensaje de compra existosa")
    public void deberiaVerElMensajeDeCompraExitosa() {
        try {
            Thread.sleep(1500);

            assertTrue(checkoutPage.isSuccessMessageDisplayed(),
                    "No se muestra el mensaje de compra/pedido exitoso");

            String successMessage = checkoutPage.getSuccessMessageText();
            assertNotNull(successMessage, "El mensaje de éxito está vacío");

            String messageLower = successMessage.toLowerCase();
            assertTrue(messageLower.contains("confirmado") ||
                       messageLower.contains("exitoso") ||
                       messageLower.contains("exitosa"),
                    "El mensaje no contiene 'confirmado/exitoso/exitosa': " + successMessage);
        } catch (Exception e) {
            fail("Error al verificar mensaje de compra exitosa: " + e.getMessage());
        }
    }

    @Given("que el usuario tiene el carrito vacio")
    public void queElUsuarioTieneElCarritoVacio() {
        try {
            if (!homePage.isHomePageDisplayed()) {
                loginPage.login("admin@test.com", "123456");
                Thread.sleep(1000);
            }

            homePage.clickCartTab();
            Thread.sleep(1000);

            assertTrue(cartPage.isCartDisplayed(), "No se pudo acceder al carrito");
            assertTrue(cartPage.isCartEmpty(), "El carrito no está vacío");
        } catch (Exception e) {
            fail("Error al verificar carrito vacío: " + e.getMessage());
        }
    }

    @When("intenta proceder al checkout")
    public void intentaProceberAlCheckout() {
        try {
            try {
                cartPage.clickProceedToCheckout();
                Thread.sleep(800);
            } catch (Exception e) {
            }
        } catch (Exception e) {
        }
    }

    @Then("deberia ver mensaje de carrito vacio")
    public void deberiaVerMensajeDeCarritoVacio() {
        assertTrue(cartPage.isCartEmpty(),
                "No se muestra el mensaje de carrito vacío");

        assertFalse(checkoutPage.isCheckoutPageDisplayed(),
                "No debería poder acceder al checkout con carrito vacío");
    }

    @When("intenta confirmar la compra sin ingresar direccion")
    public void intentaConfirmarLaCompraSinIngresarDireccion() {
        try {
            checkoutPage.clearShippingAddress();
            Thread.sleep(500);

            checkoutPage.selectPaymentMethod("contraentrega");
            Thread.sleep(500);

            checkoutPage.confirmPurchase();
            Thread.sleep(1500);
        } catch (Exception e) {
        }
    }

    @Then("deberia ver mensaje de error de direccion requerida")
    public void deberiaVerMensajeDeErrorDeDireccionRequerida() {
        assertTrue(checkoutPage.isErrorMessageDisplayed() ||
                   checkoutPage.isAddressFieldEmpty(),
                "No se muestra mensaje de error o validación de dirección");

        assertFalse(checkoutPage.isSuccessMessageDisplayed(),
                "No debería mostrar mensaje de éxito sin dirección");
    }
}

