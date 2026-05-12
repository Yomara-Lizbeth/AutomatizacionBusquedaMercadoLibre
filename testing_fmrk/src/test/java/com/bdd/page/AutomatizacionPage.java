package com.bdd.page;

import cucumber.api.java.bs.A;
import net.serenitybdd.core.pages.WebElementFacade;
import net.thucydides.core.annotations.DefaultUrl;
import net.thucydides.core.pages.PageObject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;

@DefaultUrl("https://www.mercadolibre.com.pe/")
public class AutomatizacionPage extends PageObject {

    @FindBy(id = "cb1-edit")
    private WebElementFacade inputBusqueda;

    @FindBy(className = "nav-search-btn")
    private WebElementFacade btnBuscar;

    @FindBy(className = "ui-search-results")
    private WebElementFacade contenedorResultados;

    public void ingresarProducto(String producto) {
        inputBusqueda.type(producto);
    }

    public void clickBuscar() {
        btnBuscar.click();
    }

    public void verificarResultados() {
        contenedorResultados.shouldBeVisible();
    }
}