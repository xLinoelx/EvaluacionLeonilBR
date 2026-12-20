# BUG-01 — El registro pide validar un CAPTCHA que no aparece

**Caso afectado:** CP-02 — Login con credenciales correctas  
**Estado del caso:** Bloqueado

## Pasos para reproducirlo

1. Abrir la página de login y hacer clic en **New User**.
2. Completar el nombre, el apellido, el usuario y la contraseña.
3. Revisar si aparece la casilla del CAPTCHA debajo de **Password**.
4. Hacer clic en **Register**.

## Resultado esperado

El formulario debería mostrar el CAPTCHA para poder validarlo y completar el registro.

## Resultado obtenido

Entré **Password** y **Register** quedaba un espacio en blanco. Al hacer clic en **Register**, la página me pidió validar el CAPTCHA, pero no había ninguna casilla para hacerlo. No pude crear el usuario.

## Cómo afectó al CP-02

Para probar el login correcto necesitaba una cuenta registrada. Ejecuté el caso con los datos del usuario que intenté crear y la prueba falló porque no apareció el perfil.

Dejé el caso como bloqueado porque todavía falta comprobar el acceso con una cuenta válida. El problema que pude reproducir ocurrió durante el registro.
