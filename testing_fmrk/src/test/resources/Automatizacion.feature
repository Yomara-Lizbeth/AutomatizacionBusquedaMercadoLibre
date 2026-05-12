  @MercadoLibre
  Feature: Búsqueda en Mercado Libre

    Scenario: Buscar un iPhone
      Given que estoy en la página de Mercado Libre
      When busco el producto "iPhone 15"
      Then verifico que aparezcan resultados