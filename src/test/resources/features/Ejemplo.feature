Feature: Ejemplo
  Scenario: Escenario 1
    Given Se navega a la pagina "https://www.google.com/"
    When Se obtiene la url con el driver
    Then Se verifica que la url obtenida es igual a la url a la que se navego