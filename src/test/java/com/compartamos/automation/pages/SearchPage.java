package com.compartamos.automation.pages;

import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class SearchPage {
    private AndroidDriver driver;
    private WebDriverWait wait;

    // Localizadores (Usa Appium Inspector para confirmarlos)
    private By btnCerrarLogin = By.xpath("//android.widget.ImageButton[@content-desc='Navigate up']");
    private By txtDestino = By.id("com.booking:id/facet_search_box_accommodation_destination");
    private By inputDestino = By.id("com.booking:id/facet_with_bui_free_search_booking_header_toolbar_content");

    public SearchPage(AndroidDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    public void omitirLogin() {
        wait.until(ExpectedConditions.elementToBeClickable(btnCerrarLogin)).click();
    }

    public void ingresarDestino(String ciudad) {
        driver.findElement(txtDestino).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(inputDestino)).sendKeys(ciudad);
    }
}