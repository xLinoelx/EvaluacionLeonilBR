package steps;

import io.cucumber.java.After;
import io.cucumber.java.Scenario;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import java.io.IOException;
import org.junit.Assert;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import pages.BooksPage;
import utils.Configuracion;
import utils.Evidencia;
import utils.Navegador;

public class BooksSteps {

    WebDriver driver;
    BooksPage booksPage;

    @Given("estoy en Books y el catálogo tiene libros")
    public void abrirCatalogo() {
        driver = Navegador.iniciarNavegador();
        driver.get(Configuracion.obtener("urlBooks"));
        booksPage = new BooksPage(driver);
        try {
            booksPage.esperarCatalogo();
        } catch (TimeoutException e) {
            Assert.fail("El catálogo no mostró libros en 15 segundos.");
        }
    }

    @When("busco {string}")
    public void buscarLibro(String texto) {
        try {
            booksPage.buscar(texto);
        } catch (TimeoutException e) {
            Assert.fail("No se pudo escribir la búsqueda de " + texto);
        }
    }

    @Then("el único libro visible debe ser {string}")
    public void validarLibro(String titulo) {
        try {
            booksPage.esperarLibro(titulo);
        } catch (TimeoutException e) {
            Assert.fail("Se esperaba un único resultado con el título " + titulo);
        }
    }

    @Then("la tabla debe quedar visible y sin libros")
    public void validarTablaVacia() {
        try {
            booksPage.esperarTablaVacia();
        } catch (TimeoutException e) {
            Assert.fail("Se esperaba una tabla visible sin libros.");
        }
    }

    @After("@books")
    public void cerrarNavegador(Scenario escenario) throws IOException {
        Evidencia.guardarYCerrar(driver, escenario);
    }
}
