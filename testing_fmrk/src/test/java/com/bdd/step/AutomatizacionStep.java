package com.bdd.step;

import com.bdd.page.AutomatizacionPage;
import net.thucydides.core.steps.ScenarioSteps;
import net.thucydides.core.annotations.Step;

public class AutomatizacionStep {

    AutomatizacionPage automatizacionPage;

    @Step
    public void abrirNavegador() {
        automatizacionPage.open();
    }

    @Step
    public void buscarProducto(String producto) {
        automatizacionPage.ingresarProducto(producto);
        automatizacionPage.clickBuscar();
    }

    @Step
    public void validarResultados() {
        automatizacionPage.verificarResultados();
    }
}