package appObjects.preLogin;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.pagefactory.*;
import org.openqa.selenium.*;
import org.openqa.selenium.support.PageFactory;
import testSetup.Base;

public class ActivationObjects extends Base {

    public ActivationObjects(AppiumDriver driver) {
        d = driver;
        PageFactory.initElements(new AppiumFieldDecorator(driver),this);
    }

//ACTIVATION
    @iOSXCUITFindBy(accessibility = "Activeaza")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Activeaza']")
    public WebElement activationTitle;
    public ActivationObjects verifyActivationTitle(){
        wait(activationTitle);
        return this;
    }

    @iOSXCUITFindBy(accessibility = "hr.asseco.android.jimba.cecro.atest:id/firstAC")
    @AndroidFindBy(xpath = "//android.widget.EditText[contains(@resource-id,'id/firstAC')]")
    public WebElement firstDigitsField;
    public ActivationObjects enterFirstDigits(String firstDigits){
        wait(firstDigitsField);
        typeInProperty(firstDigitsField, firstDigits);
        return this;
    }

    @iOSXCUITFindBy(accessibility = "hr.asseco.android.jimba.cecro.atest:id/secondAC")
    @AndroidFindBy(xpath = "//android.widget.EditText[contains(@resource-id,'id/secondAC')]")
    public WebElement secondDigitsField;
    public ActivationObjects enterSecondDigits(String secondDigits){
        wait(secondDigitsField);
        typeInProperty(secondDigitsField, secondDigits);
        return this;
    }



  /*  @iOSXCUITFindBy(accessibility = "CONTINUA")
    @AndroidFindBy(xpath = "//android.widget.Button[translate(@text,'CONTINUA','Continua')]")
    public WebElement continueBtn;
    public ActivationObjects clickContinua(){
        scrollToElement("down",continueBtn);
        clickOnElement(continueBtn);
        return this;
    }*/

//ACTIVATION INFO

    @iOSXCUITFindBy(accessibility = "hr.asseco.android.jimba.cecro.atest:id/activationInfo")
    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@resource-id,'activationInfo')]")
    public WebElement activationInfoBtn;
        public ActivationObjects clickActivationInfo(){
            wait(activationInfoBtn);
            clickOnElement(activationInfoBtn);
            return this;
        }

    @iOSXCUITFindBy(accessibility = "hr.asseco.android.jimba.cecro.atest:id/buttonDismiss")
    @AndroidFindBy(xpath = "//android.widget.Button[contains(@resource-id,'buttonDismiss')]")
    public WebElement activationInfoOKBtn;
    public ActivationObjects clickActivationInfoOK(){
        wait(activationInfoOKBtn);
        clickOnElement(activationInfoOKBtn);
        return this;
    }

//RESEND
    @iOSXCUITFindBy(accessibility = "hr.asseco.android.jimba.cecro.atest:id/resend")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Solicita un cod de activare']")
    public WebElement resendBtn;
        public ActivationObjects clickResend(){
            wait(resendBtn);
            clickOnElement(resendBtn);
            return this;
        }

    @iOSXCUITFindBy(accessibility = "Solicita un cod de activare")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Solicita un cod de activare']")
    public WebElement resendTitle;
    public ActivationObjects verifyResendTitle(){
        wait(resendTitle);
        return this;
    }

    //@iOSXCUITFindBy(accessibility = "hr.asseco.android.jimba.cecro.atest:id/backButton")
    //@AndroidFindBy(xpath = "//android.widget.Button[@resource-id='hr.asseco.android.jimba.cecro.atest:id/backButton']")
    //public WebElement backBtn;
    //public ActivationObjects clickBack(){
       // wait(backBtn);
        //clickOnElement(backBtn);
       // return this;
   // }

    private By backBtnLocator = By.xpath("//android.widget.Button[@resource-id='hr.asseco.android.jimba.cecro.atest:id/backButton']");

    public ActivationObjects clickBack() {
        waitForVisibility(backBtnLocator);
        clickOnElement(backBtnLocator);
        return this;
    }

    @iOSXCUITFindBy(accessibility = "hr.asseco.android.jimba.cecro.atest:id/backButton")
    @AndroidFindBy(xpath = "(//android.widget.ImageView[@resource-id='hr.asseco.android.jimba.cecro.atest:id/icon'])[1]")
    public WebElement backBtn1;
    public ActivationObjects clickBack1(){
        wait(backBtn1);
        clickOnElement(backBtn1);
        return this;
    }


    @iOSXCUITFindBy(accessibility = "hr.asseco.android.jimba.cecro.atest:id/button_decline")
    @AndroidFindBy(xpath = "//android.widget.Button[@text='Decline']")
    public WebElement declineBtn;
    public ActivationObjects clickDecline(){
        wait(declineBtn);
        clickOnElement(declineBtn);
        return this;
    }

    @iOSXCUITFindBy(accessibility = "hr.asseco.android.jimba.cecro.atest:id/activationInfo")
    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@resource-id,'activationInfo')]")
    public WebElement resendInfoBtn;
    public ActivationObjects clickResendInfo(){
        wait(resendInfoBtn);
        clickOnElement(resendInfoBtn);
        return this;
    }

    @iOSXCUITFindBy(accessibility = "hr.asseco.android.jimba.cecro.atest:id/hintBtnOk")
    @AndroidFindBy(xpath = "//android.widget.Button[contains(@resource-id,'hintBtnOk')]")
    public WebElement resendInfoOKBtn;
    public ActivationObjects clickResendInfoOK(){
        wait(resendInfoOKBtn);
        clickOnElement(resendInfoOKBtn);
        return this;
    }

    @iOSXCUITFindBy(accessibility = "hr.asseco.android.jimba.cecro.atest:id/spinnerUserType")
    @AndroidFindBy(xpath = "//android.widget.Spinner[contains(@resource-id,'spinnerUserType')]")
    public WebElement userTypeDropdown;
    public ActivationObjects clickUserTypeDropdown(){
        wait(userTypeDropdown);
        clickOnElement(userTypeDropdown);
        return this;
    }

    public ActivationObjects clickUserTypeSelection(String type){
        wait(stringToElementByText(type));
        clickOnElement(stringToElementByText(type));
        return this;
    }

    @iOSXCUITFindBy(accessibility = "hr.asseco.android.jimba.cecro.atest:id/first_6_digits")
    @AndroidFindBy(xpath = "//android.widget.EditText[contains(@resource-id,'id/first_6_digits')]")
    public WebElement firstSixDigitsField;
    public ActivationObjects enterFirstSixDigits(String firstDigits){
        wait(firstSixDigitsField);
        typeInProperty(firstSixDigitsField, firstDigits);
        return this;
    }

    @iOSXCUITFindBy(accessibility = "hr.asseco.android.jimba.cecro.atest:id/last_4_digits")
    @AndroidFindBy(xpath = "//android.widget.EditText[contains(@resource-id,'id/last_4_digits')]")
    public WebElement lastFourDigitsField;
    public ActivationObjects enterLastFourDigits(String lastDigits){
        wait(lastFourDigitsField);
        typeInProperty(lastFourDigitsField, lastDigits);
        return this;
    }

    @iOSXCUITFindBy(accessibility = "hr.asseco.android.jimba.cecro.atest:id/cnp")
    @AndroidFindBy(xpath = "//android.widget.EditText[contains(@resource-id,'id/cnp')]")
    public WebElement CNPField;
    public ActivationObjects enterCNP(String cnp){
        wait(CNPField);
        typeInProperty(CNPField, cnp);
        return this;
    }

    @iOSXCUITFindBy(accessibility = "hr.asseco.android.jimba.cecro.atest:id/reactivation_phone_number")
    @AndroidFindBy(xpath = "//android.widget.EditText[contains(@resource-id,'id/reactivation_phone_number')]")
    public WebElement phoneNumberField;
    public ActivationObjects enterPhoneNumber(String phoneNumber){
        wait(phoneNumberField);
        typeInProperty(phoneNumberField, phoneNumber);
        return this;
    }

    @iOSXCUITFindBy(accessibility = "hr.asseco.android.jimba.cecro.atest:id/cui")
    @AndroidFindBy(xpath = "//android.widget.EditText[contains(@resource-id,'id/cui')]")
    public WebElement CUIPField;
    public ActivationObjects enterCUI(String cui){
        wait(CUIPField);
        typeInProperty(CUIPField, cui);
        return this;
    }

//CONTACT PAGE

    @iOSXCUITFindBy(accessibility = "contactUs")
    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@resource-id,'contactUs')]")
    public WebElement contactUSBtn;
    public ActivationObjects clickContactUsButton(){
        wait(contactUSBtn);
        clickOnElement(contactUSBtn);
        return this;
    }

    @iOSXCUITFindBy(accessibility = "Contacteaza-ne")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Contacteaza-ne']")
    public WebElement contactUsTitle;
    public ActivationObjects verifyContactUsTitle(){
        wait(contactUsTitle);
        return this;
    }


}
