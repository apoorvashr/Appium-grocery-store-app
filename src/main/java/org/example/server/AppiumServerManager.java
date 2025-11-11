package org.example.server;

import io.appium.java_client.service.local.AppiumDriverLocalService;
import io.appium.java_client.service.local.AppiumServiceBuilder;
import io.appium.java_client.service.local.flags.GeneralServerFlag;
import org.example.utils.ConfigReader;
import org.testng.annotations.*;

import java.io.File;
import java.io.IOException;
import java.net.ServerSocket;

public class AppiumServerManager {

    private static AppiumDriverLocalService service;
    private static boolean serverStartedByCode = false;

    public static boolean isServerRunning(int port) {
        boolean isRunning;

        try (ServerSocket serverSocket = new ServerSocket(port)) {
            isRunning = false;
            serverStartedByCode = true;

        } catch (IOException e) {
            isRunning = true;
            serverStartedByCode = false;

        }
        return isRunning;
    }

    //@BeforeClass(alwaysRun = true)
    @BeforeSuite(alwaysRun = true)
    public static void startServer()  {
        if (!isServerRunning(4723)) {
            System.out.println("Starting the appium server");

            //String appiumMainJSPath = "C:\\Users\\Admin\\AppData\\Roaming\\npm\\node_modules\\appium\\build\\lib\\main.js";

            service = new AppiumServiceBuilder()
                    .usingPort(4723)
                    .withIPAddress(ConfigReader.get("serverUrl"))
                    .withAppiumJS(new File(ConfigReader.get("appiumMainJSPath")))
                    .usingDriverExecutable(new File(ConfigReader.get("nodePath")))
                    .withArgument(GeneralServerFlag.SESSION_OVERRIDE)
                    .withArgument(GeneralServerFlag.LOG_LEVEL, "info")
                    .build();
            System.out.println("Server started Successfully");
            service.start();

        } else {
            System.out.println("Server is already running");
        }
    }

    @AfterSuite(alwaysRun = true)

    public static void stopServer() {

        if ( service!= null&& service.isRunning()) {
            service.stop();
            System.out.println("Appium Server stopped");
        }
    }
}
