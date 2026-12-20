Feature: Inicio de sesión

  Scenario: Login con credenciales incorrectas
    Given estoy en la página de login
    When ingreso un usuario y una contraseña incorrectos
    And hago clic en el botón Login
    Then debo visualizar el mensaje de error "Invalid username or password!"

  Scenario: Login con credenciales correctas
    Given estoy en la página de login
    When ingreso un usuario y una contraseña correctos
    And hago clic en el botón Login
    Then debo visualizar el nombre de usuario en el perfil
