package com.compartamos.automation.tests;

import com.compartamos.automation.pages.MainPage;
import com.compartamos.automation.pages.ResultsPage;
import org.testng.annotations.Test;

public class BookingTest extends BaseTest {

    @Test
    public void testFlujoReservaCompleto() {
        MainPage mainPage = new MainPage(driver);
        ResultsPage resultsPage = new ResultsPage(driver);

        // Paso 1: Ejecutar flujo en la página principal
        mainPage.ejecutarFlujoReservaCusco();


        // Paso 2: Validaciones en la página de resultados
        resultsPage.validarResultadosCusco();
        //resultsPage.seleccionarPrimerHotel();
    }
}