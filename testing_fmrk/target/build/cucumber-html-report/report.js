$(document).ready(function() {var formatter = new CucumberHTML.DOMFormatter($('.cucumber-report'));formatter.uri("src/test/resources/Automatizacion.feature");
formatter.feature({
  "name": "Búsqueda en Mercado Libre",
  "description": "",
  "keyword": "Feature",
  "tags": [
    {
      "name": "@MercadoLibre"
    }
  ]
});
formatter.scenario({
  "name": "Buscar un iPhone",
  "description": "",
  "keyword": "Scenario",
  "tags": [
    {
      "name": "@MercadoLibre"
    }
  ]
});
formatter.step({
  "name": "que estoy en la página de Mercado Libre",
  "keyword": "Given "
});
formatter.match({
  "location": "MercadoLibreStepDefinitions.que_estoy_en_la_página_de_Mercado_Libre()"
});
formatter.result({
  "status": "passed"
});
formatter.step({
  "name": "busco el producto \"iPhone 15\"",
  "keyword": "When "
});
formatter.match({
  "location": "MercadoLibreStepDefinitions.busco_el_producto(String)"
});
formatter.result({
  "status": "passed"
});
formatter.step({
  "name": "verifico que aparezcan resultados",
  "keyword": "Then "
});
formatter.match({
  "location": "MercadoLibreStepDefinitions.verifico_que_aparezcan_resultados()"
});
formatter.result({
  "status": "passed"
});
});