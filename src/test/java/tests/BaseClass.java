package tests;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.testng.annotations.*;

import java.lang.reflect.Method;
import java.net.URL;
import java.time.Duration;


import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.testng.annotations.*;

import java.net.URL;
import java.time.Duration;



public class BaseClass extends ExtentReportsDemo {

    private static final ThreadLocal<AndroidDriver> driver = new ThreadLocal<>();

    public static AndroidDriver getDriver() {
        return driver.get();
    }

    @Parameters({"udid", "systemPort"})
    @BeforeMethod
    public void setup(String udid, String systemPort, Method method) throws Exception {
           test.set(extent.createTest(method.getName()));
        DesiredCapabilities caps = new DesiredCapabilities();
        caps.setCapability("platformName", "Android");
        caps.setCapability("appium:automationName", "UiAutomator2");
        caps.setCapability("appium:deviceName", "Emulator");
        caps.setCapability("appium:udid", udid);
        caps.setCapability("appium:systemPort", Integer.parseInt(systemPort));
        caps.setCapability("appium:newCommandTimeout", 60);
        caps.setCapability("appium:app", "C:\\Users\\Sachin yadav\\Downloads\\ApiDemos-debug.apk");
       // caps.setCapability("appium:browserName","chrome");

//using UiAutomator2Options Class
       // UiAutomator2Options op=new UiAutomator2Options()
      //          .setAutoGrantPermissions(true)
//                .setPlatformName("Android")
//                .setUdid("")
        // Stability settings for UiAutomator2
//        caps.setCapability("appium:uiautomator2ServerLaunchTimeout", 60000);
//        caps.setCapability("appium:uiautomator2ServerInstallTimeout", 60000);
//        caps.setCapability("appium:adbExecTimeout", 60000);
//        caps.setCapability("appium:disableWindowAnimation", true);
//        caps.setCapability("appium:autoGrantPermissions", true);
          URL url=new URL("http://127.0.0.1:4723/");
          driver.set(new AndroidDriver(url,caps));
      //  AppiumDriver driver = new AppiumDriver(new URL("http://127.0.0.1:" + appiumPort + "/"), caps);
        getDriver().manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    }

    @AfterMethod(alwaysRun = true)
    public void teardown() {
        if (getDriver() != null) {
            getDriver().quit();
            driver.remove();
        }
    }
}

