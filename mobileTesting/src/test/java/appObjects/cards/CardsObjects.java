package appObjects.cards;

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



public class CardsObjects extends Base {

    public CardsObjects(AppiumDriver driver) {
        d = driver;
        PageFactory.initElements(new AppiumFieldDecorator(driver), this);
    }

    //@iOSXCUITFindBy(accessibility = "payments")
    @AndroidFindBy(xpath = "//android.widget.FrameLayout[@content-desc='Cards']")
    public WebElement cardsBtn;
    public CardsObjects clickCardsButton() {
        clickOnElement(cardsBtn);
        return this;
    }

    //@iOSXCUITFindBy(accessibility = "payments")
    @AndroidFindBy(xpath = "//android.widget.TextView[@resource-id='hr.asseco.android.jimba.cecro.atest:id/text_card_number' and @text='4234XXXXXXXX0824']")
    public WebElement visaGold;
    public CardsObjects clickVisaGold() {
        scrollToElement("down",visaGold);
        wait(visaGold);
        clickOnElement(visaGold);
        return this;
    }

    //@iOSXCUITFindBy(accessibility = "payments")
    @AndroidFindBy(xpath = "//android.widget.TextView[@resource-id='hr.asseco.android.jimba.cecro.atest:id/text_name' and @text='Blocked amount']")
    public WebElement blockedAmountField1;
    public CardsObjects clickBlockedAmountField1() {
        wait(blockedAmountField1);
        clickOnElement(blockedAmountField1);
        return this;
    }

    //@iOSXCUITFindBy(accessibility = "payments")
    @AndroidFindBy(xpath = "(//android.widget.LinearLayout[@resource-id='hr.asseco.android.jimba.cecro.atest:id/transactionView'])[1]/android.widget.LinearLayout")
    public WebElement detailField;
    public CardsObjects openDetailField() {
        sleep(2000);
        wait(detailField);
        clickOnElement(detailField);
        clickOnElement(detailField);
        return this;
    }

    //@iOSXCUITFindBy(accessibility = "payments")
    @AndroidFindBy(xpath = "//android.widget.TextView[@resource-id='hr.asseco.android.jimba.cecro.atest:id/infoBtn']")
    public WebElement cashbackInfoBtn;
    public CardsObjects clickCashbackInfoButton() {
        wait(cashbackInfoBtn);
        clickOnElement(cashbackInfoBtn);
        return this;
    }

    //@iOSXCUITFindBy(accessibility = "payments")
    @AndroidFindBy(xpath = "//android.widget.TextView[@resource-id='hr.asseco.android.jimba.cecro.atest:id/text_name' and @text='Card transactions on Internet']")
    public WebElement cardTranBtn;
    public CardsObjects clickCardTranButton() {
        wait(cardTranBtn);
        clickOnElement(cardTranBtn);
        return this;
    }

    @iOSXCUITFindBy(accessibility = "HintOk")
    @AndroidFindBy(xpath = "//android.widget.Switch[@resource-id='hr.asseco.android.jimba.cecro.atest:id/activate_3d_secure']")
    public WebElement activateBtn;
    public CardsObjects clickActivate(){
        clickOnElement(activateBtn);
        return this;
    }

    @iOSXCUITFindBy(accessibility = "Confirm")
    @AndroidFindBy(xpath = "//android.widget.Button[@resource-id='hr.asseco.android.jimba.cecro.atest:id/button_continue']")
    public WebElement confirmBtn1;
    public CardsObjects clickConfirm1(){
        clickOnElement(confirmBtn1);
        return this;
    }

    @iOSXCUITFindBy(accessibility = "edit_text_1")
    @AndroidFindBy(xpath = "//android.widget.EditText[@resource-id='hr.asseco.android.jimba.cecro.atest:id/tv_phone_number']")
    public WebElement phoneNumberField;
    public CardsObjects enterPhoneNumber(String phoneNumber){
        wait(phoneNumberField);
        typeInProperty(phoneNumberField,phoneNumber);
        return this;
    }

    @iOSXCUITFindBy(accessibility = "HintOk")
    @AndroidFindBy(xpath = "//android.widget.Switch[@resource-id='hr.asseco.android.jimba.cecro.atest:id/activate_biometrics']")
    public WebElement cardPaymentAutBtn;
    public CardsObjects clickCardPaymentAut(){
        clickOnElement(cardPaymentAutBtn);
        return this;
    }

    @iOSXCUITFindBy(accessibility = "CANCEL")
    @AndroidFindBy(xpath = "//android.widget.Button[@resource-id='hr.asseco.android.jimba.cecro.atest:id/button_back']")
    public WebElement cancelBtn4;
    public CardsObjects clickCancel4(){
        clickOnElement(cancelBtn4);
        return this;
    }

    //@iOSXCUITFindBy(accessibility = "payments")
    @AndroidFindBy(xpath = "//android.widget.TextView[@resource-id='hr.asseco.android.jimba.cecro.atest:id/text_name' and @text='Re-generation of card PIN']")
    public WebElement regenerationBtn;
    public CardsObjects clickRegenerationButton() {
        scrollToElement("down",regenerationBtn);
        wait(regenerationBtn);
        clickOnElement(regenerationBtn);
        return this;
    }

    //@iOSXCUITFindBy(accessibility = "payments")
    @AndroidFindBy(xpath = "//android.widget.RelativeLayout[@resource-id='hr.asseco.android.jimba.cecro.atest:id/btnRegeneratePIN']")
    public WebElement regenerationBtn1;
    public CardsObjects clickRegenerationButton1() {
        wait(regenerationBtn1);
        clickOnElement(regenerationBtn1);
        return this;
    }

    //@iOSXCUITFindBy(accessibility = "payments")
    @AndroidFindBy(xpath = "//android.widget.TextView[@resource-id='hr.asseco.android.jimba.cecro.atest:id/terms_link']")
    public WebElement chargingListBtn;
    public CardsObjects clickChargingListButton() {
        wait(chargingListBtn);
        clickOnElement(chargingListBtn);
        return this;
    }

    @iOSXCUITFindBy(accessibility = "Confirm")
    @AndroidFindBy(xpath = "//android.widget.Button[@resource-id='hr.asseco.android.jimba.cecro.atest:id/button_save']")
    public WebElement confirmBtn2;
    public CardsObjects clickConfirm2(){
        clickOnElement(confirmBtn2);
        return this;
    }

    //@iOSXCUITFindBy(accessibility = "payments")
    @AndroidFindBy(xpath = "//android.widget.RelativeLayout[@resource-id='hr.asseco.android.jimba.cecro.atest:id/btnChangeTransmissionMode']")
    public WebElement receiveBtn;
    public CardsObjects clickReceiveButton() {
        wait(receiveBtn);
        clickOnElement(receiveBtn);
        return this;
    }

    @iOSXCUITFindBy(accessibility = "spinner_type")
    @AndroidFindBy(xpath = "//android.widget.TextView[@resource-id='hr.asseco.android.jimba.cecro.atest:id/spinner_transmissionMode']")
    public WebElement selectChannelField;
    public CardsObjects clickSelectChannelField(){
        wait(selectChannelField);
        clickOnElement(selectChannelField);
        return this;
    }

    @iOSXCUITFindBy(accessibility = "spinner_type")
    @AndroidFindBy(xpath = "//android.widget.TextView[@resource-id='hr.asseco.android.jimba.cecro.atest:id/text_spinner' and @text='SMS']")
    public WebElement SMSField;
    public CardsObjects clickSMSField(){
        wait(SMSField);
        clickOnElement(SMSField);
        return this;
    }

    @iOSXCUITFindBy(accessibility = "spinner_type")
    @AndroidFindBy(xpath = "//android.widget.TextView[@resource-id='hr.asseco.android.jimba.cecro.atest:id/text_spinner' and @text='Paper']")
    public WebElement paperField;
    public CardsObjects clickPaperField(){
        wait(paperField);
        clickOnElement(paperField);
        return this;
    }

    //@iOSXCUITFindBy(accessibility = "payments")
    @AndroidFindBy(xpath = "//android.widget.TextView[@resource-id='hr.asseco.android.jimba.cecro.atest:id/text_name' and @text='Issue virtual card']")
    public WebElement issueVirtualCardBtn;
    public CardsObjects clickIssueVirtualCardButton() {
        scrollToElement("down",issueVirtualCardBtn);
        wait(issueVirtualCardBtn);
        clickOnElement(issueVirtualCardBtn);
        return this;
    }

    //@iOSXCUITFindBy(accessibility = "payments")
    @AndroidFindBy(xpath = "//android.widget.TextView[@resource-id='hr.asseco.android.jimba.cecro.atest:id/activationInfo']")
    public WebElement issueVirtualCardInfoBtn;
    public CardsObjects clickIssueVirtualCardInfoButton() {
        wait(issueVirtualCardInfoBtn);
        clickOnElement(issueVirtualCardInfoBtn);
        return this;
    }

    //@iOSXCUITFindBy(accessibility = "payments")
    @AndroidFindBy(xpath = "//android.widget.Button[@resource-id='hr.asseco.android.jimba.cecro.atest:id/button_issue_card']")
    public WebElement issueCardBtn;
    public CardsObjects clickIssueCardButton() {
        scrollToElement("down",issueCardBtn);
        wait(issueCardBtn);
        clickOnElement(issueCardBtn);
        return this;
    }

    @iOSXCUITFindBy(accessibility = "add_mandate")
    @AndroidFindBy(xpath = "//android.widget.Switch[@resource-id='hr.asseco.android.jimba.cecro.atest:id/checkBox']")
    public WebElement iAgreeToTheBtn;
    public CardsObjects clickIAgreeToThe(){
        scrollToElement("down",iAgreeToTheBtn);
        clickOnElement(iAgreeToTheBtn);
        return this;
    }

    //@iOSXCUITFindBy(accessibility = "payments")
    @AndroidFindBy(xpath = "//android.widget.TextView[@resource-id='hr.asseco.android.jimba.cecro.atest:id/text_name' and @text='Close physical card']")
    public WebElement closePhysicalCardBtn;
    public CardsObjects clickClosePhysicalCardButton() {
        scrollToElement("down",closePhysicalCardBtn);
        wait(closePhysicalCardBtn);
        clickOnElement(closePhysicalCardBtn);
        return this;
    }

    //@iOSXCUITFindBy(accessibility = "payments")
    @AndroidFindBy(xpath = "//android.widget.TextView[@resource-id='hr.asseco.android.jimba.cecro.atest:id/activationInfo']")
    public WebElement closePhysicalCardInfoBtn;
    public CardsObjects clickClosePhysicalCardInfoButton() {
        wait(closePhysicalCardInfoBtn);
        clickOnElement(closePhysicalCardInfoBtn);
        return this;
    }

    //@iOSXCUITFindBy(accessibility = "payments")
    @AndroidFindBy(xpath = "//android.widget.Button[@resource-id='hr.asseco.android.jimba.cecro.atest:id/button_issue_card']")
    public WebElement closeTheCardBtn;
    public CardsObjects clickCloseTheCardButton() {
        scrollToElement("down",closeTheCardBtn);
        wait(closeTheCardBtn);
        clickOnElement(closeTheCardBtn);
        return this;
    }

    //@iOSXCUITFindBy(accessibility = "payments")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Card limits']")
    public WebElement cardLimitsBtn;
    public CardsObjects clickCardLimitsButton() {
        scrollToElement("down",cardLimitsBtn);
        wait(cardLimitsBtn);
        clickOnElement(cardLimitsBtn);
        return this;
    }

    @AndroidFindBy(xpath = "//android.widget.SeekBar[@resource-id='hr.asseco.android.jimba.cecro.atest:id/sbATMAmount']")
    public WebElement atmWithdrawalAmountSlider;

    public CardsObjects moveSliderToAmount(int percent) {
        int startX = atmWithdrawalAmountSlider.getLocation().getX();
        int sliderWidth = atmWithdrawalAmountSlider.getSize().getWidth();
        int sliderY = atmWithdrawalAmountSlider.getLocation().getY() + (atmWithdrawalAmountSlider.getSize().getHeight() / 2);

        int moveToX = startX + (sliderWidth * percent / 100);

        PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
        Sequence dragNDrop = new Sequence(finger, 1);

        dragNDrop.addAction(finger.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), startX, sliderY));
        dragNDrop.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
        dragNDrop.addAction(finger.createPointerMove(Duration.ofMillis(600), PointerInput.Origin.viewport(), moveToX, sliderY));
        dragNDrop.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));

        ((AppiumDriver) d).perform(Collections.singletonList(dragNDrop));
        return this;
    }

   //public CardsObjects moveSliderTo(int percent) {
     //   int sliderWidth = atmWithdrawalAmountSlider.getSize().getWidth();
       // int sliderStartX = atmWithdrawalAmountSlider.getLocation().getX();
       // int sliderY = atmWithdrawalAmountSlider.getLocation().getY() + atmWithdrawalAmountSlider.getSize().getHeight() / 2;

        //int moveToX = sliderStartX + (sliderWidth * percent / 100);

        //new TouchAction<>((PerformsTouchActions) d)
          //      .press(PointOption.point(sliderStartX, sliderY))
            //    .waitAction(WaitOptions.waitOptions(Duration.ofMillis(500)))
              //  .moveTo(PointOption.point(moveToX, sliderY))
                //.release()
                //.perform();

        //return this;
    //}

    @iOSXCUITFindBy(accessibility = "OK")
    @AndroidFindBy(xpath = "//android.widget.Button[@resource-id='hr.asseco.android.jimba.cecro.atest:id/btnNationalCancel']")
    public WebElement cancelBtn5;
    public CardsObjects clickCancel5() {
        scrollToElement("down",cancelBtn5);
        wait(cancelBtn5);
        clickOnElement(cancelBtn5);
        return this;
    }

    @iOSXCUITFindBy(accessibility = "Confirm")
    @AndroidFindBy(xpath = "//android.widget.Button[@resource-id='hr.asseco.android.jimba.cecro.atest:id/btnNationalSave']")
    public WebElement confirmBtn3;
    public CardsObjects clickConfirm3(){
        scrollToElement("down",confirmBtn3);
        clickOnElement(confirmBtn3);
        return this;
    }

    @iOSXCUITFindBy(accessibility = "Confirm")
    @AndroidFindBy(xpath = "//android.widget.Button[@resource-id='hr.asseco.android.jimba.cecro.atest:id/btnInterNationalSave']")
    public WebElement confirmBtn4;
    public CardsObjects clickConfirm4(){
        scrollToElement("down",confirmBtn4);
        clickOnElement(confirmBtn4);
        return this;
    }

    @iOSXCUITFindBy(accessibility = "Confirm")
    @AndroidFindBy(xpath = "//android.widget.Button[@resource-id='hr.asseco.android.jimba.cecro.atest:id/btnContactlessSave']")
    public WebElement confirmBtn5;
    public CardsObjects clickConfirm5(){
        scrollToElement("down",confirmBtn5);
        clickOnElement(confirmBtn5);
        return this;
    }

    @AndroidFindBy(xpath = "//android.widget.SeekBar[@resource-id='hr.asseco.android.jimba.cecro.atest:id/sbATMNumber']")
    public WebElement atmWithdrawalNumberSlider;

    public CardsObjects moveSliderToNumber(int percent) {
        scrollToElement("down",atmWithdrawalNumberSlider);
        wait(atmWithdrawalNumberSlider);
        int startX = atmWithdrawalNumberSlider.getLocation().getX();
        int sliderWidth = atmWithdrawalNumberSlider.getSize().getWidth();
        int sliderY = atmWithdrawalNumberSlider.getLocation().getY() + (atmWithdrawalNumberSlider.getSize().getHeight() / 2);

        int moveToX = startX + (sliderWidth * percent / 100);

        PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
        Sequence dragNDrop = new Sequence(finger, 1);

        dragNDrop.addAction(finger.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), startX, sliderY));
        dragNDrop.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
        dragNDrop.addAction(finger.createPointerMove(Duration.ofMillis(600), PointerInput.Origin.viewport(), moveToX, sliderY));
        dragNDrop.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));

        ((AppiumDriver) d).perform(Collections.singletonList(dragNDrop));
        return this;
    }

    @AndroidFindBy(xpath = "//android.widget.SeekBar[@resource-id='hr.asseco.android.jimba.cecro.atest:id/sbPOSAmount']")
    public WebElement posWithdrawalAmountSlider;

    public CardsObjects moveSliderToPosAmount(int percent) {
        scrollToElement("down",posWithdrawalAmountSlider);
        wait(posWithdrawalAmountSlider);
        int startX = posWithdrawalAmountSlider.getLocation().getX();
        int sliderWidth = posWithdrawalAmountSlider.getSize().getWidth();
        int sliderY = posWithdrawalAmountSlider.getLocation().getY() + (posWithdrawalAmountSlider.getSize().getHeight() / 2);

        int moveToX = startX + (sliderWidth * percent / 100);

        PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
        Sequence dragNDrop = new Sequence(finger, 1);

        dragNDrop.addAction(finger.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), startX, sliderY));
        dragNDrop.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
        dragNDrop.addAction(finger.createPointerMove(Duration.ofMillis(600), PointerInput.Origin.viewport(), moveToX, sliderY));
        dragNDrop.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));

        ((AppiumDriver) d).perform(Collections.singletonList(dragNDrop));
        return this;
    }

    @AndroidFindBy(xpath = "//android.widget.SeekBar[@resource-id='hr.asseco.android.jimba.cecro.atest:id/sbPOSNumber']")
    public WebElement posWithdrawalNumberSlider;

    public CardsObjects moveSliderToPosNumber(int percent) {
        scrollToElement("down",posWithdrawalNumberSlider);
        wait(posWithdrawalNumberSlider);
        int startX = posWithdrawalNumberSlider.getLocation().getX();
        int sliderWidth = posWithdrawalNumberSlider.getSize().getWidth();
        int sliderY = posWithdrawalNumberSlider.getLocation().getY() + (posWithdrawalNumberSlider.getSize().getHeight() / 2);

        int moveToX = startX + (sliderWidth * percent / 100);

        PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
        Sequence dragNDrop = new Sequence(finger, 1);

        dragNDrop.addAction(finger.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), startX, sliderY));
        dragNDrop.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
        dragNDrop.addAction(finger.createPointerMove(Duration.ofMillis(600), PointerInput.Origin.viewport(), moveToX, sliderY));
        dragNDrop.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));

        ((AppiumDriver) d).perform(Collections.singletonList(dragNDrop));
        return this;
    }

    @AndroidFindBy(xpath = "//android.widget.SeekBar[@resource-id='hr.asseco.android.jimba.cecro.atest:id/sbTransactionAmount']")
    public WebElement posTransactionAmountSlider;

    public CardsObjects moveSliderToPosTransactionAmount(int percent) {
        scrollToElement("down",posTransactionAmountSlider);
        wait(posTransactionAmountSlider);
        int startX = posTransactionAmountSlider.getLocation().getX();
        int sliderWidth = posTransactionAmountSlider.getSize().getWidth();
        int sliderY = posTransactionAmountSlider.getLocation().getY() + (posTransactionAmountSlider.getSize().getHeight() / 2);

        int moveToX = startX + (sliderWidth * percent / 100);

        PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
        Sequence dragNDrop = new Sequence(finger, 1);

        dragNDrop.addAction(finger.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), startX, sliderY));
        dragNDrop.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
        dragNDrop.addAction(finger.createPointerMove(Duration.ofMillis(600), PointerInput.Origin.viewport(), moveToX, sliderY));
        dragNDrop.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));

        ((AppiumDriver) d).perform(Collections.singletonList(dragNDrop));
        return this;
    }

    @AndroidFindBy(xpath = "//android.widget.SeekBar[@resource-id='hr.asseco.android.jimba.cecro.atest:id/sbTransactionNumber']")
    public WebElement posTransactionNumberSlider;

    public CardsObjects moveSliderToPosTransactionNumber(int percent) {
        scrollToElement("down",posTransactionNumberSlider);
        wait(posTransactionNumberSlider);
        int startX = posTransactionNumberSlider.getLocation().getX();
        int sliderWidth = posTransactionNumberSlider.getSize().getWidth();
        int sliderY = posTransactionNumberSlider.getLocation().getY() + (posTransactionNumberSlider.getSize().getHeight() / 2);

        int moveToX = startX + (sliderWidth * percent / 100);

        PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
        Sequence dragNDrop = new Sequence(finger, 1);

        dragNDrop.addAction(finger.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), startX, sliderY));
        dragNDrop.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
        dragNDrop.addAction(finger.createPointerMove(Duration.ofMillis(600), PointerInput.Origin.viewport(), moveToX, sliderY));
        dragNDrop.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));

        ((AppiumDriver) d).perform(Collections.singletonList(dragNDrop));
        return this;
    }

    @AndroidFindBy(xpath = "//android.widget.SeekBar[@resource-id='hr.asseco.android.jimba.cecro.atest:id/sbECommerceAmount']")
    public WebElement valueOfECommerceSlider;

    public CardsObjects moveSliderToValueOfECommerce(int percent) {
        scrollToElement("down",valueOfECommerceSlider);
        wait(valueOfECommerceSlider);
        int startX = valueOfECommerceSlider.getLocation().getX();
        int sliderWidth = valueOfECommerceSlider.getSize().getWidth();
        int sliderY = valueOfECommerceSlider.getLocation().getY() + (valueOfECommerceSlider.getSize().getHeight() / 2);

        int moveToX = startX + (sliderWidth * percent / 100);

        PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
        Sequence dragNDrop = new Sequence(finger, 1);

        dragNDrop.addAction(finger.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), startX, sliderY));
        dragNDrop.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
        dragNDrop.addAction(finger.createPointerMove(Duration.ofMillis(600), PointerInput.Origin.viewport(), moveToX, sliderY));
        dragNDrop.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));

        ((AppiumDriver) d).perform(Collections.singletonList(dragNDrop));
        return this;
    }

    @AndroidFindBy(xpath = "//android.widget.SeekBar[@resource-id='hr.asseco.android.jimba.cecro.atest:id/sbECommerceNumber']")
    public WebElement numberOfECommerceSlider;

    public CardsObjects moveSliderToNumberOfECommerce(int percent) {
        scrollToElement("down",numberOfECommerceSlider);
        wait(numberOfECommerceSlider);
        int startX = numberOfECommerceSlider.getLocation().getX();
        int sliderWidth = numberOfECommerceSlider.getSize().getWidth();
        int sliderY = numberOfECommerceSlider.getLocation().getY() + (numberOfECommerceSlider.getSize().getHeight() / 2);

        int moveToX = startX + (sliderWidth * percent / 100);

        PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
        Sequence dragNDrop = new Sequence(finger, 1);

        dragNDrop.addAction(finger.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), startX, sliderY));
        dragNDrop.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
        dragNDrop.addAction(finger.createPointerMove(Duration.ofMillis(600), PointerInput.Origin.viewport(), moveToX, sliderY));
        dragNDrop.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));

        ((AppiumDriver) d).perform(Collections.singletonList(dragNDrop));
        return this;
    }

    //@iOSXCUITFindBy(accessibility = "payments")
    @AndroidFindBy(xpath = "//android.widget.LinearLayout[@content-desc='International']")
    public WebElement internationalBtn;
    public CardsObjects clickInternationalButton() {
        wait(internationalBtn);
        clickOnElement(internationalBtn);
        return this;
    }

    @AndroidFindBy(xpath = "//android.widget.SeekBar[@resource-id='hr.asseco.android.jimba.cecro.atest:id/sbIntECommerceAmount']")
    public WebElement intValueOfECommerceSlider;

    public CardsObjects moveIntSliderToValueOfECommerce(int percent) {
        scrollToElement("down",intValueOfECommerceSlider);
        wait(intValueOfECommerceSlider);
        int startX = intValueOfECommerceSlider.getLocation().getX();
        int sliderWidth = intValueOfECommerceSlider.getSize().getWidth();
        int sliderY = intValueOfECommerceSlider.getLocation().getY() + (intValueOfECommerceSlider.getSize().getHeight() / 2);

        int moveToX = startX + (sliderWidth * percent / 100);

        PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
        Sequence dragNDrop = new Sequence(finger, 1);

        dragNDrop.addAction(finger.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), startX, sliderY));
        dragNDrop.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
        dragNDrop.addAction(finger.createPointerMove(Duration.ofMillis(600), PointerInput.Origin.viewport(), moveToX, sliderY));
        dragNDrop.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));

        ((AppiumDriver) d).perform(Collections.singletonList(dragNDrop));
        return this;
    }

    @AndroidFindBy(xpath = "//android.widget.SeekBar[@resource-id='hr.asseco.android.jimba.cecro.atest:id/sbIntECommerceNumber']")
    public WebElement intNumberOfECommerceSlider;

    public CardsObjects moveIntSliderToNumberOfECommerce(int percent) {
        scrollToElement("down",intNumberOfECommerceSlider);
        wait(intNumberOfECommerceSlider);
        int startX = intNumberOfECommerceSlider.getLocation().getX();
        int sliderWidth = intNumberOfECommerceSlider.getSize().getWidth();
        int sliderY = intNumberOfECommerceSlider.getLocation().getY() + (intNumberOfECommerceSlider.getSize().getHeight() / 2);

        int moveToX = startX + (sliderWidth * percent / 100);

        PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
        Sequence dragNDrop = new Sequence(finger, 1);

        dragNDrop.addAction(finger.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), startX, sliderY));
        dragNDrop.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
        dragNDrop.addAction(finger.createPointerMove(Duration.ofMillis(600), PointerInput.Origin.viewport(), moveToX, sliderY));
        dragNDrop.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));

        ((AppiumDriver) d).perform(Collections.singletonList(dragNDrop));
        return this;
    }

    //@iOSXCUITFindBy(accessibility = "payments")
    @AndroidFindBy(xpath = "//android.widget.LinearLayout[@content-desc='Contactless']")
    public WebElement contactlessBtn;
    public CardsObjects clickContactlessButton() {
        wait(contactlessBtn);
        clickOnElement(contactlessBtn);
        return this;
    }

    @AndroidFindBy(xpath = "//android.widget.SeekBar[@resource-id='hr.asseco.android.jimba.cecro.atest:id/sbTransactionValue']")
    public WebElement valueOfContactlessSlider;

    public CardsObjects moveSliderToValueOfContactless(int percent) {
        int startX = valueOfContactlessSlider.getLocation().getX();
        int sliderWidth = valueOfContactlessSlider.getSize().getWidth();
        int sliderY = valueOfContactlessSlider.getLocation().getY() + (valueOfContactlessSlider.getSize().getHeight() / 2);

        int moveToX = startX + (sliderWidth * percent / 100);

        PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
        Sequence dragNDrop = new Sequence(finger, 1);

        dragNDrop.addAction(finger.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), startX, sliderY));
        dragNDrop.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
        dragNDrop.addAction(finger.createPointerMove(Duration.ofMillis(600), PointerInput.Origin.viewport(), moveToX, sliderY));
        dragNDrop.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));

        ((AppiumDriver) d).perform(Collections.singletonList(dragNDrop));
        return this;
    }

    @AndroidFindBy(xpath = "//android.widget.SeekBar[@resource-id='hr.asseco.android.jimba.cecro.atest:id/sbTransactionNumber']")
    public WebElement numberOfContactlessSlider;

    public CardsObjects moveSliderToNamberOfContactless(int percent) {
        int startX = numberOfContactlessSlider.getLocation().getX();
        int sliderWidth = numberOfContactlessSlider.getSize().getWidth();
        int sliderY = numberOfContactlessSlider.getLocation().getY() + (numberOfContactlessSlider.getSize().getHeight() / 2);

        int moveToX = startX + (sliderWidth * percent / 100);

        PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
        Sequence dragNDrop = new Sequence(finger, 1);

        dragNDrop.addAction(finger.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), startX, sliderY));
        dragNDrop.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
        dragNDrop.addAction(finger.createPointerMove(Duration.ofMillis(600), PointerInput.Origin.viewport(), moveToX, sliderY));
        dragNDrop.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));

        ((AppiumDriver) d).perform(Collections.singletonList(dragNDrop));
        return this;
    }

    //@iOSXCUITFindBy(accessibility = "payments")
    @AndroidFindBy(xpath = "//android.widget.LinearLayout[@resource-id='hr.asseco.android.jimba.cecro.atest:id/blockBtn']")
    public WebElement blocckingAndReissuingBtn;
    public CardsObjects clickBlocckingAndReissuingButton() {
        scrollToElement("down",blocckingAndReissuingBtn);
        wait(blocckingAndReissuingBtn);
        clickOnElement(blocckingAndReissuingBtn);
        return this;
    }

    //@iOSXCUITFindBy(accessibility = "payments")
    @AndroidFindBy(xpath = "//android.widget.TextView[@resource-id='hr.asseco.android.jimba.cecro.atest:id/statusInfo']")
    public WebElement selectActionInfoBtn;
    public CardsObjects clickSelectActionInfoButton() {
        wait(selectActionInfoBtn);
        clickOnElement(selectActionInfoBtn);
        return this;
    }

    //@iOSXCUITFindBy(accessibility = "payments")
    @AndroidFindBy(xpath = "//android.widget.Button[@resource-id='hr.asseco.android.jimba.cecro.atest:id/buttonDismiss']")
    public WebElement okBtn4;
    public CardsObjects clickOKButton4() {
        wait(okBtn4);
        clickOnElement(okBtn4);
        return this;
    }

    @iOSXCUITFindBy(accessibility = "spinner_type")
    @AndroidFindBy(xpath = "//android.widget.TextView[@resource-id='hr.asseco.android.jimba.cecro.atest:id/spinner_status']")
    public WebElement selectActionlField;
    public CardsObjects clickSelectActionField(){
        wait(selectActionlField);
        clickOnElement(selectActionlField);
        return this;
    }

    @iOSXCUITFindBy(accessibility = "spinner_type")
    @AndroidFindBy(xpath = "//android.widget.TextView[@resource-id='hr.asseco.android.jimba.cecro.atest:id/text_spinner' and @text='Card temporary locking (for 48 hours)']")
    public WebElement cardLockingField;
    public CardsObjects clickCardLockingField(){
        wait(cardLockingField);
        clickOnElement(cardLockingField);
        return this;
    }

    @iOSXCUITFindBy(accessibility = "Confirm")
    @AndroidFindBy(xpath = "//android.widget.Button[@resource-id='hr.asseco.android.jimba.cecro.atest:id/btnOpenAccount']")
    public WebElement confirmBtn6;
    public CardsObjects clickConfirm6(){
        scrollToElement("down",confirmBtn6);
        clickOnElement(confirmBtn6);
        return this;
    }

    //@iOSXCUITFindBy(accessibility = "payments")
    @AndroidFindBy(xpath = "//android.widget.TextView[@resource-id='hr.asseco.android.jimba.cecro.atest:id/blockingStatTxt']")
    public WebElement unlocckingAndReissuingBtn;
    public CardsObjects clickUnlocckingAndReissuingButton() {
        scrollToElement("down",unlocckingAndReissuingBtn);
        wait(unlocckingAndReissuingBtn);
        clickOnElement(unlocckingAndReissuingBtn);
        return this;
    }

    @iOSXCUITFindBy(accessibility = "spinner_type")
    @AndroidFindBy(xpath = "//android.widget.TextView[@resource-id='hr.asseco.android.jimba.cecro.atest:id/text_spinner' and @text='Card unlock']")
    public WebElement cardUnlockField;
    public CardsObjects clickCardUnlockField(){
        wait(cardUnlockField);
        clickOnElement(cardUnlockField);
        return this;
    }

    //@iOSXCUITFindBy(accessibility = "payments")
    @AndroidFindBy(xpath = "//android.widget.TextView[@resource-id='hr.asseco.android.jimba.cecro.atest:id/text_card_number' and @text='4234XXXXXXXX0190']")
    public WebElement visaCredit;
    public CardsObjects clickVisaCredit() {
        scrollToElement("down",visaCredit);
        wait(visaCredit);
        clickOnElement(visaCredit);
        return this;
    }

    //@iOSXCUITFindBy(accessibility = "payments")
    @AndroidFindBy(xpath = "//android.widget.TextView[@resource-id='hr.asseco.android.jimba.cecro.atest:id/text_name' and @text='Payment information']")
    public WebElement paymentInfoBtn;
    public CardsObjects clickPaymentInfoButton() {
        wait(paymentInfoBtn);
        clickOnElement(paymentInfoBtn);
        return this;
    }

    //@iOSXCUITFindBy(accessibility = "payments")
    @AndroidFindBy(xpath = "//android.widget.TextView[@resource-id='hr.asseco.android.jimba.cecro.atest:id/text_name' and @text='Payment in installments']")
    public WebElement paymentInstallmentsBtn;
    public CardsObjects clickPaymentInstallmentsButton() {
        scrollToElement("down",paymentInstallmentsBtn);
        wait(paymentInstallmentsBtn);
        clickOnElement(paymentInstallmentsBtn);
        return this;
    }

    //@iOSXCUITFindBy(accessibility = "payments")
    @AndroidFindBy(xpath = "//android.widget.TextView[@resource-id='hr.asseco.android.jimba.cecro.atest:id/infoIcon']")
    public WebElement paymentInstallmentsInfoBtn;
    public CardsObjects clickPaymentInstallmentsInfoButton() {
        wait(paymentInstallmentsInfoBtn);
        clickOnElement(paymentInstallmentsInfoBtn);
        return this;
    }

    @iOSXCUITFindBy(accessibility = "HintOk")
    @AndroidFindBy(xpath = "//android.widget.Switch[@resource-id='hr.asseco.android.jimba.cecro.atest:id/checkEnable']")
    public WebElement activateBtn1;
    public CardsObjects clickActivate1(){
        clickOnElement(activateBtn1);
        return this;
    }

    //@iOSXCUITFindBy(accessibility = "payments")
    @AndroidFindBy(xpath = "//android.widget.TextView[@resource-id='hr.asseco.android.jimba.cecro.atest:id/text_name' and @text='Credit limit reduction']")
    public WebElement creditLimitReductionBtn;
    public CardsObjects clickCreditLimitReductionButton() {
        scrollToElement("down",creditLimitReductionBtn);
        wait(creditLimitReductionBtn);
        clickOnElement(creditLimitReductionBtn);
        return this;
    }

    //@iOSXCUITFindBy(accessibility = "payments")
    @AndroidFindBy(xpath = "//android.widget.TextView[@resource-id='hr.asseco.android.jimba.cecro.atest:id/infoIcon']")
    public WebElement creditLimitReductionInfoBtn;
    public CardsObjects clickCreditLimitReductionInfoButton() {
        wait(creditLimitReductionInfoBtn);
        clickOnElement(creditLimitReductionInfoBtn);
        return this;
    }

    @AndroidFindBy(xpath = "//android.widget.SeekBar[@resource-id='hr.asseco.android.jimba.cecro.atest:id/slider']")
    public WebElement creditLimitSlider;

    public CardsObjects moveCreditLimit(int percent) {
        scrollToElement("down",creditLimitSlider);
        wait(creditLimitSlider);
        int startX = creditLimitSlider.getLocation().getX();
        int sliderWidth = creditLimitSlider.getSize().getWidth();
        int sliderY = creditLimitSlider.getLocation().getY() + (creditLimitSlider.getSize().getHeight() / 2);

        int moveToX = startX + (sliderWidth * percent / 100);

        PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
        Sequence dragNDrop = new Sequence(finger, 1);

        dragNDrop.addAction(finger.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), startX, sliderY));
        dragNDrop.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
        dragNDrop.addAction(finger.createPointerMove(Duration.ofMillis(600), PointerInput.Origin.viewport(), moveToX, sliderY));
        dragNDrop.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));

        ((AppiumDriver) d).perform(Collections.singletonList(dragNDrop));
        return this;
    }

    //@iOSXCUITFindBy(accessibility = "payments")
    @AndroidFindBy(xpath = "//android.widget.TextView[@resource-id='hr.asseco.android.jimba.cecro.atest:id/text_name' and @text='Early repayment']")
    public WebElement earlyRepaymentBtn;
    public CardsObjects clickEarlyRepaymentButton() {
        scrollToElement("down",earlyRepaymentBtn);
        wait(earlyRepaymentBtn);
        clickOnElement(earlyRepaymentBtn);
        return this;
    }

    //@iOSXCUITFindBy(accessibility = "payments")
    @AndroidFindBy(xpath = "//android.widget.TextView[@resource-id='hr.asseco.android.jimba.cecro.atest:id/earlyRepaymentInfo']")
    public WebElement earlyRepaymentInfoBtn;
    public CardsObjects clickEarlyRepaymentInfoButton() {
        wait(earlyRepaymentInfoBtn);
        clickOnElement(earlyRepaymentInfoBtn);
        return this;
    }

    //@iOSXCUITFindBy(accessibility = "payments")
    @AndroidFindBy(xpath = "(//android.widget.LinearLayout[@resource-id='hr.asseco.android.jimba.cecro.atest:id/transactionView'])[1]")
    public WebElement earlyRepaymentField;
    public CardsObjects clickEarlyRepaymentField() {
        scrollToElement("down",earlyRepaymentField);
        wait(earlyRepaymentField);
        clickOnElement(earlyRepaymentField);
        return this;
    }

    //@iOSXCUITFindBy(accessibility = "payments")
    @AndroidFindBy(xpath = "//android.widget.Button[@resource-id='hr.asseco.android.jimba.cecro.atest:id/button_repayment']")
    public WebElement earlyRepaymentPayBtn;
    public CardsObjects clickEarlyRepaymentPayButton() {
        wait(earlyRepaymentPayBtn);
        clickOnElement(earlyRepaymentPayBtn);
        return this;
    }

    @iOSXCUITFindBy(accessibility = "Confirm")
    @AndroidFindBy(xpath = "//android.widget.Button[@resource-id='hr.asseco.android.jimba.cecro.atest:id/button_confirm']")
    public WebElement confirmPayBtn;
    public CardsObjects clickConfirmPay(){
        clickOnElement(confirmPayBtn);
        return this;
    }

    //@iOSXCUITFindBy(accessibility = "payments")
    @AndroidFindBy(xpath = "//android.widget.TextView[@resource-id='hr.asseco.android.jimba.cecro.atest:id/text_name' and @text='Change number of installments']")
    public WebElement changeInstallmentsBtn;
    public CardsObjects clickChangeInstallmentsButton() {
        scrollToElement("down",changeInstallmentsBtn);
        wait(changeInstallmentsBtn);
        clickOnElement(changeInstallmentsBtn);
        return this;
    }

    //@iOSXCUITFindBy(accessibility = "payments")
    @AndroidFindBy(xpath = "//android.widget.TextView[@resource-id='hr.asseco.android.jimba.cecro.atest:id/installmentsInfo']")
    public WebElement changeInstallmentsInfoBtn;
    public CardsObjects clickChangeInstallmentsInfoButton() {
        wait(changeInstallmentsInfoBtn);
        clickOnElement(changeInstallmentsInfoBtn);
        return this;
    }

    //@iOSXCUITFindBy(accessibility = "payments")
    @AndroidFindBy(xpath = "//android.widget.TextView[@resource-id='hr.asseco.android.jimba.cecro.atest:id/text_name' and @text='Donations']")
    public WebElement donationsBtn;
    public CardsObjects clickDonationsButton() {
        scrollToElement("down",donationsBtn);
        wait(donationsBtn);
        clickOnElement(donationsBtn);
        return this;
    }

    @iOSXCUITFindBy(accessibility = "HintOk")
    @AndroidFindBy(xpath = "//android.widget.Switch[@resource-id='hr.asseco.android.jimba.cecro.atest:id/switchActivate']")
    public WebElement activateBtn2;
    public CardsObjects clickActivate2(){
        clickOnElement(activateBtn2);
        return this;
    }

    //@iOSXCUITFindBy(accessibility = "payments")
    @AndroidFindBy(xpath = "//android.widget.TextView[@resource-id='hr.asseco.android.jimba.cecro.atest:id/tvOrganization']")
    public WebElement selectOrganField;
    public CardsObjects clickSelectOrganField() {
        wait(selectOrganField);
        clickOnElement(selectOrganField);
        return this;
    }

    @iOSXCUITFindBy(accessibility = "spinner_type")
    @AndroidFindBy(xpath = "//android.widget.TextView[@resource-id='hr.asseco.android.jimba.cecro.atest:id/text_spinner' and @text='HABITAT FOR HUMANITY']")
    public WebElement habitatHumanityField;
    public CardsObjects clickHabitatHumanityField(){
        wait(habitatHumanityField);
        clickOnElement(habitatHumanityField);
        return this;
    }

    @iOSXCUITFindBy(accessibility = "spinner_type")
    @AndroidFindBy(xpath = "//android.widget.TextView[@resource-id='hr.asseco.android.jimba.cecro.atest:id/text_spinner' and @text='FUNDATIA INOVATII SOCIALE REGINA MARIA']")
    public WebElement fundatiaReginaField;
    public CardsObjects clickFundatiaReginaField(){
        wait(fundatiaReginaField);
        clickOnElement(fundatiaReginaField);
        return this;
    }

    @iOSXCUITFindBy(accessibility = "spinner_type")
    @AndroidFindBy(xpath = "//android.widget.TextView[@resource-id='hr.asseco.android.jimba.cecro.atest:id/text_spinner' and @text='WWF']")
    public WebElement WWFField;
    public CardsObjects clickWWFField(){
        wait(WWFField);
        clickOnElement(WWFField);
        return this;
    }

    @iOSXCUITFindBy(accessibility = "Confirm")
    @AndroidFindBy(xpath = "//android.widget.Button[@resource-id='hr.asseco.android.jimba.cecro.atest:id/button_confirm']")
    public WebElement confirmBtn7;
    public CardsObjects clickConfirm7(){
        scrollToElement("down",confirmBtn7);
        clickOnElement(confirmBtn7);
        return this;
    }

    @iOSXCUITFindBy(accessibility = "HintOk")
    @AndroidFindBy(xpath = "//android.widget.Switch[@resource-id='hr.asseco.android.jimba.cecro.atest:id/optional_donations_switch']")
    public WebElement addDonationBtn;
    public CardsObjects clickAddDonation(){
        clickOnElement(addDonationBtn);
        return this;
    }

    //@iOSXCUITFindBy(accessibility = "payments")
    @AndroidFindBy(xpath = "//android.widget.TextView[@resource-id='hr.asseco.android.jimba.cecro.atest:id/tvSumAmount']")
    public WebElement selectAmountField;
    public CardsObjects clickSelectAmountField() {
        wait(selectAmountField);
        clickOnElement(selectAmountField);
        return this;
    }

    @iOSXCUITFindBy(accessibility = "spinner_type")
    @AndroidFindBy(xpath = "//android.widget.TextView[@resource-id='hr.asseco.android.jimba.cecro.atest:id/text_spinner' and @text='2 LEI']")
    public WebElement TwoLeiField;
    public CardsObjects clickTwoLeiField(){
        wait(TwoLeiField);
        clickOnElement(TwoLeiField);
        return this;
    }

}
