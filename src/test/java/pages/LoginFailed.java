package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginFailed {

    WebDriver driver;

    // Elementos de la página
    By campoUsuario = By.id("userName");
    By campoContrasena = By.id("password");
    By botonLogin = By.id("login");
    By msjError = By.id("name");

    // Constructor
    public LoginFailed(WebDriver driver) {
        this.driver = driver;
    }

    // Ingresar usuario
    public void ingresarUsuario(String usuario) {
        driver.findElement(campoUsuario).sendKeys(usuario);
    }

    // Ingresar contraseña
    public void ingresarContrasena(String contrasena) {
        driver.findElement(campoContrasena).sendKeys(contrasena);
    }

    // Hacer clic en Login
    public void hacerClicLogin() {
        driver.findElement(botonLogin).click();
    }

    // Obtener mensaje de error
    public String obtenerMensajeError() {
        return driver.findElement(msjError).getText();
    }
}