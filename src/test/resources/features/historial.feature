Feature: Login usuario en la aplicacion

  Background:
    Given el navegador esta abierto en la pagina "https://demo.testfire.net/"
    And el usuario realiza click en "//a[@id='AccountLink']" para dirigirse a la pagina del login

  Scenario: Login exitoso
    When el usuario ingresa en "//input[@id='uid']" el "admin" y en "//input[@id='passw']" la "admin"
    And Hace click en el boton de login "//input[@value='Login']"
    Then Se deberia mostrar el campo "//h1" con el mensaje "Hello Admin User"

  Scenario: Prueba de sumario
    When el usuario ingresa en "//input[@id='uid']" el "admin" y en "//input[@id='passw']" la "admin"
    And Hace click en el boton de login "//input[@value='Login']"
    And hace click en el boton de Go "//input[@id='btnGetAccount']"
    And Cambia el coporate a "//option[@value='800001']"
    Then Da click en "//input[@id='btnGetAccount']"

  Scenario: Ver transacciones recientes
    When el usuario ingresa en "//input[@id='uid']" el "admin" y en "//input[@id='passw']" la "admin"
    And Hace click en el boton de login "//input[@value='Login']"
    And hace click en el boton de ver transacciones recientes "//a[@id='MenuHyperLink2']"
    And hace click en campo "//input[@id='endDate']" e ingresa "2025-03-29"
    Then Hace click en el boton de "//input[@value='Submit']"



  Scenario Outline: Login fallido
    When el usuario ingresa en "//input[@id='uid']" el "<usuario>" y en "//input[@id='passw']" la "<contrasena>"
    And Hace click en el boton de login "//input[@value='Login']"
    Then Se deberia mostrar el campo "//span[@id='_ctl0__ctl0_Content_Main_message']" con el mensaje "<mensaje>"
    Examples:
      | usuario | contrasena | mensaje      |
      | jose    | 123123     | Login Failed |
      | canquiz | canquiz123 | Login Failed |
