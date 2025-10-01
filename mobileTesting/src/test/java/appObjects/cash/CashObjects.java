package appObjects.cash;

import appObjects.cards.CardsObjects;
import io.appium.java_client.PerformsTouchActions;
import io.appium.java_client.TouchAction;
import io.appium.java_client.touch.WaitOptions;
import io.appium.java_client.touch.offset.PointOption;
import java.time.Duration;
import static testSetup.Base.d;

import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.Sequence;
import java.time.Duration;
import java.util.Collections;

import appObjects.accounts.AccountsObjects;
import appObjects.payments.PaymentsObjects;
import appObjects.preLogin.ActivationObjects;
import appObjects.preLogin.LoginObjects;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import testSetup.Base;



public class CashObjects extends Base {

    public CashObjects(AppiumDriver driver) {
        d = driver;
        PageFactory.initElements(new AppiumFieldDecorator(driver), this);
    }

    //@iOSXCUITFindBy(accessibility = "payments")
    @AndroidFindBy(xpath = "//android.widget.TextView[@resource-id='hr.asseco.android.jimba.cecro.atest:id/text_menu' and @text='Cash Withdrawal']")
    public WebElement cashBtnOnBurger;
    public CashObjects clickCashButtonOnBurger() {
        wait(cashBtnOnBurger);
        clickOnElement(cashBtnOnBurger);
        clickOnElement(cashBtnOnBurger);
        return this;
    }

    //@iOSXCUITFindBy(accessibility = "payments")
    @AndroidFindBy(xpath = "//android.widget.TextView[@resource-id='hr.asseco.android.jimba.cecro.atest:id/text_menu' and @text='Cash Withdrawal']")
    public WebElement cashcardBtnOnBurger;
    public CashObjects clickCashCardButtonOnBurger() {
        wait(cashcardBtnOnBurger);
        clickOnElement(cashcardBtnOnBurger);
        return this;
    }

    @iOSXCUITFindBy(iOSClassChain = "**/XCUIElementTypeButton[`name == 'i'`][2]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@resource-id='hr.asseco.android.jimba.cecro.atest:id/activationInfo']")
    public WebElement cashCardInfoBtn;
    public CashObjects clickCashCardInfo(){
        clickOnElement(cashCardInfoBtn);
        return this;
    }

    @iOSXCUITFindBy(iOSClassChain = "**/XCUIElementTypeWindow[1]/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeOther[2]/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeTable/XCUIElementTypeCell[2]/XCUIElementTypeButton[1]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@resource-id='hr.asseco.android.jimba.cecro.atest:id/tvSourceAccount']")
    public WebElement selectAccountField;
    public CashObjects clickSelectAccountField(){
        wait(selectAccountField);
        clickOnElement(selectAccountField);
        return this;
    }

    //@iOSXCUITFindBy(accessibility = "payments")
    @AndroidFindBy(xpath = "//android.widget.TextView[@resource-id='hr.asseco.android.jimba.cecro.atest:id/tvSourceAmount']")
    public WebElement selectAmountField1;
    public CashObjects clickSelectAmountField1() {
        wait(selectAmountField1);
        clickOnElement(selectAmountField1);
        return this;
    }

    @iOSXCUITFindBy(accessibility = "spinner_type")
    @AndroidFindBy(xpath = "//android.widget.TextView[@resource-id='hr.asseco.android.jimba.cecro.atest:id/text_spinner' and @text='50 RON']")
    public WebElement FifRonField;
    public CashObjects click50RonField(){
        wait(FifRonField);
        clickOnElement(FifRonField);
        return this;
    }

    @iOSXCUITFindBy(accessibility = "add_mandate")
    @AndroidFindBy(xpath = "//android.widget.Switch[@resource-id='hr.asseco.android.jimba.cecro.atest:id/checkBox']")
    public WebElement iAgreeTarifBtn;
    public CashObjects clickIAgreeTariff(){
        scrollToElement("down",iAgreeTarifBtn);
        clickOnElement(iAgreeTarifBtn);
        return this;
    }

    @iOSXCUITFindBy(accessibility = "PAY")
    @AndroidFindBy(xpath = "//android.widget.ImageView[@resource-id='hr.asseco.android.jimba.cecro.atest:id/qr']")
    public WebElement generateBtn;
    public CashObjects clickGenerate(){
        scrollToElement("down",generateBtn);
        clickOnElement(generateBtn);
        return this;
    }

    //@iOSXCUITFindBy(accessibility = "payments")
    @AndroidFindBy(xpath = "//android.widget.TextView[@resource-id='hr.asseco.android.jimba.cecro.atest:id/text_submenu' and @text='Cash withdraw scheduling']")
    public WebElement cashCard1BtnOnBurger;
    public CashObjects clickCashCard1ButtonOnBurger() {
        wait(cashCard1BtnOnBurger);
        clickOnElement(cashCard1BtnOnBurger);
        return this;
    }

    //@iOSXCUITFindBy(accessibility = "payments")
    @AndroidFindBy(xpath = "(//android.widget.Button[@resource-id='hr.asseco.android.jimba.cecro.atest:id/btnOptions'])[1]")
    public WebElement threePointsBtn;
    public CashObjects clickThreePoints() {
        sleep(5000);
        wait(threePointsBtn);
        clickOnElement(threePointsBtn);
        return this;
    }

    //@iOSXCUITFindBy(accessibility = "payments")
    @AndroidFindBy(xpath = "//android.widget.TextView[@resource-id='hr.asseco.android.jimba.cecro.atest:id/text_menu_item' and @text='Schedule amendment']")
    public WebElement scheduleAmendmentBtn;
    public CashObjects clickScheduleAmendment() {
        wait(scheduleAmendmentBtn);
        clickOnElement(scheduleAmendmentBtn);
        return this;
    }

    @iOSXCUITFindBy(accessibility = "spinner_type")
    @AndroidFindBy(xpath = "//android.widget.TextView[@resource-id='hr.asseco.android.jimba.cecro.atest:id/tvChooseCounty']")
    public WebElement countyField;
    public CashObjects clickCountyField(){
        scrollToElement("down",countyField);
        clickOnElement(countyField);
        return this;
    }

    @iOSXCUITFindBy(accessibility = "spinner_type")
    @AndroidFindBy(xpath = "(//android.widget.RelativeLayout[@resource-id='hr.asseco.android.jimba.cecro.atest:id/account_statement_item'])[1]")
    public WebElement firstCountyField;
    public CashObjects clickFirstCountyField(){
        wait(firstCountyField);
        clickOnElement(firstCountyField);
        return this;
    }

    @iOSXCUITFindBy(accessibility = "spinner_type")
    @AndroidFindBy(xpath = "//android.widget.TextView[@resource-id='hr.asseco.android.jimba.cecro.atest:id/tvChooseLocation']")
    public WebElement unitNameField;
    public CashObjects clickUnitNameField(){
        scrollToElement("down",unitNameField);
        clickOnElement(unitNameField);
        return this;
    }

    //@iOSXCUITFindBy(accessibility = "payments")
    @AndroidFindBy(xpath = "//android.widget.TextView[@resource-id='hr.asseco.android.jimba.cecro.atest:id/text_menu_item' and @text='Schedule cancellation']")
    public WebElement scheduleCancellationBtn;
    public CashObjects clickScheduleCancellation() {
        wait(scheduleCancellationBtn);
        clickOnElement(scheduleCancellationBtn);
        return this;
    }

    //@iOSXCUITFindBy(accessibility = "payments")
    @AndroidFindBy(xpath = "//android.widget.Button[@resource-id='hr.asseco.android.jimba.cecro.atest:id/btnNew']")
    public WebElement addingSchedulingBtn;
    public CashObjects clickAddingSchedulingBtn() {
        sleep(5000);
        wait(addingSchedulingBtn);
        clickOnElement(addingSchedulingBtn);
        return this;
    }

    @iOSXCUITFindBy(accessibility = "edt_filter")
    @AndroidFindBy(xpath = "//android.widget.EditText[@resource-id='hr.asseco.android.jimba.cecro.atest:id/etDocument']")
    public WebElement idNumberSearchField;
    public CashObjects enterIdNumberSearch(String id){
        wait(idNumberSearchField);
        typeInProperty(idNumberSearchField,id);
        return this;
    }

}