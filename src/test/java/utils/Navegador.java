package utils;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class Navegador {

    public static WebDriver iniciarNavegador() {

        String navegador = System.getProperty(
            "navegador", Configuracion.obtener("navegador")
        );

        WebDriver driver;

        if (navegador.equalsIgnoreCase("firefox")) {
            driver = new FirefoxDriver();
        } else {
            driver = new ChromeDriver();
        }

        driver.manage().window().maximize();

        return driver;
    }
}