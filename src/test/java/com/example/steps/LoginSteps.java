package com.example.steps;

import io.cucumber.java.en.*;
import org.openqa.selenium.By;
import static com.example.steps.Hooks.driver;

public class LoginSteps {

    @Given("el navegador está abierto en la página {string}")
    public void el_navegador_esta_abierto_en_la_pagina(String url) throws InterruptedException {
        driver.get(url);
        Thread.sleep(2000);
    }

    @Given("el usuario da click en {string} para ir al login")
    public void el_usuario_da_click_en_para_ir_al_login(String xpath) throws InterruptedException {
        driver.findElement(By.xpath(xpath)).click();
        Thread.sleep(1000);
    }

    @When("el usuario ingresa en {string} el {string} y en {string} la {string}")
    public void el_usuario_ingresa_en_el_y_en_la(String xpathUsuario, String usuario, String xpathPass, String contrasenia) throws InterruptedException {
        driver.findElement(By.xpath(xpathUsuario)).clear();
        driver.findElement(By.xpath(xpathUsuario)).sendKeys(usuario);
        driver.findElement(By.xpath(xpathPass)).clear();
        driver.findElement(By.xpath(xpathPass)).sendKeys(contrasenia);
        Thread.sleep(1000);
    }

    @And("hace click en el botón de login {string}")
    public void hace_click_en_el_boton_de_login(String xpath) throws InterruptedException {
        driver.findElement(By.xpath(xpath)).click();
        Thread.sleep(2000);
    }

    @Then("se debería mostrar el campo {string} con el mensaje {string}")
    public void se_deberia_mostrar_el_campo_con_el_mensaje(String xpath, String message) {
        String text = driver.findElement(By.xpath(xpath)).getText().trim();
        if (text.contains(message)) {
            System.out.println(" Login exitoso: " + text);
        } else {
            throw new RuntimeException(" El mensaje esperado no se encontró.");
        }
    }
}
