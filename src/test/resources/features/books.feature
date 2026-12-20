@books
Feature: Búsqueda de libros

  Scenario: Buscar un libro existente
    Given estoy en Books y el catálogo tiene libros
    When busco "Speaking Javascript"
    Then el único libro visible debe ser "Speaking JavaScript"

  Scenario: Buscar un libro inexistente
    Given estoy en Books y el catálogo tiene libros
    When busco "Testing Fundamentals"
    Then la tabla debe quedar visible y sin libros
