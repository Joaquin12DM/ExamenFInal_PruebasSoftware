package edu.pe.cibertec.pages;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class CheckoutPage {

    private final AndroidDriver driver;
    private final WebDriverWait wait;

    public CheckoutPage(AndroidDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // LOCALIZADORES DE PANTALLA

    // Título de la página de Checkout
    private WebElement getCheckoutTitle() {
        return driver.findElement(
                AppiumBy.androidUIAutomator(
                        "new UiSelector().text(\"Checkout\").className(\"android.widget.TextView\")"
                )
        );
    }

    // Sección de Dirección de envío
    private WebElement getShippingAddressTitle() {
        return driver.findElement(
                AppiumBy.androidUIAutomator(
                        "new UiSelector().text(\"Dirección de envío\").className(\"android.widget.TextView\")"
                )
        );
    }

    // Campo de dirección
    private WebElement getAddressField() {
        return driver.findElement(
                AppiumBy.androidUIAutomator(
                        "new UiSelector().className(\"android.widget.EditText\").instance(0)"
                )
        );
    }

    // Campo de ciudad
    private WebElement getCityField() {
        return driver.findElement(
                AppiumBy.androidUIAutomator(
                        "new UiSelector().className(\"android.widget.EditText\").instance(1)"
                )
        );
    }

    // Campo de código postal
    private WebElement getPostalCodeField() {
        return driver.findElement(
                AppiumBy.androidUIAutomator(
                        "new UiSelector().className(\"android.widget.EditText\").instance(2)"
                )
        );
    }

    // Título de método de pago
    private WebElement getPaymentMethodTitle() {
        return driver.findElement(
                AppiumBy.androidUIAutomator(
                        "new UiSelector().text(\"Método de pago\").className(\"android.widget.TextView\")"
                )
        );
    }

    // Radio button de Tarjeta de crédito/débito
    private WebElement getCreditCardRadioButton() {
        return driver.findElement(
                AppiumBy.androidUIAutomator(
                        "new UiSelector().text(\"Tarjeta de crédito/débito\").className(\"android.widget.TextView\")"
                )
        );
    }

    // Radio button de Yape
    private WebElement getYapeRadioButton() {
        return driver.findElement(
                AppiumBy.androidUIAutomator(
                        "new UiSelector().text(\"Yape\").className(\"android.widget.TextView\")"
                )
        );
    }

    // Radio button de Contraentrega
    private WebElement getCashOnDeliveryRadioButton() {
        return driver.findElement(
                AppiumBy.androidUIAutomator(
                        "new UiSelector().text(\"Contraentrega\").className(\"android.widget.TextView\")"
                )
        );
    }

    // Campo de número de tarjeta
    private WebElement getCardNumberField() {
        return driver.findElement(
                AppiumBy.androidUIAutomator(
                        "new UiSelector().className(\"android.widget.EditText\").instance(3)"
                )
        );
    }

    // Campo de fecha de expiración (MM/YY)
    private WebElement getExpiryDateField() {
        return driver.findElement(
                AppiumBy.androidUIAutomator(
                        "new UiSelector().className(\"android.widget.EditText\").instance(4)"
                )
        );
    }

    // Campo de CVV
    private WebElement getCvvField() {
        return driver.findElement(
                AppiumBy.androidUIAutomator(
                        "new UiSelector().className(\"android.widget.EditText\").instance(5)"
                )
        );
    }

    // Resumen del pedido
    private WebElement getOrderSummaryTitle() {
        return driver.findElement(
                AppiumBy.androidUIAutomator(
                        "new UiSelector().text(\"Resumen del pedido\").className(\"android.widget.TextView\")"
                )
        );
    }

    // Subtotal
    private WebElement getSubtotalValue() {
        return driver.findElement(
                AppiumBy.androidUIAutomator(
                        "new UiSelector().text(\"Subtotal\").className(\"android.widget.TextView\")"
                )
        ).findElement(AppiumBy.xpath("following-sibling::android.widget.TextView[1]"));
    }

    // Total
    private WebElement getTotalValue() {
        return driver.findElement(
                AppiumBy.androidUIAutomator(
                        "new UiSelector().text(\"Total\").className(\"android.widget.TextView\")"
                )
        ).findElement(AppiumBy.xpath("following-sibling::android.widget.TextView[1]"));
    }

    // Botón de confirmar compra
    private WebElement getConfirmPurchaseButton() {
        // Buscar directamente por el TextView "Confirmar Compra"
        return driver.findElement(
                AppiumBy.androidUIAutomator(
                        "new UiSelector().text(\"Confirmar Compra\").className(\"android.widget.TextView\")"
                )
        );
    }

    // Mensaje de éxito
    private WebElement getSuccessMessage() {
        // Buscar por "pedido confirmado" o "compra exitosa" o cualquier variante
        try {
            return driver.findElement(
                    AppiumBy.androidUIAutomator(
                            "new UiSelector().textMatches(\".*[Pp]edido [Cc]onfirmado.*|.*[Cc]ompra [Ee]xitosa.*|.*[Pp]edido [Ee]xitoso.*\").className(\"android.widget.TextView\")"
                    )
            );
        } catch (Exception e) {
            // Fallback: buscar cualquier mensaje que contenga "confirmado" o "exitoso"
            return driver.findElement(
                    AppiumBy.androidUIAutomator(
                            "new UiSelector().textMatches(\".*confirmado.*|.*exitoso.*\").className(\"android.widget.TextView\")"
                    )
            );
        }
    }

    // Mensaje de error o alerta
    private WebElement getErrorMessage() {
        return driver.findElement(
                AppiumBy.androidUIAutomator(
                        "new UiSelector().textContains(\"error\").className(\"android.widget.TextView\")"
                )
        );
    }

    // ACCIONES DE LOS ELEMENTOS

    // Ingresar dirección de envío (simplificado - solo dirección)
    public void enterShippingAddress(String address) {
        wait.until(ExpectedConditions.visibilityOf(getShippingAddressTitle()));

        // Ingresar dirección
        getAddressField().click();
        getAddressField().clear();
        getAddressField().sendKeys(address);
    }

    // Limpiar el campo de dirección (para tests que validan campo vacío)
    public void clearShippingAddress() {
        wait.until(ExpectedConditions.visibilityOf(getShippingAddressTitle()));

        // Limpiar dirección
        getAddressField().click();
        getAddressField().clear();
    }

    // Ingresar dirección de envío completa
    public void enterShippingAddressComplete(String address, String city, String postalCode) {
        wait.until(ExpectedConditions.visibilityOf(getShippingAddressTitle()));

        // Ingresar dirección
        getAddressField().click();
        getAddressField().clear();
        getAddressField().sendKeys(address);

        // Ingresar ciudad
        getCityField().click();
        getCityField().clear();
        getCityField().sendKeys(city);

        // Ingresar código postal
        getPostalCodeField().click();
        getPostalCodeField().clear();
        getPostalCodeField().sendKeys(postalCode);
    }

    // Seleccionar método de pago
    public void selectPaymentMethod(String paymentMethod) {
        wait.until(ExpectedConditions.visibilityOf(getPaymentMethodTitle()));

        switch (paymentMethod.toLowerCase()) {
            case "tarjeta":
            case "credito":
            case "debito":
                getCreditCardRadioButton().click();
                break;
            case "yape":
                getYapeRadioButton().click();
                break;
            case "contraentrega":
            case "efectivo":
                getCashOnDeliveryRadioButton().click();
                break;
            default:
                getCreditCardRadioButton().click();
        }
    }

    // Ingresar datos de tarjeta
    public void enterCardDetails(String cardNumber, String expiryDate, String cvv) {
        wait.until(ExpectedConditions.visibilityOf(getCardNumberField()));

        getCardNumberField().click();
        getCardNumberField().clear();
        getCardNumberField().sendKeys(cardNumber);

        getExpiryDateField().click();
        getExpiryDateField().clear();
        getExpiryDateField().sendKeys(expiryDate);

        getCvvField().click();
        getCvvField().clear();
        getCvvField().sendKeys(cvv);
    }

    // Confirmar la compra
    public void confirmPurchase() {
        try {
            System.out.println("🔍 Intentando confirmar compra...");

            // Hacer scroll usando scrollIntoView directamente hacia el texto "Confirmar Compra"
            try {
                driver.findElement(
                        AppiumBy.androidUIAutomator(
                                "new UiScrollable(new UiSelector().scrollable(true))" +
                                ".scrollIntoView(new UiSelector().text(\"Confirmar Compra\"))"
                        )
                );
                System.out.println("✅ Scroll hacia 'Confirmar Compra' completado");
            } catch (Exception scrollEx) {
                System.out.println("⚠️ scrollIntoView falló, intentando swipe manual...");
                // Swipe manual si scrollIntoView no funciona
                int startX = 540; // Centro horizontal
                int startY = 1800; // Desde abajo
                int endY = 600; // Hacia arriba

                for (int i = 0; i < 5; i++) {
                    driver.findElement(
                            AppiumBy.androidUIAutomator(
                                    "new UiScrollable(new UiSelector().scrollable(true)).scrollForward()"
                            )
                    );
                    Thread.sleep(500);
                }
            }

            // Esperar a que el botón sea visible
            Thread.sleep(1500);

            // Buscar y hacer clic en el botón "Confirmar Compra"
            WebElement confirmButton = driver.findElement(
                    AppiumBy.androidUIAutomator(
                            "new UiSelector().text(\"Confirmar Compra\").className(\"android.widget.TextView\")"
                    )
            );

            System.out.println("✅ Botón 'Confirmar Compra' encontrado");

            // Hacer clic en el botón
            confirmButton.click();

            System.out.println("✅ Click en botón 'Confirmar Compra' realizado exitosamente");
        } catch (Exception e) {
            System.err.println("❌ Error al hacer clic en 'Confirmar Compra': " + e.getMessage());
            e.printStackTrace();
            throw new RuntimeException("No se pudo hacer clic en el botón de confirmar compra", e);
        }
    }

    // VALIDACIONES

    // Verificar que estamos en la página de checkout
    public boolean isCheckoutPageDisplayed() {
        try {
            wait.until(ExpectedConditions.visibilityOf(getCheckoutTitle()));
            return getCheckoutTitle().isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    // Verificar que el mensaje de compra exitosa es visible
    public boolean isSuccessMessageDisplayed() {
        try {
            wait.until(ExpectedConditions.visibilityOf(getSuccessMessage()));
            return getSuccessMessage().isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    // Obtener el texto del mensaje de éxito
    public String getSuccessMessageText() {
        try {
            wait.until(ExpectedConditions.visibilityOf(getSuccessMessage()));
            return getSuccessMessage().getText();
        } catch (Exception e) {
            return "";
        }
    }

    // Verificar que hay un mensaje de error
    public boolean isErrorMessageDisplayed() {
        try {
            return getErrorMessage().isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    // Verificar que el campo de dirección está vacío
    public boolean isAddressFieldEmpty() {
        try {
            String addressText = getAddressField().getText();
            return addressText == null || addressText.isEmpty() || addressText.equals("Dirección");
        } catch (Exception e) {
            return false;
        }
    }

    // Verificar que el total es visible
    public boolean isTotalDisplayed() {
        try {
            return getTotalValue().isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    // Obtener el valor del total
    public String getTotalAmount() {
        try {
            wait.until(ExpectedConditions.visibilityOf(getTotalValue()));
            return getTotalValue().getText();
        } catch (Exception e) {
            return "";
        }
    }
}

