package pages;

import java.time.Duration;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class BooksPage {

    WebDriver driver;
    WebDriverWait espera;

    By buscador = By.id("searchBox");
    By titulos = By.cssSelector(".books-wrapper tbody [id^='see-book-'] a");
    By filas = By.cssSelector(".books-wrapper tbody tr");
    By encabezado = By.cssSelector(".books-wrapper table thead");

    public BooksPage(WebDriver driver) {
        this.driver = driver;
        espera = new WebDriverWait(driver, Duration.ofSeconds(15));
        espera.ignoring(StaleElementReferenceException.class);
    }

    public void esperarCatalogo() {
        // Primero comprobamos que haya libros para evitar un falso resultado vacío.
        espera.until(ExpectedConditions.visibilityOfElementLocated(titulos));
    }

    public void buscar(String texto) {
        WebElement campo = espera.until(ExpectedConditions.elementToBeClickable(buscador));
        campo.clear();
        campo.sendKeys(texto);
        espera.until(ExpectedConditions.attributeToBe(buscador, "value", texto));
    }

    public void esperarLibro(String titulo) {
        espera.until(d -> {
            List<WebElement> libros = d.findElements(titulos);
            return libros.size() == 1 && libros.get(0).getText().equals(titulo);
        });
    }

    public void esperarTablaVacia() {
        espera.until(d -> d.findElement(encabezado).isDisplayed()
                && d.findElements(filas).isEmpty());
    }
}
