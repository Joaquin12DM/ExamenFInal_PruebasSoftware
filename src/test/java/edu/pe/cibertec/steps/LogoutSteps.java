package edu.pe.cibertec.steps;

import edu.pe.cibertec.config.AppiumConfig;
import edu.pe.cibertec.pages.HomePage;
import edu.pe.cibertec.pages.LoginPage;
import edu.pe.cibertec.pages.ProfilePage;
import io.appium.java_client.android.AndroidDriver;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import static org.junit.jupiter.api.Assertions.*;

public class LogoutSteps {

    private AndroidDriver driver;
    private ProfilePage profilePage;
    private HomePage homePage;
    private LoginPage loginPage;

    @Before("@logout")
    public void setUp() {
        driver = AppiumConfig.getDriver();
        profilePage = new ProfilePage(driver);
        homePage = new HomePage(driver);
        loginPage = new LoginPage(driver);
    }

    @After("@logout")
    public void tearDown() {
        if (driver != null) {
            AppiumConfig.quitDriver();
        }
    }

    @When("hace clic en el menu de usuario")
    public void haceClicEnElMenuDeUsuario() {
        try {
            profilePage.clickProfileTab();
            Thread.sleep(800);

            assertTrue(profilePage.isProfilePageDisplayed(),
                    "No se pudo acceder a la página de perfil");
        } catch (Exception e) {
            fail("Error al acceder al menú de usuario: " + e.getMessage());
        }
    }

    @When("hace clic en cerrar sesion")
    public void haceClicEnCerrarSesion() {
        try {
            boolean isVisible = profilePage.isLogoutButtonDisplayed();
            assertTrue(isVisible, "El botón de cerrar sesión no está visible");

            profilePage.clickLogoutButton();
            Thread.sleep(1000);
        } catch (Exception e) {
            fail("Error al hacer clic en cerrar sesión: " + e.getMessage());
        }
    }

    @Then("deberia regresar a la pantalla de login")
    public void deberiaRegresarALaPantallaDeLogin() {
        try {
            Thread.sleep(1000);

            assertFalse(homePage.isHomePageDisplayed(),
                    "No se cerró la sesión correctamente, aún estamos en la página principal");

            assertTrue(loginPage.isLoginPageDisplayed(),
                    "No se regresó a la pantalla de login");
        } catch (Exception e) {
            fail("Error al verificar la pantalla de login: " + e.getMessage());
        }
    }
}

