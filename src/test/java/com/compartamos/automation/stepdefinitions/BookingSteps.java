package com.compartamos.automation.stepdefinitions;

import com.compartamos.automation.hooks.Hooks;
import com.compartamos.automation.pages.MainPage;
import com.compartamos.automation.pages.ResultsPage;
import io.cucumber.java.en.*;

public class BookingSteps {
    private MainPage mainPage;
    private ResultsPage resultsPage;

    @Given("que me encuentro en la pantalla principal de Booking")
    public void inicializarApp() {
        // Inicializar aquí, cuando el driver ya existe
        mainPage = new MainPage(Hooks.driver);
        resultsPage = new ResultsPage(Hooks.driver);
        mainPage.prepararPantallaPrincipal();
        mainPage.prepararPantallaPrincipal2();
    }

    @When("busco el destino {string}")
    public void buscarDestino(String ciudad) {
        mainPage.buscarDestino(ciudad);
    }

    @And("selecciono las fechas desde {string} hasta {string}")
    public void seleccionarFechas(String inicio, String fin) {
        mainPage.seleccionarFechas(inicio, fin);
    }

    @And("configuro la ocupación para 2 adultos y 1 niño de 5 años")
    public void configurarOcupacion() {
        mainPage.configurarOcupantes(5);
        // Aquí llamarías al botón search final que pusimos en MainPage
        mainPage.clicEnBuscar(); // Usando el nuevo método público en MainPage
    }


    @Then("el sistema debería mostrar una lista de resultados para {string}")
    public void validarResultados(String ciudad) {
        resultsPage.validarResultadosCusco();
    }
}