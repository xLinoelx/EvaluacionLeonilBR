package steps;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.After;

import io.cucumber.java.Scenario;
import java.io.IOException;
import org.openqa.selenium.WebDriver;
import utils.Evidencia;
import org.openqa.selenium.TimeoutException;
import utils.Navegador;
import utils.Configuracion;
import org.openqa.selenium.support.ui.WebDriverWait;

import org.junit.Assert;
import java.time.Duration;

import pages.LoginFailed;
import pages.LoginSucess;

public class LoginSteps {

    WebDriver driver;
    LoginFailed loginFailedPage;
    LoginSucess loginSucessPage;

    @Given("estoy en la página de login")
    public void abrirPaginaLogin() {

        driver = Navegador.iniciarNavegador();
        driver.get(Configuracion.obtener("url"));

        loginFailedPage = new LoginFailed(driver);
    }

    @When("ingreso un usuario y una contraseña incorrectos")
    public void ingresarCredencialesIncorrectas() {

        loginFailedPage.ingresarUsuario(Configuracion.obtener("usuarioIncorrecto"));
        loginFailedPage.ingresarContrasena(Configuracion.obtener("contrasenaIncorrecta"));
    }

    @And("hago clic en el botón Login")
    public void hacerClicLogin() {

        loginFailedPage.hacerClicLogin();
    }

    @Then("debo visualizar el mensaje de error {string}")
    public void validarMensajeError(String mensajeEsperado) {

        WebDriverWait espera = new WebDriverWait(
            driver, Duration.ofSeconds(10)
        );

        try {
            String mensajeActual = espera.until(d -> {
                String texto = loginFailedPage.obtenerMensajeError();
                return texto.isBlank() ? null : texto;
            });
            Assert.assertEquals("El mensaje de rechazo fue diferente",
                    mensajeEsperado, mensajeActual);
        } catch (TimeoutException e) {
            Assert.fail("DemoQA no mostró el mensaje de rechazo en 10 segundos.");
        }
    }

    @When("ingreso un usuario y una contraseña correctos")
    public void ingresarCredencialesCorrectas() {
        loginFailedPage.ingresarUsuario(Configuracion.obtener("usuarioCorrecto"));
        loginFailedPage.ingresarContrasena(Configuracion.obtener("contrasenaCorrecta"));
    }

    @Then("debo visualizar el nombre de usuario en el perfil")
    public void validarLoginCorrecto() {
        loginSucessPage = new LoginSucess(driver);

        String usuarioEsperado = Configuracion.obtener("usuarioCorrecto");
        try {
            String usuarioActual = loginSucessPage.obtenerNombreUsuario();
            Assert.assertEquals("El perfil pertenece a otro usuario", usuarioEsperado, usuarioActual);
        } catch (TimeoutException e) {
            Assert.fail("No apareció el nombre de usuario en el perfil en 10 segundos.");
        }
        Assert.assertTrue("El botón de salir no está visible",
                loginSucessPage.visualizarBotonSalir());
    }

    @After
    public void cerrarNavegador(Scenario escenario) throws IOException {

        Evidencia.guardarYCerrar(driver, escenario);
    }
}
