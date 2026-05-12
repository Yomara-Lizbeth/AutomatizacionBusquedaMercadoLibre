package com.bdd.stepdefinitions;

import net.thucydides.core.annotations.Steps;
import com.bdd.step.AutomatizacionStep;
import cucumber.api.java.en.Given;
import cucumber.api.java.en.Then;
import cucumber.api.java.en.When;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import io.github.bonigarcia.wdm.WebDriverManager;

public class MercadoLibreStepDefinitions {

    @Steps
    AutomatizacionStep pasos;

    @Given("^que estoy en la página de Mercado Libre$")
    public void que_estoy_en_la_página_de_Mercado_Libre() {

        WebDriverManager.chromedriver().setup();

        pasos.abrirNavegador();
    }

    @When("^busco el producto \"([^\"]*)\"$")
    public void busco_el_producto(String producto) {
        pasos.buscarProducto(producto);
    }

    @Then("^verifico que aparezcan resultados$")
    public void verifico_que_aparezcan_resultados() {
        pasos.validarResultados();
    }
}