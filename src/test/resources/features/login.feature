Feature: Login de Usuario en la navegación

  Background:
    Given el navegador está abierto en la página "https://demo.testfire.net/"
    And el usuario da click en "//a[@id='AccountLink']" para ir al login

  Scenario: Login exitoso
    When el usuario ingresa en "//input[@id='uid']" el "admin" y en "//input[@id='passw']" la "admin"
    And hace click en el botón de login "//*[@value='Login']"
    Then se debería mostrar el campo "//h1" con el mensaje "Hello Admin User"

  Scenario Outline: Login fallido
    When el usuario ingresa en "//input[@id='uid']" el "<usuario>" y en "//input[@id='passw']" la "<contrasenia>"
    And hace click en el botón de login "//*[@value='Login']"
    Then se debería mostrar el campo "//span[@id='LoginFailed']" con el mensaje "<mensaje>"

    Examples:
      | usuario | contrasenia | mensaje      |
      | sirni   | 12342344523 | Login Failed |
      | potato  | 45435345343 | Login Failed |
