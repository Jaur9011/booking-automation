package com.compartamos.automation.hooks;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import java.net.MalformedURLException;
import java.net.URL;

public class Hooks {
    public static AndroidDriver driver;

    @Before
    public void setUp() throws MalformedURLException {
        UiAutomator2Options options = new UiAutomator2Options()
                .setPlatformName("Android")
                .setDeviceName("emulator-5554") // El nombre que viste en adb devices
                .setApp("C:\\Documentos\\APK_booking\\Booking.63.8.0.11_APKPure.apk")
                .setAutomationName("UiAutomator2")
                .setAppWaitActivity("*")
                .setNoReset(true);

        driver = new AndroidDriver(new URL("http://127.0.0.1:4723"), options);
    }

    @After
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}