package com.compartamos.automation.pages;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class MainPage {
    private AndroidDriver driver;
    private WebDriverWait wait;

    // --- LOCALIZADORES ---
    private By btnCerrar = AppiumBy.xpath("//android.widget.TextView[@text='Not now']"); ////android.widget.Button[@content-desc='Navigate up'] or
    private By btnCross = AppiumBy.xpath("//*[@resource-id='CROSS']");
    private By boxDestino = AppiumBy.accessibilityId("Enter your destination");

    private By editDestino = AppiumBy.id("com.booking:id/facet_with_bui_free_search_booking_header_toolbar_content");
    private By seleccionCusco = AppiumBy.xpath("//android.widget.TextView[contains(@text, 'Cusco')]");
    private By boxFechas = AppiumBy.xpath("//android.view.View[contains(@content-desc, 'Staying from')]");
    private By boxOcupantes = AppiumBy.xpath("//android.view.View[contains(@content-desc, 'room')]");
    private By btnSearch = AppiumBy.id("com.booking:id/facet_search_box_cta");

    public MainPage(AndroidDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    // --- MÉTODOS DE ACCIÓN ---


    public void clicEnBuscar() {
        // 1. Esperar un momento
        try { Thread.sleep(1000); } catch (InterruptedException e) { e.printStackTrace(); }

        // 2. Intentar buscar el botón por ID, y si falla, buscarlo por su texto o descripción
        try {
            wait.until(ExpectedConditions.elementToBeClickable(btnSearch)).click();
        } catch (Exception e) {
            // Selector alternativo por texto (funciona en casi todas las versiones)
            By btnSearchAlternativo = AppiumBy.androidUIAutomator("new UiSelector().textContains(\"Search\")");
            wait.until(ExpectedConditions.elementToBeClickable(btnSearchAlternativo)).click();
        }
    }

    public void prepararPantallaPrincipal() {


        try {
            //esperar
            WebDriverWait shortWait = new WebDriverWait(driver, Duration.ofSeconds(10));
            //boton NOT NOW
            shortWait.until(ExpectedConditions.elementToBeClickable(btnCerrar)).click();
            System.out.println("Éxito: Pantalla cerrada con botón X.");

        } catch (Exception e) {
            System.out.println("No se encontró botón X, intentando botón 'Atrás' de Android...");
            try {
                driver.navigate().back(); // Esto cierra el 90% de los popups en Android
            } catch (Exception ex) {
                System.out.println("No se pudo ejecutar el comando Atrás.");
            }
        }

    }


    public void prepararPantallaPrincipal2() {
        //esperar
        WebDriverWait shortWait = new WebDriverWait(driver, Duration.ofSeconds(10));

        try {
            //esperar
            WebDriverWait shortWait2 = new WebDriverWait(driver, Duration.ofSeconds(10));
            // Intento 1: Buscar la X por localizador
            shortWait2.until(ExpectedConditions.elementToBeClickable(btnCross)).click();
            System.out.println("Éxito: Pantalla de logueo cerrada con botón X.");

        } catch (Exception e) {
            System.out.println("No se encontró botón X, intentando botón 'Atrás' de Android...");
            try {
                driver.navigate().back(); // Esto cierra el 90% de los popups en Android
            } catch (Exception ex) {
                System.out.println("No se pudo ejecutar el comando Atrás.");
            }
        }

    }

    public void buscarDestino(String ciudad) {
        // 1. Clic en el cuadro principal
        wait.until(ExpectedConditions.elementToBeClickable(boxDestino)).click();

        // 2. Localizador del cuadro
        By editDestino = AppiumBy.id("com.booking:id/facet_with_bui_free_search_booking_header_toolbar_content");

        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(editDestino)).sendKeys(ciudad);
        } catch (Exception e) {
            // Si el ID anterior no existe, intentamos escribir directamente en el elemento activo
            driver.switchTo().activeElement().sendKeys(ciudad);
        }

        // 3. NUEVO: Clic en el primer resultado sugerido
        By primerResultado = AppiumBy.xpath("(//android.widget.TextView[@text='" + ciudad + "'])[1]");

        try {
            wait.until(ExpectedConditions.elementToBeClickable(primerResultado)).click();
        } catch (Exception e) {
            By listaSugerencias = AppiumBy.xpath("//android.widget.RecyclerView/android.view.ViewGroup[1]");
            wait.until(ExpectedConditions.elementToBeClickable(listaSugerencias)).click();
        }
    }

    public void seleccionarFechas(String fechaInicio, String fechaFin) {
        // el calendario se abre solo tras elegir destino, si no, hacemos clic
        try {
            wait.until(ExpectedConditions.elementToBeClickable(boxFechas)).click();
        } catch (Exception e) { }

        wait.until(ExpectedConditions.elementToBeClickable(AppiumBy.accessibilityId(fechaInicio))).click();
        wait.until(ExpectedConditions.elementToBeClickable(AppiumBy.accessibilityId(fechaFin))).click();
        driver.findElement(AppiumBy.id("com.booking:id/facet_date_picker_confirm")).click();
    }

    public void configurarOcupantes(int edadNino) {
        wait.until(ExpectedConditions.elementToBeClickable(boxOcupantes)).click();

        //"Increase Children en el +
        By Unomas = AppiumBy.xpath("//android.view.View[contains(@content-desc, 'Increase Children')]");
        driver.findElement(Unomas).click();

        // Agrega un rango de edad
        By SeleccinarEdad = AppiumBy.xpath("//android.widget.TextView[@text='Select age']");
        wait.until(ExpectedConditions.elementToBeClickable(SeleccinarEdad)).click();

        // Seleccionar la edad (usando el parámetro edadNino)
        String uiAutomatorText = "new UiScrollable(new UiSelector().scrollable(true)).scrollIntoView("
                + "new UiSelector().textContains(\"" + edadNino + "\"));";

        // Ejecutamos el scroll y clic en el número (ej. "5")
        driver.findElement(AppiumBy.androidUIAutomator(uiAutomatorText)).click();

        // Botón OK
        driver.findElement(AppiumBy.id("android:id/button1")).click();

        // Botón Aplicar
        driver.findElement(AppiumBy.xpath("//android.widget.TextView[@text='Apply']")).click();
    }

    /**
     * MÉTODO INTEGRAL: Ejecuta todo el flujo del Desafío II
     */
    public void ejecutarFlujoReservaCusco() {
        prepararPantallaPrincipal();
        prepararPantallaPrincipal2();
        buscarDestino("Cusco");
        // Ajustado a tus fechas deseadas
        seleccionarFechas("Friday, March 20, 2026", "Monday, March 30, 2026, Your Check-out Date");
        configurarOcupantes(5);

        // Clic final en buscar
        //driver.findElement(AppiumBy.xpath("//android.widget.TextView[@text='Search']")).click();
        wait.until(ExpectedConditions.elementToBeClickable(btnSearch)).click();
    }
}