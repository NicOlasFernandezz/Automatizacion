Feature: Realizar transferencia entre cuentas

  Background:
    Given al navegar hasta la url "https://demo.testfire.net/"
    When hacemos click en el link "//a[@id='AccountLink']"
    And coloca en el campo usuario "//input[@id='uid']" el texto "admin"
    And coloca en el campo password "//input[@id='passw']" el texto "admin"
    And hacer click sobre el botón Login "//*[@id='login']/table/tbody/tr[3]/td[2]/input"

  Scenario: Realizar transferencia sin seleccionar la cuenta
    When hacer click en el link Transfer Funds "//*[@id='MenuHyperLink3']"
    And hacer click en el botón Transfer Money "//*[@id='transfer']"
    Then presenta el mensaje de alerta "From Account and To Account fields cannot be the same."

  Scenario Outline: Realizar transferencia con distintos montos
    When hacer click en el link Transfer Funds "//*[@id='MenuHyperLink3']"
    And indicar la cuenta de cargo en From Account "//*[@id='fromAccount']" en "<cuenta_origen>"
    And indicar cuenta beneficiaria en To Account "//*[@id='toAccount']" en "<cuenta_destino>"
    And indicar monto a transferir en Amount To "//input[@id='transferAmount']" en "<monto>"
    And hacer click en el botón Transfer Money "//*[@id='transfer']"
    Then el mensaje de resultados "//*[@id='_ctl0__ctl0_Content_Main_postResp']/span" debe contener "<mensaje>"

    Examples:
      | cuenta_origen        | cuenta_destino       | monto  | mensaje                |
      | 800000 Corporate     | 800001 Checking      | 10000    | Transfer Complete!     |
      | 800000 Corporate     | 800001 Checking      | -30    | Invalid transfer amount |
      | 800000 Corporate     | 800001 Checking      | 0      | Invalid transfer amount |
      | 800000 Corporate     | 800001 Checking      | abc    | Invalid transfer amount |