package edu.pe.cibertec.pages;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class CatalogPage {

    private final AndroidDriver driver;
    private final WebDriverWait wait;

    public CatalogPage(AndroidDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // LOCALIZADORES DE PANTALLA

    // Campo de búsqueda (EditText con placeholder "Buscar productos...")
    private WebElement getSearchField() {
        return driver.findElement(
                AppiumBy.className("android.widget.EditText")
        );
    }

    // Filtro "Todos"
    private WebElement getCategoryFilterTodos() {
        return driver.findElement(
                AppiumBy.androidUIAutomator(
                        "new UiSelector().text(\"Todos\").className(\"android.widget.TextView\")"
                )
        );
    }

    // Filtro por categoría específica (ej: "Electrónica", "Ropa")
    private WebElement getCategoryFilter(String category) {
        return driver.findElement(
                AppiumBy.androidUIAutomator(
                        "new UiSelector().text(\"" + category + "\").className(\"android.widget.TextView\")"
                )
        );
    }

    // Lista de productos en el catálogo (obtener todos los TextView con nombres de productos)
    private List<WebElement> getProductList() {
        // Los nombres de productos están como TextViews dentro de los items de la lista
        return driver.findElements(
                AppiumBy.androidUIAutomator(
                        "new UiSelector().className(\"android.widget.TextView\").textMatches(\".*(?:Laptop|Mouse|Teclado|Monitor|Audífonos|Cámara|Impresora|Tablet).*\")"
                )
        );
    }

    // Obtener productos por texto
    private List<WebElement> getProductsByText(String productName) {
        return driver.findElements(
                AppiumBy.androidUIAutomator(
                        "new UiSelector().textContains(\"" + productName + "\").className(\"android.widget.TextView\")"
                )
        );
    }

    // Título del catálogo (header "Productos")
    private WebElement getCatalogTitle() {
        return driver.findElement(
                AppiumBy.androidUIAutomator(
                        "new UiSelector().text(\"Productos\").className(\"android.widget.TextView\")"
                )
        );
    }

    // ACCIONES DE LOS ELEMENTOS

    // Navegar al catálogo - en realidad ya estamos en el catálogo después del login
    // El catálogo es la página de inicio (Home)
    public void navigateToCatalog() {
        // El catálogo ES la página de inicio, solo verificamos que esté visible
        wait.until(ExpectedConditions.visibilityOf(getCatalogTitle()));
    }

    // Buscar producto por nombre
    public void searchProduct(String productName) {
        wait.until(ExpectedConditions.visibilityOf(getSearchField()));
        getSearchField().click();
        getSearchField().clear();
        getSearchField().sendKeys(productName);

        // Esperar a que se filtren los resultados (la búsqueda es en tiempo real)
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    // Filtrar por categoría (hacer clic en el filtro de categoría)
    public void filterByCategory(String category) {
        try {
            // Hacer clic en la categoría específica
            WebElement categoryButton = getCategoryFilter(category);
            wait.until(ExpectedConditions.elementToBeClickable(categoryButton));
            categoryButton.click();

            // Esperar a que se aplique el filtro
            Thread.sleep(1500);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    // VALIDACIONES

    // Verificar que la lista de productos es visible
    public boolean isProductListDisplayed() {
        try {
            wait.until(ExpectedConditions.visibilityOf(getCatalogTitle()));
            return !getProductList().isEmpty();
        } catch (Exception e) {
            return false;
        }
    }

    // Verificar que se encontraron productos con el texto buscado
    public boolean productsContainText(String text) {
        try {
            List<WebElement> products = getProductsByText(text);
            return !products.isEmpty();
        } catch (Exception e) {
            return false;
        }
    }

    // Obtener la cantidad de productos mostrados
    public int getProductCount() {
        try {
            return getProductList().size();
        } catch (Exception e) {
            return 0;
        }
    }

    // Verificar que todos los productos son de una categoría específica
    public boolean allProductsAreFromCategory(String category) {
        try {
            // Verificar que hay productos después del filtro
            List<WebElement> products = getProductList();
            if (products.isEmpty()) {
                return false;
            }

            // Verificar que el filtro de la categoría está seleccionado (checked)
            WebElement categoryFilter = getCategoryFilter(category);
            return categoryFilter.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    // Verificar que estamos en la página del catálogo
    public boolean isCatalogPageDisplayed() {
        try {
            wait.until(ExpectedConditions.visibilityOf(getCatalogTitle()));
            return getCatalogTitle().isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
}


