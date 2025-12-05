package com.example.steps;

import Utilidades.Utility;
import io.cucumber.java.en.*;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import org.junit.jupiter.api.Assertions;

import java.io.IOException;

import static com.example.steps.Hooks.driver;

public class TransferenciaSteps {


    @Given("al navegar hasta la url {string}")
    public void al_navegar_hasta_la_url(String url) throws InterruptedException, IOException {
        driver.get(url);
        Thread.sleep(1000);
        String obj = "acceder";
        Utility.captureScreenShot(driver, "./Screenshots/" + obj + Utility.GetTimeStampValue() + ".png");
    }

    @When("hacemos click en el link {string}")
    public void hacemos_click_en_el_link(String enlace) throws InterruptedException {
        driver.findElement(By.xpath(enlace)).click();
        Thread.sleep(500);
    }

    @When("coloca en el campo usuario {string} el texto {string}")
    public void coloca_en_el_campo_usuario_el_texto(String usuarioXpath, String usuario) throws InterruptedException {
        driver.findElement(By.xpath(usuarioXpath)).clear();
        driver.findElement(By.xpath(usuarioXpath)).sendKeys(usuario);
        Thread.sleep(500);

        Utility.captureScreenShot(driver, "./Screenshots/" + obj + Utility.GetTimeStampValue() + ".png");
    }

    @When("coloca en el campo password {string} el texto {string}")
    public void coloca_en_el_campo_password_el_texto(String passwordXpath, String password) throws InterruptedException {
        driver.findElement(By.xpath(passwordXpath)).clear();
        driver.findElement(By.xpath(passwordXpath)).sendKeys(password);
        Thread.sleep(500);
    }

    @When("hacer click sobre el botón Login {string}")
    public void hacer_click_sobre_el_boton_login(String botonXpath) throws InterruptedException {
        driver.findElement(By.xpath(botonXpath)).click();
        Thread.sleep(1000);
    }



    @When("hacer click en el link Transfer Funds {string}")
    public void hacer_click_en_el_link_transfer_funds(String linkXpath) throws InterruptedException {
        driver.findElement(By.xpath(linkXpath)).click();
        Thread.sleep(1000);
    }

    @When("hacer click en el botón Transfer Money {string}")
    public void hacer_click_en_el_boton_transfer_money(String botonXpath) throws InterruptedException {
        driver.findElement(By.xpath(botonXpath)).click();
        Thread.sleep(1000);
    }


    @When("indicar la cuenta de cargo en From Account {string} en {string}")
    public void indicar_la_cuenta_de_cargo_en_from_account_en(String xpath, String cuentaOrigen) throws InterruptedException {
        Select selectFrom = new Select(driver.findElement(By.xpath(xpath)));
        selectFrom.selectByVisibleText(cuentaOrigen);
        Thread.sleep(500);
    }

    @When("indicar cuenta beneficiaria en To Account {string} en {string}")
    public void indicar_cuenta_beneficiaria_en_to_account_en(String xpath, String cuentaDestino) throws InterruptedException {
        Select selectTo = new Select(driver.findElement(By.xpath(xpath)));
        selectTo.selectByVisibleText(cuentaDestino);
        Thread.sleep(500);
    }

    @When("indicar monto a transferir en Amount To {string} en {string}")
    public void indicar_monto_a_transferir_en_amount_to_en(String xpath, String monto) throws InterruptedException {
        driver.findElement(By.xpath(xpath)).clear();
        driver.findElement(By.xpath(xpath)).sendKeys(monto);
        Thread.sleep(500);
        String obj = "Monto";
        Utility.captureScreenShot(driver, "./Screenshots/" + obj + Utility.GetTimeStampValue() + ".png");
    }



    @Then("presenta el mensaje de alerta {string}")
    public void presenta_el_mensaje_de_alerta(String textoEsperado) throws InterruptedException {
        Thread.sleep(1000); // Pausa para asegurar que la alerta es visible
        String mensajeActual = driver.switchTo().alert().getText();

        // Lógica simple de verificación
        if (mensajeActual.equals(textoEsperado)) {
            System.out.println("Escenario (Alerta) pasa. Mensaje de alerta: " + mensajeActual);
        } else {
            // Lanza una excepción si el texto no coincide
            throw new RuntimeException("El mensaje de alerta no coincide. Esperado: '" + textoEsperado +
                    "' pero se encontró: '" + mensajeActual + "'");
        }

        // Acepta la alerta (cierra el pop-up)
        driver.switchTo().alert().accept();
    }

    @Then("el mensaje de resultados {string} debe contener {string}")
    public void el_mensaje_de_resultados_debe_contener(String xpath, String mensajeEsperado) throws InterruptedException {
        Thread.sleep(1000);
        WebElement elementoMensaje = driver.findElement(By.xpath(xpath));
        String mensajeActual = elementoMensaje.getText().trim();


        Assertions.assertTrue(mensajeActual.contains(mensajeEsperado),
                "La aserción de resultados falló. Esperado que contenga: '" + mensajeEsperado +
                        "', pero se encontró: '" + mensajeActual + "'");

        System.out.println("Escenario (Resultado) pasa. Mensaje de resultado: " + mensajeActual);
    }
}
