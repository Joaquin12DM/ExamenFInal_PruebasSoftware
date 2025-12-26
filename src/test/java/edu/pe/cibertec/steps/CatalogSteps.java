package edu.pe.cibertec.steps;

import edu.pe.cibertec.config.AppiumConfig;
import edu.pe.cibertec.pages.CatalogPage;
import edu.pe.cibertec.pages.HomePage;
import edu.pe.cibertec.pages.LoginPage;
import io.appium.java_client.android.AndroidDriver;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import static org.junit.jupiter.api.Assertions.*;

public class CatalogSteps {

    private AndroidDriver driver;
    private CatalogPage catalogPage;
    private LoginPage loginPage;
    private HomePage homePage;

    // HOOKS

    @Before("@catalogo")
    public void setUp() {
        driver = AppiumConfig.getDriver();
        catalogPage = new CatalogPage(driver);
        loginPage = new LoginPage(driver);
        homePage = new HomePage(driver);
    }

    @After("@catalogo")
    public void tearDown() {
        if (driver != null) {
            AppiumConfig.quitDriver();
        }
    }

    @When("navega al catalogo de productos")
    public void navegaAlCatalogoDeProductos() {
        try {
            catalogPage.navigateToCatalog();
            Thread.sleep(500);
        } catch (Exception e) {
            fail("Error al navegar al catálogo: " + e.getMessage());
        }
    }

    @Then("deberia ver la lista de productos disponibles")
    public void deberiaVerLaListaDeProductosDisponibles() {
        assertTrue(catalogPage.isCatalogPageDisplayed(),
                "La página del catálogo no está visible");

        assertTrue(catalogPage.isProductListDisplayed(),
                "No se encontraron productos en el catálogo");

        int productCount = catalogPage.getProductCount();
        assertTrue(productCount > 0,
                "La lista de productos está vacía. Productos encontrados: " + productCount);
    }

    @Given("que el usuario esta en el catalogo")
    public void queElUsuarioEstaEnElCatalogo() {
        try {
            if (!homePage.isHomePageDisplayed()) {
                loginPage.login("admin@test.com", "123456");
                Thread.sleep(1000);
                assertTrue(homePage.isHomePageDisplayed(),
                        "El usuario no pudo iniciar sesión correctamente");
            }

            assertTrue(catalogPage.isCatalogPageDisplayed(),
                    "El usuario no está en la página del catálogo");
        } catch (Exception e) {
            fail("Error al verificar que el usuario está en el catálogo: " + e.getMessage());
        }
    }

    @When("busca el producto {string}")
    public void buscaElProducto(String productName) {
        try {
            catalogPage.searchProduct(productName);
            Thread.sleep(1000);
        } catch (Exception e) {
            fail("Error al buscar el producto: " + e.getMessage());
        }
    }

    @Then("deberia ver productos que contengan {string}")
    public void deberiaVerProductosQueContengan(String productName) {
        assertTrue(catalogPage.productsContainText(productName),
                "No se encontraron productos que contengan '" + productName + "'");

        int productCount = catalogPage.getProductCount();
        assertTrue(productCount > 0,
                "No hay productos en los resultados de búsqueda");
    }

    @When("filtra los productos por la categoria {string}")
    public void filtraLosProductosPorLaCategoria(String category) {
        try {
            catalogPage.filterByCategory(category);
            Thread.sleep(1000);
        } catch (Exception e) {
            fail("Error al filtrar por categoría: " + e.getMessage());
        }
    }

    @Then("deberia ver solo productos de la categoria {string}")
    public void deberiaVerSoloProductosDeLaCategoria(String category) {
        int productCount = catalogPage.getProductCount();
        assertTrue(productCount > 0,
                "No se encontraron productos de la categoría '" + category + "'");

        assertTrue(catalogPage.allProductsAreFromCategory(category),
                "No todos los productos pertenecen a la categoría '" + category + "'");
    }
}

