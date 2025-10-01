package testSetup;

import io.appium.java_client.InteractsWithApps;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.ios.IOSDriver;
import io.cucumber.java.After;
import io.cucumber.java.AfterStep;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.testng.Reporter;
import testSetup.appiumSetup.AppiumDriverSetup;
import testSetup.appiumSetup.DataSource;

import java.io.FileInputStream;
import java.io.IOException;


public class Hooks extends Base{

    //THIS IS HOOKS CLASS, IT IS USED FOR ACTIONS BEFORE AND AFTER TEST, IT IS USED FOR INITIALIZING DRIVER AND REPORTS
    //ALSO IT IS USED FOR CLOSING REPORT AND DRIVERS

    private final Base base;
    public Hooks (Base base) {
        this.base = base;
    }

    @Before(order=0)
    public void beforeMethodSetup(Scenario s){
        this.scn = s;
        scenarioName=scn.getName();

        String tags=String.valueOf(scn.getSourceTagNames());
        String tagName=tags.replaceAll("@", "").replaceAll("\\p{P}", "").replaceAll("([^_])([A-Z])", "$1 $2");
        String[] tests = tagName.split("\\s+");

        testName=tests[0]+tests[1];

        //System.out.println("Current test result: " + Reporter.getCurrentTestResult());
        if (Reporter.getCurrentTestResult() != null) {
            Object[] paramNames = Reporter.getCurrentTestResult().getParameters();
            featureName = paramNames[1].toString().replaceAll("^\"+|\"+$", "");
        } else {
            System.out.println("Warning: getCurrentTestResult() returned null");
        }

        if (Reporter.getCurrentTestResult() == null) {
            System.out.println("Warning: getCurrentTestResult() вернул null");
            return; // Прерываем выполнение, чтобы избежать ошибки
        }

        Object[] paramNames = Reporter.getCurrentTestResult().getParameters();
        featureName = paramNames[1].toString().replaceAll("^\"+|\"+$", "");
    }

    @Before(value="not @NonActivated", order=1)
    public void startActivatedApp() throws  IOException {

        mobProp.load(new FileInputStream(mobData));
        prop.load(new FileInputStream(testData));
        config.load(new FileInputStream(configData));


        String appID = null;
        if (d instanceof AndroidDriver) {
            appID = mobProp.getProperty("package");
        } else if (d instanceof IOSDriver) {
            appID = mobProp.getProperty("bundleId");
        }

//ANDROID SETUP
        if(DataSource.getPlatform().equals("Android")) {
            AppiumDriverSetup.androidSetup();
            //((InteractsWithApps) d).activateApp(appID);
        }
//ANDROID SETUP
        else{
            AppiumDriverSetup.iosSetup();
           // ((InteractsWithApps) d).activateApp(appID);
        }
    }

    @Before(value="@NonActivated",order=1)
    public void startNonActivated() throws  IOException {

        mobProp.load(new FileInputStream(mobData));
        prop.load(new FileInputStream(testData));
        config.load(new FileInputStream(configData));

//ANDROID SETUP
        if(DataSource.getPlatform().equals("Android")) {
            AppiumDriverSetup.androidNonActivatedSetup();
        }
//ANDROID SETUP
        else{
            AppiumDriverSetup.iosNonActivatedSetup();
        }
    }

    @AfterStep
    public void afterStepMethod(Scenario scenario){
        if(scenario.isFailed()){
            try{
                //screenshot for jira
                captureScreenshot(d);
                //ExtentCucumberAdapter.addTestStepScreenCaptureFromPath(screenshotLocation);
                //screenshot report

                TakesScreenshot ts = d;
                byte[] screenshot = ts.getScreenshotAs(OutputType.BYTES);
                scenario.embed(screenshot, "image/png",screenshotLocation);
                System.out.println("Break line: "+ scenario.getLine());

                if(DataSource.getPlatform()=="iOS"){
                    d.quit();
                }

            } catch (Exception e){
                System.err.println(e.getMessage());
            }
        }
    }

    @After
    public void tearDown() {

        String appID = null;
        if (d instanceof AndroidDriver) {
            appID = mobProp.getProperty("package");
        } else if (d instanceof IOSDriver) {
            appID = mobProp.getProperty("bundleId");
        }
        if (appID != null)
            ((InteractsWithApps) d).terminateApp(appID);
        d.quit();
    }
}
