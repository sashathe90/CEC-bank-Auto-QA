package appObjects.preLogin;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import testSetup.Base;
import io.appium.java_client.ios.IOSDriver;
import org.openqa.selenium.By;

public class LoginObjects extends Base {

    public LoginObjects(AppiumDriver driver) {
        d = driver;
        PageFactory.initElements(new AppiumFieldDecorator(driver),this);
    }

    //ACTIVATION
    @iOSXCUITFindBy(accessibility = "ENTER YOUR ACCOUNT")
    @AndroidFindBy(xpath = "//android.widget.Button[contains(@resource-id,'button_continue')]")
    public WebElement enterYourAccountBtn;
    public LoginObjects clickEnterYourAccount(){
        wait(enterYourAccountBtn);
        clickOnElement(enterYourAccountBtn);
        return this;
    }

    public LoginObjects verifyActivatedApp(){
        wait(enterYourAccountBtn);
        return this;
    }

    @iOSXCUITFindBy(accessibility = "Enter PIN code")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Enter PIN code']")
    public WebElement enterPinTitle;
    public LoginObjects verifyEnterPinTitle(){
        wait(enterPinTitle);
        return this;
    }

    //public LoginObjects enterPinNumber(String pin){
      //  typeKeyboard(pin);
        //return this;
    //}

    /* ===== Публичный метод ===== */
    public LoginObjects enterPinNumber(String pin) {
        if (isIOS()) {
            typePinIOS(pin);
        } else {
            typePinAndroid(pin);
        }
        return this;
    }

    /* --- Новый надёжный детектор --- */
    private boolean isIOS() {
        Object platform = d.getCapabilities().getCapability("platformName");
        return platform != null && platform.toString().equalsIgnoreCase("iOS");
    }

    private void typePinAndroid(String digits) {
        for (char c : digits.toCharArray()) {
            d.findElement(By.xpath("//android.widget.Button[@text='" + c + "']")).click();
        }
    }

    private void typePinIOS(String digits) {
        for (char c : digits.toCharArray()) {
            String xpath = "(//XCUIElementTypeStaticText[@name='" + c + "'])[2]";
            d.findElement(By.xpath(xpath)).click();
        }
    }


    @iOSXCUITFindBy(accessibility = "Dashboard")
    @AndroidFindBy(id = "hr.asseco.android.jimba.cecro.atest:id/cec_logo")
    public WebElement homePageLogo;
    public LoginObjects verifyHomePageLogo(){
        sleep(10000);
        wait(homePageLogo);
        return this;
    }


}
