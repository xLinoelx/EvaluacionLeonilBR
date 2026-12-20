package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.WebElement;

import java.time.Duration;

public class LoginSucess {

    WebDriver driver;

    // Elementos del perfil
    By nombreUsuario = By.id("userName-value");
    By botonSalir = By.id("submit");

    // Constructor
    public LoginSucess(WebDriver driver) {
        this.driver = driver;
    }

    // Obtener nombre del usuario
    public String obtenerNombreUsuario() {

        WebDriverWait espera = new WebDriverWait(
            driver, Duration.ofSeconds(10)
        );

        return espera.until(d -> {
            for (WebElement mensaje : d.findElements(By.cssSelector("#output #name"))) {
                if (mensaje.isDisplayed() && !mensaje.getText().isBlank()) {
                    throw new AssertionError("No se pudo iniciar sesión. " + mensaje.getText());
                }
            }

            for (WebElement usuario : d.findElements(nombreUsuario)) {
                if (usuario.isDisplayed() && !usuario.getText().isBlank()) {
                    return usuario.getText();
                }
            }
            return null;
        });
    }

    // Comprobar que el botón de salir esté visible
    public boolean visualizarBotonSalir() {

        return driver.findElements(botonSalir).stream().anyMatch(WebElement::isDisplayed);
    }
}