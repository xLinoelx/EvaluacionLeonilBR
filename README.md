# Pruebas de login y búsqueda de libros

Automaticé dos casos de login y dos de búsqueda de libros con Java, Selenium, Cucumber y JUnit.

Video de la ejecución: https://drive.google.com/file/d/1RXhy4qHasiLFPMgkvk8EBu7EyF0betfz/view?usp=sharing

## Casos de prueba

- CP-01 — Login con credenciales incorrectas
- CP-02 — Login con credenciales correctas
- CP-03 — Buscar un libro existente
- CP-04 — Buscar un libro inexistente

## Cómo ejecutar las pruebas

Necesitas JDK 17 o superior, Maven, Google Chrome y conexión a internet.

Para correr los cuatro casos, abre la terminal en la carpeta donde está el archivo `pom.xml` y ejecuta este comando.

```bash
mvn clean test
```

Si solo quieres probar la búsqueda de libros, usa este otro.

```bash
mvn test -Dcucumber.filter.tags="@books"
```

## Qué pasó con el login correcto

Cuando intenté crear el usuario, la página me pedía validar el CAPTCHA, pero la casilla no aparecía. Por eso no pude terminar el registro.

No preparé un documento de factibilidad para el registro de usuarios. Documenté lo que encontré en el [reporte del bug](BUG-CP-02-LOGIN-CORRECTO.md), donde expliqué cómo reproducir el problema y por qué quedó bloqueado el CP-02.

Si ya tienes una cuenta de prueba, coloca sus datos en `usuarioCorrecto` y `contrasenaCorrecta` dentro de `src/test/resources/config.properties` antes de ejecutar las pruebas.

## Reporte y capturas

Puedes abrir `target/reporte.html` en el navegador y ver las capturas en `target/capturas/`. Si quieres guardarlas, cópialas fuera de `target` antes de volver a ejecutar `mvn clean test`.
