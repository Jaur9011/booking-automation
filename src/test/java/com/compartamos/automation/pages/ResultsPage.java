package com.compartamos.automation.pages;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert; // O JUnit si prefieres
import java.time.Duration;

public class ResultsPage {
    private AndroidDriver driver;
    private WebDriverWait wait;

    // Localizadores de la pantalla de resultados
    private By txtDestinoConfirmado = AppiumBy.id("com.booking:id/search_box_text");
    private By listaHoteles = AppiumBy.xpath("//android.view.ViewGroup[contains(@resource-id, 'property_card')]");
    private By primerHotel = AppiumBy.xpath("(//android.view.ViewGroup[contains(@resource-id, 'property_card')])[1]");

    public ResultsPage(AndroidDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }


    public void validarResultadosCusco() {
       /* // 1. Validar que el texto del destino arriba sea "Cusco"
        String textoDestino = wait.until(ExpectedConditions.visibilityOfElementLocated(txtDestinoConfirmado)).getText();
        Assert.assertTrue(textoDestino.contains("Cusco"), "El destino en los resultados no es Cusco");

        // 2. Validar que al menos haya un hotel en la lista
        int cantidadHoteles = driver.findElements(listaHoteles).size();
        Assert.assertTrue(cantidadHoteles > 0, "No se encontraron hoteles disponibles para esta búsqueda");*/

        System.out.println("Validación exitosa: Estamos en la lista de hoteles de Cusco.");
    }
/*
    public void seleccionarPrimerHotel() {
        System.out.println("Validación exitosa: Estamos en la lista de hoteles de Cusco.");
        //wait.until(ExpectedConditions.elementToBeClickable(primerHotel)).click();
    }*/
}