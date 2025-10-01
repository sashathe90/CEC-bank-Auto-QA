package testSetup.appiumSetup;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.InteractsWithApps;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import io.appium.java_client.ios.options.XCUITestOptions;
import io.appium.java_client.remote.AutomationName;
import testSetup.Base;

import java.io.File;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.concurrent.TimeUnit;

public class AppiumDriverSetup extends Base {

    //THIS IS APPIUM SETUP CLASS, IT IS USED FOR DECLARING CAPABILITIES FOR BOTH IOS AND ANDROID

    public static int implicitWait = Integer.parseInt(DataSource.getImplicitWait());
    public static int timeout = Integer.parseInt(DataSource.getTimeout());
    public static double idleTimeout = 100;

    public static void androidSetup() throws MalformedURLException {

        UiAutomator2Options cap = new UiAutomator2Options();

        cap.setAutomationName(AutomationName.ANDROID_UIAUTOMATOR2);
        cap.setPlatformName("Android");

        cap.setCapability("udid", DataSource.getUDID());
        cap.setCapability("platformVersion", DataSource.getOSVersion());
        cap.setCapability("autoGrantPermissions", true);
        cap.setCapability("unicodeKeyboard", true);
        cap.setCapability("resetKeyboard", true);
        cap.setCapability("noReset", true);
        cap.setCapability("fullReset", false);
        cap.setCapability("appWaitPackage", mobProp.getProperty("package"));
        cap.setCapability("appWaitActivity", mobProp.getProperty("launchActivity"));
        cap.setCapability("settings[shouldUseCompactResponses]",true);
        //cap.setCapability("settings[ignoreUnimportantViews]",true);
        cap.setCapability("settings[waitForIdleTimeout]",idleTimeout);
        String userDir = System.getProperty("user.dir");
        File currentDir = new File(userDir);
        File parentDir = currentDir.getParentFile();
        File fs = new File(parentDir, config.getProperty("androidFileName"));
            cap.setApp(fs.getAbsolutePath());
        d = new AndroidDriver(new URL("http://127.0.0.1:4723/"),cap);
        d.manage().timeouts().implicitlyWait(implicitWait, TimeUnit.SECONDS);
        //((InteractsWithApps) d).terminateApp(mobProp.getProperty("package"));
        }

    public static void androidNonActivatedSetup() throws MalformedURLException {

        UiAutomator2Options cap = new UiAutomator2Options();

        cap.setAutomationName(AutomationName.ANDROID_UIAUTOMATOR2);
        cap.setPlatformName("Android");

        cap.setCapability("udid", DataSource.getUDID());
        cap.setCapability("platformVersion", DataSource.getOSVersion());
        cap.setCapability("autoGrantPermissions", true);
        cap.setCapability("unicodeKeyboard", true);
        cap.setCapability("resetKeyboard", true);
        cap.setCapability("appPackage", mobProp.getProperty("package"));
        cap.setCapability("settings[shouldUseCompactResponses]",true);
        //cap.setCapability("settings[ignoreUnimportantViews]",true);
        cap.setCapability("settings[waitForIdleTimeout]",idleTimeout);
        String userDir = System.getProperty("user.dir");
        File currentDir = new File(userDir);
        File parentDir = currentDir.getParentFile();
        File fs = new File(parentDir, config.getProperty("androidFileName"));
        cap.setApp(fs.getAbsolutePath());
        d = new AndroidDriver(new URL("http://127.0.0.1:4723/"),cap);
        d.manage().timeouts().implicitlyWait(implicitWait, TimeUnit.SECONDS);

    }

    //IOS SETUP
    public static void iosNonActivatedSetup() throws MalformedURLException {

        XCUITestOptions cap = new XCUITestOptions();

        cap.setAutomationName(AutomationName.IOS_XCUI_TEST);
        cap.setPlatformName("iOS");

        cap.setCapability("udid", DataSource.getUDID());
        cap.setCapability("platformVersion", DataSource.getOSVersion());
        cap.setCapability("simpleIsVisibleCheck", true);
        cap.setCapability("newCommandTimeout",90000);
        cap.setCapability("appPushTimeout",90000);
        cap.showXcodeLog();
        cap.setShowXcodeLog(true);
        //cap.setCapability("autoAcceptAlerts",true);
        cap.setCapability("updatedWDABundleId", mobProp.getProperty("bundleWDA"));
        cap.setCapability("xcodeSigningId", mobProp.getProperty("xcodeSigningId"));
        cap.setCapability("bundleId", mobProp.getProperty("bundleId"));
        cap.setCapability("xcodeOrgId", mobProp.getProperty("xcodeOrgId"));
        cap.setCapability("settings[shouldUseCompactResponses]",true);
        String userDir = System.getProperty("user.dir");
        File currentDir = new File(userDir);
        File parentDir = currentDir.getParentFile();
        File fs = new File(parentDir, config.getProperty("iosFileName"));
        cap.setApp(fs.getAbsolutePath());
        cap.setCapability("appInstallStrategy","parallel");
        d = new AppiumDriver(new URL("http://127.0.0.1:4723/"), cap);
        d.manage().timeouts().implicitlyWait(implicitWait, TimeUnit.SECONDS);

    }

    public static void iosSetup() throws MalformedURLException {

        XCUITestOptions cap = new XCUITestOptions();

        cap.setAutomationName(AutomationName.IOS_XCUI_TEST);
        cap.setPlatformName("iOS");

        cap.setCapability("udid", DataSource.getUDID());
        cap.setCapability("platformVersion", DataSource.getOSVersion());
        cap.setCapability("simpleIsVisibleCheck", true);
        cap.setCapability("shouldTerminateApp",true);
        cap.setCapability("forceAppLaunch",true);
        //cap.setCapability("autoAcceptAlerts",true);
        //cap.setCapability("updatedWDABundleId", mobProp.getProperty("bundleWDA"));
        cap.setCapability("xcodeSigningId", mobProp.getProperty("xcodeSigningId"));
        cap.setCapability("bundleId", mobProp.getProperty("bundleId"));
        cap.setCapability("xcodeOrgId", mobProp.getProperty("xcodeOrgId"));
        cap.setCapability("noReset", true);
        cap.setCapability("fullReset", false);
        cap.setCapability("settings[shouldUseCompactResponses]",true);
        cap.setCapability("usePrebuiltWDA", true);
        cap.setCapability("useNewWDA", false);
        //String userDir = System.getProperty("user.dir");
        //File currentDir = new File(userDir);
        //File parentDir = currentDir.getParentFile();
        //File fs = new File(parentDir, config.getProperty("iosFileName"));
        //cap.setApp(fs.getAbsolutePath());
         d = new AppiumDriver(new URL("http://127.0.0.1:4723/"), cap);
         d.manage().timeouts().implicitlyWait(implicitWait, TimeUnit.SECONDS);

        }

}

