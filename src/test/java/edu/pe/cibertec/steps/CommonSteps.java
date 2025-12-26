package edu.pe.cibertec.steps;

import edu.pe.cibertec.config.AppiumConfig;
import edu.pe.cibertec.pages.HomePage;
import edu.pe.cibertec.pages.LoginPage;
import io.appium.java_client.android.AndroidDriver;
import io.cucumber.java.en.Given;

import static org.junit.jupiter.api.Assertions.*;

public class CommonSteps {

    @Given("que el usuario esta logueado en la aplicacion")
    public void queElUsuarioEstaLogueadoEnLaAplicacion() {
        try {
            AndroidDriver driver = AppiumConfig.getDriver();
            LoginPage loginPage = new LoginPage(driver);
            HomePage homePage = new HomePage(driver);

            String email = "admin@test.com";
            String password = "123456";

            loginPage.login(email, password);

            Thread.sleep(1500);

            boolean isHomeDisplayed = homePage.isHomePageDisplayed();

            assertTrue(isHomeDisplayed,
                    "El usuario no pudo iniciar sesión correctamente");
        } catch (Exception e) {
            fail("Error al realizar login: " + e.getMessage());
        }
    }
}

