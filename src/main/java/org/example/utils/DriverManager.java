package org.example.utils;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import org.example.server.AppiumServerManager;
import org.testng.annotations.AfterClass;
import org.testng.annotations.Test;

import java.net.URL;

import static org.example.server.AppiumServerManager.startServer;

public class DriverManager {

    protected AndroidDriver driver;


    @Test()
    public void setup() throws Exception {
        if (driver==null) {
            //start the server
           AppiumServerManager.startServer();
        }

        UiAutomator2Options options = new UiAutomator2Options();
        options.setDeviceName(ConfigReader.get("deviceName"));
        options.setApp(ConfigReader.get("app"));
        options.setPlatformName(ConfigReader.get("platformName"));
        options.setAutomationName(ConfigReader.get("automationName"));
        options.setPlatformVersion(ConfigReader.get("platformVersion"));

        driver = new AndroidDriver(new URL(ConfigReader.get("url")),options);
    }


    @AfterClass (alwaysRun = true)
    public void tearDown() {
        /*if (driver!=null) {
            driver.quit();
            System.out.println("Driver stopped");
        }*/
        AppiumServerManager.stopServer();
    }
}





  /*options.setDeviceName("ZD2222ZKCX");
        options.setApp("C:\\Users\\Admin\\Downloads\\General-Store.apk");
        options.setAutomationName("UIAutomator2");
        options.setPlatformName("Android");*/

// System.out.println("Android Driver installed");
