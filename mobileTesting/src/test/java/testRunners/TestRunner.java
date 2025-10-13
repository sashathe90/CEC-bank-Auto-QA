package testRunners;

import com.aventstack.extentreports.service.ExtentService;
import io.appium.java_client.service.local.AppiumDriverLocalService;
import io.appium.java_client.service.local.AppiumServiceBuilder;
import io.appium.java_client.service.local.flags.GeneralServerFlag;
import io.cucumber.junit.Cucumber;
import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
import org.junit.runner.RunWith;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import testSetup.appiumSetup.DataSource;
import testSetup.reportSetup.JRC;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

import static testSetup.Base.checkIfServerIsRunning;
import static testSetup.Base.service;

@RunWith(Cucumber.class)
@CucumberOptions(
        features="src/test/resources/features",
        glue={"steps","testSetup"},
        tags={"@RegressionTest2"},
        monochrome = true,
        strict = true,
        dryRun = false,
        plugin= {
                "pretty",
                "json:test-output/json_output/cucumber_report.json",
                "com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:"
        }

)
@Test
public class TestRunner extends AbstractTestNGCucumberTests {

//    @BeforeTest
//    public AppiumDriverLocalService startServer() throws IOException {
//        boolean flag = checkIfServerIsRunning(4723);
//
//        String propertiesDir = System.getProperty("user.dir").replace("mobileTesting","");
//        Properties config = new Properties();
//        String configData = propertiesDir + "config.properties";
//        config.load(new FileInputStream(configData));
//
//        if (!flag) {
//            String platform = config.getProperty("platform");
//
//            if ("iOS".equalsIgnoreCase(platform)) {
//                service = new AppiumServiceBuilder()
//                        .withIPAddress("127.0.0.1")
//                        .usingPort(4723)
//                        .withArgument(GeneralServerFlag.SESSION_OVERRIDE)
//                        .withArgument(GeneralServerFlag.LOG_LEVEL, "warn")
//                        .build();
//            } else { // Android или другие
//                service = new AppiumServiceBuilder()
//                        .usingPort(4723)
//                        .withArgument(GeneralServerFlag.LOG_LEVEL, "warn")
//                        //.withArgument(GeneralServerFlag.BASEPATH, "/wd/hub/")
//                        .build();
//            }
//
//            service.start();
//        }
//
//        return service;
//    }

    @BeforeTest
    public void connectToRunningServer() {
        System.out.println("✅ Connecting to existing Appium server at http://127.0.0.1:4723");
    }

    //public AppiumDriverLocalService startServer() throws IOException, ClassNotFoundException {

        //DataSource.getAPK();

      //  boolean flag = checkIfServerIsRunning(4723);

        //String propertiesDir = System.getProperty("user.dir").replace("mobileTesting","");
        //Properties config = new Properties();
        //String configData = propertiesDir+"config.properties";
        //config.load(new FileInputStream(configData));

        //if(!flag){
          //  if(config.getProperty("platform").equals("iOS")) {
            //    service = AppiumDriverLocalService.buildDefaultService()
              //          .buildService(new AppiumServiceBuilder()
                //                .withIPAddress("127.0.0.1").usingAnyFreePort()
                  //              .withArgument(GeneralServerFlag.SESSION_OVERRIDE)
                    //            .withArgument(GeneralServerFlag.LOG_LEVEL,"warn"));}

            //else{
              //  service = AppiumDriverLocalService.buildDefaultService()
                //        .buildService(new AppiumServiceBuilder().usingAnyFreePort()
                  //              .withArgument(GeneralServerFlag.LOG_LEVEL,"warn")
                    //            .withArgument(GeneralServerFlag.BASEPATH, "/wd/hub/"));
            //}
            //service.start();
       // }
        //return service;
    //}

    @AfterTest
    public void stopServer() {
//        service = AppiumDriverLocalService.buildDefaultService();
        if (service != null) {
            service.stop();
            System.out.println("🛑 Appium Server stopped.");
        }
        service.stop();
    }

    @AfterClass
    public void setReportInfo() {
        ExtentService.getInstance().setSystemInfo("App", JRC.getApplicationVersion());
        ExtentService.getInstance().setSystemInfo("Platform", DataSource.getPlatform() + " " + DataSource.getOSVersion());
        ExtentService.getInstance().setSystemInfo("Environment", DataSource.getEnvironment());
        ExtentService.getInstance().setSystemInfo("Tester", DataSource.getTester());
    }

// @AfterSuite
// public void openReport(){
//    File htmlFile = new File("test-output\\HtmlReport\\ExtentHtml.html");
//    try {
//        Desktop.getDesktop().browse(htmlFile.toURI());
//    } catch (IOException e) {
//        e.printStackTrace();
//    }
//
}