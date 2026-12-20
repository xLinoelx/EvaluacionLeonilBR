package utils;

import java.io.InputStream;
import java.io.IOException;
import java.util.Properties;

public class Configuracion {

    static Properties propiedades = new Properties();

    static {
        try (InputStream archivo = Configuracion.class
                .getResourceAsStream("/config.properties")) {

            if (archivo == null) {
                throw new RuntimeException("No se encontró config.properties");
            }

            propiedades.load(archivo);

        } catch (IOException e) {
            throw new RuntimeException("Error al leer la configuración", e);
        }
    }

    public static String obtener(String clave) {
        return propiedades.getProperty(clave);
    }
}