package utils;

import io.cucumber.java.Scenario;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;

import org.openqa.selenium.WebDriver;

public class Evidencia {

    public static void guardarYCerrar(WebDriver driver, Scenario escenario) throws IOException {
        if (driver != null) {

            try {
                // Tomar captura de pantalla
                byte[] captura = ((TakesScreenshot) driver)
                    .getScreenshotAs(OutputType.BYTES);

                // Agregar captura al reporte de Cucumber
                escenario.attach(captura, "image/png", "Evidencia");

                // Crear carpeta de capturas
                File carpeta = new File("target/capturas");
                carpeta.mkdirs();

                // Nombre de la captura
                String nombre = escenario.getName().replace(" ", "_");

                // Guardar la captura
                Files.write(
                    new File(carpeta, nombre + ".png").toPath(),
                    captura
                );

            } finally {
                driver.quit();
            }
        }
    }
}
