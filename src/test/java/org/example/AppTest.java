package org.example;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.example.base.DriverSetup;
import org.testng.annotations.Test;

/**
 * Unit test for simple App.
 */
public class AppTest {
    private AndroidDriver driver = DriverSetup.setUpDriver();
    @Test
    public void test() {
        driver.findElement(AppiumBy.xpath("qwef")).click();
    }
}
