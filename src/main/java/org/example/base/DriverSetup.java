package org.example.base;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import io.appium.java_client.service.local.AppiumDriverLocalService;
import io.appium.java_client.service.local.AppiumServiceBuilder;

import java.io.File;
import java.net.URI;

public class DriverSetup {
    public static AndroidDriver setUpDriver() {
        //To start the server form the code with path of the main.js file which is responsible of running the appium server
        AppiumDriverLocalService service = new AppiumServiceBuilder().withAppiumJS(new File("/Users/santiagovelez/.nvm/versions/node/v24.0.0/lib/node_modules/appium/build/lib/main.js")).withIPAddress("0.0.0.0").usingPort(4723).build();
        service.start();
        //set the driver options (only 2 are required for android, device name and App location
        UiAutomator2Options options = new UiAutomator2Options();
        options.setDeviceName("Pixel3aEmulator");
        options.setApp("/Users/santiagovelez/Documents/appium course/appium-test-automation-mobile-framework/src/test/java/resources/ApiDemos-debug.apk");
        //create the driver with the url where appium server is running and the options
        AndroidDriver driver;
        try {
            driver = new AndroidDriver(new URI("http://127.0.0.1:4723").toURL(), options);
        } catch (Exception e) {
            throw new RuntimeException(e.getMessage());
        }
        return driver;
    }
}
