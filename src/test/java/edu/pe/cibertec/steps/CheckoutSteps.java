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
        System.out.println("=== Iniciando prueba de Checkout ===");
        driver = AppiumConfig.getDriver();
        checkoutPage = new CheckoutPage(driver);
        cartPage = new CartPage(driver);
        homePage = new HomePage(driver);
        loginPage = new LoginPage(driver);
        productDetailPage = new ProductDetailPage(driver);
        System.out.println("Driver inicializado correctamente para Checkout");
    }

    @After("@checkout")
    public void tearDown() {
        System.out.println("=== Finalizando prueba de Checkout ===");
        if (driver != null) {
            try {
                System.out.println("Estado final de la aplicación capturado");
            } catch (Exception e) {
                System.err.println("Error al capturar estado final: " + e.getMessage());
            }
            AppiumConfig.quitDriver();
            System.out.println("Driver cerrado correctamente");
        }
    }

    // STEP DEFINITIONS

    @Given("que el usuario tiene productos en el carrito")
    public void queElUsuarioTieneProductosEnElCarrito() {
        System.out.println("Step: Usuario debe tener productos en el carrito");

        try {
            // Realizar login si no está logueado
            if (!homePage.isHomePageDisplayed()) {
                loginPage.login("admin@test.com", "123456");
                Thread.sleep(2000);
            }

            // Agregar un producto al carrito
            String productName = "Laptop HP Pavilion";

            // Verificar que hay productos en la página
            assertTrue(homePage.isProductDisplayed(productName),
                    "El producto no está disponible en la página principal");

            // Hacer clic en el producto para ver sus detalles
            homePage.clickProduct(productName);
            Thread.sleep(1500);

            // Validar que estamos en la página de detalle del producto
            assertTrue(productDetailPage.isProductDetailDisplayed(),
                    "No se pudo acceder a la página de detalle del producto");

            // Hacer clic en el botón "Agregar al carrito"
            productDetailPage.ClickAddToCart();
            Thread.sleep(1500);

            // Validar que el mensaje de producto agregado aparece
            assertTrue(productDetailPage.isProductAddedMessageDisplayed(),
                    "No se muestra el mensaje de producto agregado al carrito");

            System.out.println("Producto agregado al carrito exitosamente");

            // Volver a la página principal
            productDetailPage.goBack();
            Thread.sleep(1000);

            // Ir al carrito
            homePage.clickCartTab();
            Thread.sleep(2000);

            // Validar que estamos en el carrito y hay productos
            assertTrue(cartPage.isCartDisplayed(), "No se pudo acceder al carrito");
            assertTrue(cartPage.hasProductsInCart(), "El carrito no tiene productos");

            System.out.println("Usuario tiene productos en el carrito confirmado");
        } catch (Exception e) {
            fail("Error al preparar productos en el carrito: " + e.getMessage());
        }
    }

    @When("procede al checkout")
    public void procedeAlCheckout() {
        System.out.println("Step: Procediendo al checkout");

        try {
            // Hacer clic en el botón "Proceder al Pago"
            cartPage.clickProceedToCheckout();
            Thread.sleep(2000);

            // Validar que estamos en la página de checkout
            assertTrue(checkoutPage.isCheckoutPageDisplayed(),
                    "No se pudo acceder a la página de checkout");

            System.out.println("Navegación a checkout exitosa");
        } catch (Exception e) {
            fail("Error al proceder al checkout: " + e.getMessage());
        }
    }

    @When("ingresa los datos de envio")
    public void ingresaLosDatosDeEnvio() {
        System.out.println("Step: Ingresando datos de envío");

        try {
            // Ingresar dirección "La Esperanza"
            checkoutPage.enterShippingAddress("La Esperanza");
            Thread.sleep(1000);

            // Seleccionar método de pago "Contraentrega"
            checkoutPage.selectPaymentMethod("contraentrega");
            Thread.sleep(1000);

            System.out.println("Datos de envío ingresados: La Esperanza - Contraentrega");
        } catch (Exception e) {
            fail("Error al ingresar datos de envío: " + e.getMessage());
        }
    }

    @When("confirma la compra")
    public void confirmaLaCompra() {
        System.out.println("Step: Confirmando la compra");

        try {
            // Hacer clic en el botón de confirmar compra
            checkoutPage.confirmPurchase();
            Thread.sleep(3000); // Esperar a que se procese la compra

            System.out.println("Compra confirmada");
        } catch (Exception e) {
            fail("Error al confirmar la compra: " + e.getMessage());
        }
    }

    @Then("deberia ver el mensaje de compra existosa")
    public void deberiaVerElMensajeDeCompraExitosa() {
        System.out.println("Step: Verificando mensaje de compra/pedido exitoso");

        try {
            // Esperar a que aparezca el mensaje de éxito
            Thread.sleep(2000);

            // Validar que el mensaje de éxito es visible
            assertTrue(checkoutPage.isSuccessMessageDisplayed(),
                    "No se muestra el mensaje de compra/pedido exitoso");

            // Obtener el texto del mensaje
            String successMessage = checkoutPage.getSuccessMessageText();
            assertNotNull(successMessage, "El mensaje de éxito está vacío");

            System.out.println("📝 Mensaje encontrado: " + successMessage);

            // Validar que el mensaje contiene "confirmado", "exitoso" o "exitosa"
            String messageLower = successMessage.toLowerCase();
            assertTrue(messageLower.contains("confirmado") ||
                       messageLower.contains("exitoso") ||
                       messageLower.contains("exitosa"),
                    "El mensaje no contiene 'confirmado/exitoso/exitosa': " + successMessage);

            System.out.println("✅ Validación exitosa: Mensaje de pedido/compra mostrado");
            System.out.println("✅ Mensaje completo: '" + successMessage + "'");
        } catch (AssertionError e) {
            System.err.println("❌ Error en validación: " + e.getMessage());
            throw e;
        } catch (Exception e) {
            fail("Error al verificar mensaje de éxito: " + e.getMessage());
        }
    }

    @Given("que el usuario tiene el carrito vacio")
    public void queElUsuarioTieneElCarritoVacio() {
        System.out.println("Step: Usuario debe tener el carrito vacío");

        try {
            // Realizar login si no está logueado
            if (!homePage.isHomePageDisplayed()) {
                loginPage.login("admin@test.com", "123456");
                Thread.sleep(2000);
            }

            // Ir al carrito
            homePage.clickCartTab();
            Thread.sleep(2000);

            // Validar que estamos en el carrito
            assertTrue(cartPage.isCartDisplayed(), "No se pudo acceder al carrito");

            // Validar que el carrito está vacío
            assertTrue(cartPage.isCartEmpty(), "El carrito no está vacío");

            System.out.println("Usuario tiene el carrito vacío confirmado");
        } catch (Exception e) {
            fail("Error al verificar carrito vacío: " + e.getMessage());
        }
    }

    @When("intenta proceder al checkout")
    public void intentaProceberAlCheckout() {
        System.out.println("Step: Intentando proceder al checkout con carrito vacío");

        try {
            // Intentar hacer clic en el botón "Proceder al Pago" (puede no existir o estar deshabilitado)
            try {
                cartPage.clickProceedToCheckout();
                Thread.sleep(1500);
            } catch (Exception e) {
                System.out.println("Botón de checkout no disponible (esperado con carrito vacío)");
            }

            System.out.println("Intento de proceder al checkout realizado");
        } catch (Exception e) {
            System.out.println("No se pudo proceder al checkout (esperado): " + e.getMessage());
        }
    }

    @Then("deberia ver mensaje de carrito vacio")
    public void deberiaVerMensajeDeCarritoVacio() {
        System.out.println("Step: Verificando mensaje de carrito vacío");

        // Validar que el mensaje de carrito vacío es visible
        assertTrue(cartPage.isCartEmpty(),
                "No se muestra el mensaje de carrito vacío");

        // Validar que NO estamos en la página de checkout
        assertFalse(checkoutPage.isCheckoutPageDisplayed(),
                "No debería poder acceder al checkout con carrito vacío");

        System.out.println("Validación exitosa: Mensaje de carrito vacío mostrado");
    }

    @When("intenta confirmar la compra sin ingresar direccion")
    public void intentaConfirmarLaCompraSinIngresarDireccion() {
        System.out.println("Step: Intentando confirmar compra sin dirección");

        try {

            // LIMPIAR el campo de dirección (viene con valor por defecto)
            checkoutPage.clearShippingAddress();
            Thread.sleep(500);

            System.out.println("Campo de dirección limpiado");

            // Seleccionar método de pago para que no sea ese el problema
            checkoutPage.selectPaymentMethod("contraentrega");
            Thread.sleep(1000);

            // Intentar confirmar la compra sin dirección
            checkoutPage.confirmPurchase();
            Thread.sleep(2000);

            System.out.println("Intento de confirmar compra sin dirección realizado");
        } catch (Exception e) {
            System.out.println("Error al intentar confirmar (esperado): " + e.getMessage());
        }
    }

    @Then("deberia ver mensaje de error de direccion requerida")
    public void deberiaVerMensajeDeErrorDeDireccionRequerida() {
        System.out.println("Step: Verificando mensaje de error de dirección requerida");

        // Validar que hay un mensaje de error
        assertTrue(checkoutPage.isErrorMessageDisplayed() ||
                   checkoutPage.isAddressFieldEmpty(),
                "No se muestra mensaje de error o validación de dirección");

        // Validar que NO se completó la compra
        assertFalse(checkoutPage.isSuccessMessageDisplayed(),
                "No debería mostrar mensaje de éxito sin dirección");

        System.out.println("Validación exitosa: No se permite checkout sin dirección");
    }
}

