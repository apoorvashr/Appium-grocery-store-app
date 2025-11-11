package org.example.utils;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import org.example.server.AppiumServerManager;
import org.testng.ITestResult;
import org.testng.annotations.*;

import java.lang.reflect.Method;
import java.net.MalformedURLException;
import java.net.URL;

public class DriverManager {

    protected AndroidDriver driver;

    @BeforeClass
    public void setup() throws Exception {

        if (driver==null) {
            //start the server
            AppiumServerManager.startServer();
        }

        UiAutomator2Options options = new UiAutomator2Options();
        options.setDeviceName("ZD2222ZKCX");
        options.setApp("C:\\Users\\Admin\\Downloads\\General-Store.apk");
        options.setAutomationName("UIAutomator2");
        options.setPlatformName("Android");

        driver = new AndroidDriver(new URL("http://127.0.0.1:4723"),options);
        System.out.println("Android Driver installed");
    }

    @BeforeMethod
    public void startTest(Method method) throws MalformedURLException {

    }

    @AfterMethod
    public void endTest(ITestResult result) {

    }

    @AfterClass
    public void tearDown() {
        if (driver!=null) {
            driver.quit();
            System.out.println("Driver stopped");
        }
        AppiumServerManager.stopServer();
    }
}
