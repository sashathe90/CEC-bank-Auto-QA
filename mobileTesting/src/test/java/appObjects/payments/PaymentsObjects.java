package appObjects.payments;

import appObjects.preLogin.ActivationObjects;
import appObjects.preLogin.LoginObjects;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import testSetup.Base;
//import org.openqa.selenium.interactions.Actions;
//import java.time.Duration;

public class PaymentsObjects extends Base {

    public PaymentsObjects(AppiumDriver driver) {
        d = driver;
        PageFactory.initElements(new AppiumFieldDecorator(driver),this);
    }

    @iOSXCUITFindBy(accessibility = "nav_payments")
    @AndroidFindBy(id = "hr.asseco.android.jimba.cecro.atest:id/slidingMenu")
    public WebElement burgerMenu;
    public PaymentsObjects clickBurgerMenu() {
        sleep(5000);
        wait(burgerMenu);
        clickOnElement(burgerMenu);
        return this;
    }

    @iOSXCUITFindBy(accessibility = "ic payments gray")
    @AndroidFindBy(xpath = "//android.widget.FrameLayout[@content-desc='Payments']")
    public WebElement paymentsBtn;
    public PaymentsObjects clickPaymentsButton(){
        wait(paymentsBtn);
        clickOnElement(paymentsBtn);
        return this;
    }

    @iOSXCUITFindBy(iOSNsPredicate = "name == 'Domestic payment' AND label == 'Domestic payment'")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Domestic payment']")
    public WebElement paymentsTitle;
    public PaymentsObjects verifyPaymentsTitle(){
        wait(paymentsTitle);
        return this;
    }

    //@iOSXCUITFindBy(accessibility = "imgSource")
    //@AndroidFindBy(xpath = "//android.widget.ImageView[@content-desc='Cont sursa']")
    @iOSXCUITFindBy(accessibility = "domestic_payment")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Domestic payment']")
    public WebElement domesticPaymentBtn;
    public PaymentsObjects clickDomesticPaymentButton(){
        wait(domesticPaymentBtn);
        clickOnElement(domesticPaymentBtn);
        return this;
    }

    @iOSXCUITFindBy(iOSClassChain = "**/XCUIElementTypeWindow[1]/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeOther[2]/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeTable/XCUIElementTypeCell[2]/XCUIElementTypeButton[1]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@resource-id='hr.asseco.android.jimba.cecro.atest:id/tvSourceAccount']")
    public WebElement sourceAccountField;
    public PaymentsObjects clickSourceAccountField(){
        wait(sourceAccountField);
        clickOnElement(sourceAccountField);
        return this;
    }

    @iOSXCUITFindBy(accessibility = "Source_Account")
    @AndroidFindBy(xpath = "//android.widget.EditText[@resource-id='hr.asseco.android.jimba.cecro.atest:id/deStartDate']")
    public WebElement startDateField;
    public PaymentsObjects clickStartDateField(){
        scrollToElement("down",startDateField);
        wait(startDateField);
        clickOnElement(startDateField);
        return this;
    }

    @iOSXCUITFindBy(accessibility = "Source_Account")
    @AndroidFindBy(xpath = "//android.widget.EditText[@resource-id='hr.asseco.android.jimba.cecro.atest:id/deEndDate']")
    public WebElement expireDateField;
    public PaymentsObjects clickExpireDateField(){
        scrollToElement("down",expireDateField);
        wait(expireDateField);
        clickOnElement(expireDateField);
        return this;
    }

    //@iOSXCUITFindBy(accessibility = "Source_Account")
    //@AndroidFindBy(xpath = "//android.widget.ImageView[@content-desc='Source account']")
    //public WebElement sourceAccountField;

    //public PaymentsObjects clickAndHoldSourceAccountField() {
      //  wait(sourceAccountField);

        // long click (2 sec)
        //Actions actions = new Actions(d);
        //actions.clickAndHold(sourceAccountField)
          //      .pause(Duration.ofSeconds(2))
            //    .release()
              //  .perform();

        //return this;
    //}

    //public PaymentsObjects selectAccount(String sourceAccount){
       // String account = prop.getProperty(sourceAccount);
       // clickOnElement(stringToElementByText(account));
       // return this;
   // }

    public PaymentsObjects selectAccount(String accountName){
        String account = prop.getProperty(accountName);  // Получаем аккаунт из проперти
        clickOnElement(stringToElementByText(account));  // Кликаем на элемент с текстом аккаунта
        return this;
    }


    @iOSXCUITFindBy(accessibility = "edit_destination_account")
    @AndroidFindBy(xpath = "//android.widget.EditText[contains(@resource-id,'edit_destination_account')]")
    public WebElement beneficiaryAccountField;
    public PaymentsObjects enterBeneficiaryAccount(String beneficiary){
        wait(beneficiaryAccountField);
        typeInProperty(beneficiaryAccountField,beneficiary);
        return this;
    }

    @iOSXCUITFindBy(accessibility = "edit_destination_account")
    @AndroidFindBy(xpath = "//android.widget.EditText[@resource-id='hr.asseco.android.jimba.cecro.atest:id/edit_template_name']")
    public WebElement templateNameField;
    public PaymentsObjects enterTemplateName(String template){
        wait(templateNameField);
        typeInProperty(templateNameField,template);
        return this;
    }

    @iOSXCUITFindBy(accessibility = "edt_filter")
    @AndroidFindBy(xpath = "//android.widget.EditText[@resource-id='hr.asseco.android.jimba.cecro.atest:id/edt_filter']")
    public WebElement beneficiarySearchField;
    public PaymentsObjects enterBeneficiarySearch(String beneficiary){
        sleep(5000);
        wait(beneficiarySearchField);
        typeInProperty(beneficiarySearchField,beneficiary);
        return this;
    }

    @iOSXCUITFindBy(accessibility = "edt_filter")
    @AndroidFindBy(xpath = "//android.widget.EditText[@resource-id='hr.asseco.android.jimba.cecro.atest:id/country_filter_nume_beneficiar']")
    public WebElement beneficiaryCountrySearchField;
    public PaymentsObjects enterBeneficiaryCountrySearch(String beneficiary){
        wait(beneficiaryCountrySearchField);
        typeInProperty(beneficiaryCountrySearchField,beneficiary);
        return this;
    }

    @iOSXCUITFindBy(accessibility = "edit_destination_account")
    @AndroidFindBy(xpath = "//android.widget.EditText[contains(@resource-id,'edit_destination_account')]")
    public WebElement beneficiaryAccountField1;
    public PaymentsObjects enterBeneficiaryAccount1(String beneficiary1){
        wait(beneficiaryAccountField1);
        typeInProperty(beneficiaryAccountField1,beneficiary1);
        return this;
    }

    @iOSXCUITFindBy(accessibility = "edit_recipient_account")
    @AndroidFindBy(xpath = "//android.widget.EditText[contains(@resource-id,'edit_recipient_account')]")
    public WebElement beneficiaryAccountField2;
    public PaymentsObjects enterBeneficiaryAccount2(String beneficiary2){
        wait(beneficiaryAccountField2);
        typeInProperty(beneficiaryAccountField2,beneficiary2);
        return this;
    }

    @iOSXCUITFindBy(accessibility = "edit_destination_account")
    @AndroidFindBy(xpath = "//android.widget.EditText[contains(@resource-id,'edit_destination_account')]")
    public WebElement verifyBeneficiaryAccountField;
    public PaymentsObjects verifyBeneficiaryAccount(String beneficiary){
        wait(verifyBeneficiaryAccountField);
        verifyTypedInProperty(verifyBeneficiaryAccountField,beneficiary);
        return this;
    }

    @iOSXCUITFindBy(accessibility = "edit_destination_account")
    @AndroidFindBy(xpath = "//android.widget.EditText[contains(@resource-id,'edit_destination_account')]")
    public WebElement verifyBeneficiaryAccountField1;
    public PaymentsObjects verifyBeneficiaryAccount1(String beneficiary1){
        wait(verifyBeneficiaryAccountField1);
        verifyTypedInProperty(verifyBeneficiaryAccountField1,beneficiary1);
        return this;
    }

    @iOSXCUITFindBy(accessibility = "edit_recipient_name")
    @AndroidFindBy(xpath = "//android.widget.EditText[contains(@resource-id,'edit_recipient_name')]")
    public WebElement beneficiaryNameField;
    public PaymentsObjects enterBeneficiaryName(String beneficiary){
        wait(beneficiaryNameField);
        typeInProperty(beneficiaryNameField,beneficiary);
        return this;
    }

    @iOSXCUITFindBy(accessibility = "edit_recipient_name")
    @AndroidFindBy(xpath = "//android.widget.EditText[contains(@resource-id,'edit_recipient_name')]")
    public WebElement beneficiaryNameField1;
    public PaymentsObjects enterBeneficiaryName1(String beneficiary1){
        wait(beneficiaryNameField1);
        typeInProperty(beneficiaryNameField1,beneficiary1);
        return this;
    }

    @iOSXCUITFindBy(accessibility = "edit_recipient_name")
    @AndroidFindBy(xpath = "//android.widget.EditText[@resource-id='hr.asseco.android.jimba.cecro.atest:id/edit_recipient_name']")
    public WebElement beneficiaryNameField2;
    public PaymentsObjects enterBeneficiaryName2(String beneficiary2){
        wait(beneficiaryNameField2);
        typeInProperty(beneficiaryNameField2,beneficiary2);
        return this;
    }

    @iOSXCUITFindBy(accessibility = "edit_recipient_name")
    @AndroidFindBy(xpath = "//android.widget.EditText[contains(@resource-id,'edit_recipient_name')]")
    public WebElement verifyBeneficiaryNameField;
    public PaymentsObjects verifyBeneficiaryName(String beneficiary){
        wait(verifyBeneficiaryNameField);
        verifyTypedInProperty(verifyBeneficiaryNameField,beneficiary);
        return this;
    }

    @iOSXCUITFindBy(accessibility = "edit_recipient_name")
    @AndroidFindBy(xpath = "//android.widget.EditText[contains(@resource-id,'edit_recipient_name')]")
    public WebElement verifyBeneficiaryNameField1;
    public PaymentsObjects verifyBeneficiaryName1(String beneficiary1){
        wait(verifyBeneficiaryNameField1);
        verifyTypedInProperty(verifyBeneficiaryNameField1,beneficiary1);
        return this;
    }

    @iOSXCUITFindBy(accessibility = "button_beneficiary_search")
    @AndroidFindBy(xpath = "//android.widget.ImageView[@resource-id='hr.asseco.android.jimba.cecro.atest:id/button_beneficiary_search']")
    public WebElement searchBeneficiaryBtn;
    public PaymentsObjects clickBeneficiarySearchButton(){
        wait(searchBeneficiaryBtn);
        clickOnElement(searchBeneficiaryBtn);
        return this;
    }

    @iOSXCUITFindBy(accessibility = "button_beneficiary_search")
    @AndroidFindBy(xpath = "//android.widget.ImageButton[@resource-id='hr.asseco.android.jimba.cecro.atest:id/button_swift_search']")
    public WebElement searchSwiftCodeBtn;
    public PaymentsObjects clickSwiftCodeSearchButton(){
        wait(searchSwiftCodeBtn);
        clickOnElement(searchSwiftCodeBtn);
        return this;
    }

    @iOSXCUITFindBy(accessibility = "button_beneficiary_search")
    @AndroidFindBy(xpath = "//android.widget.EditText[@resource-id='hr.asseco.android.jimba.cecro.atest:id/edit_destination_account']")
    public WebElement searchBeneficiaryBtn1;
    public PaymentsObjects clickBeneficiarySearchButton1(){
        wait(searchBeneficiaryBtn1);
        clickOnElement(searchBeneficiaryBtn1);
        return this;
    }


    @iOSXCUITFindBy(accessibility = "button_template")
    @AndroidFindBy(xpath = "//android.widget.ImageButton[@resource-id='hr.asseco.android.jimba.cecro.atest:id/button_template']")
    public WebElement sourceAccountBtn;
    public PaymentsObjects clickSourceAccountButton(){
        wait(sourceAccountBtn);
        clickOnElement(sourceAccountBtn);
        return this;
    }

    public PaymentsObjects selectBeneficiary(String beneficiary){
        String ben = prop.getProperty(beneficiary);
        clickOnElement(stringToElementByText(ben));
        return this;
    }

    @iOSXCUITFindBy(accessibility = "CONTINUE")
    @AndroidFindBy(xpath = "//android.widget.Button[contains(@resource-id,'button_continue')]")
    public WebElement continueBtn;
    public PaymentsObjects clickContinue(){
        sleep(5000);
        scrollToElement("down",continueBtn);
        clickOnElement(continueBtn);
        return this;
    }

    @iOSXCUITFindBy(accessibility = "CONTINUE")
    @AndroidFindBy(xpath = "//android.widget.Button[@resource-id='hr.asseco.android.jimba.cecro.atest:id/button_search']")
    public WebElement searchBtn;
    public PaymentsObjects clickSearch(){
        clickOnElement(searchBtn);
        return this;
    }

    @iOSXCUITFindBy(accessibility = "Cancel")
    @AndroidFindBy(xpath = "//android.widget.Button[contains(@resource-id,'button_close')]")
    public WebElement cancelBtn;
    public PaymentsObjects clickCancel(){
        scrollToElement("down",cancelBtn);
        clickOnElement(cancelBtn);
        return this;
    }

    @iOSXCUITFindBy(accessibility = "CANCEL")
    @AndroidFindBy(xpath = "//android.widget.Button[@resource-id='hr.asseco.android.jimba.cecro.atest:id/btn_cancel']")
    public WebElement cancelBtn1;
    public PaymentsObjects clickCancel1(){
        clickOnElement(cancelBtn1);
        return this;
    }

    @iOSXCUITFindBy(accessibility = "CANCEL")
    @AndroidFindBy(xpath = "//android.widget.TextView[@resource-id='hr.asseco.android.jimba.cecro.atest:id/btn_cancel']")
    public WebElement cancelUrgentBtn;
    public PaymentsObjects clickCancelUrgent(){
        clickOnElement(cancelUrgentBtn);
        return this;
    }

    @iOSXCUITFindBy(accessibility = "CANCEL")
    @AndroidFindBy(xpath = "//android.widget.TextView[@resource-id='hr.asseco.android.jimba.cecro.atest:id/btn_confirm']")
    public WebElement continueUrgentBtn;
    public PaymentsObjects clickContinueUrgent(){
        clickOnElement(continueUrgentBtn);
        return this;
    }


    @iOSXCUITFindBy(iOSClassChain = "**/XCUIElementTypeButton[`name == 'i'`][2]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@resource-id='hr.asseco.android.jimba.cecro.atest:id/payment_domestic_info']")
    public WebElement paymentDomesticInfoBtn;
    public PaymentsObjects clickPaymentDomesticInfo(){
        clickOnElement(paymentDomesticInfoBtn);
        return this;
    }

    @iOSXCUITFindBy(accessibility = "PaymentDomesticInfo")
    @AndroidFindBy(xpath = "//android.widget.TextView[@resource-id='hr.asseco.android.jimba.cecro.atest:id/payment_treasury_info']")
    public WebElement paymentTreasuryInfoBtn;
    public PaymentsObjects clickPaymentTreasuryInfo(){
        clickOnElement(paymentTreasuryInfoBtn);
        return this;
    }

    @iOSXCUITFindBy(accessibility = "PaymentDomesticInfo")
    @AndroidFindBy(xpath = "//android.widget.TextView[@resource-id='hr.asseco.android.jimba.cecro.atest:id/infoIcon']")
    public WebElement limitHoursInfoBtn;
    public PaymentsObjects clickLimitHoursInfo(){
        clickOnElement(limitHoursInfoBtn);
        return this;
    }

    @iOSXCUITFindBy(accessibility = "PaymentDomesticInfo")
    @AndroidFindBy(xpath = "//android.widget.TextView[@resource-id='hr.asseco.android.jimba.cecro.atest:id/urgentInfo']")
    public WebElement urgentInfoBtn;
    public PaymentsObjects clickUrgentInfo(){
        clickOnElement(urgentInfoBtn);
        return this;
    }

    @iOSXCUITFindBy(accessibility = "PaymentDomesticInfo")
    @AndroidFindBy(xpath = "//android.widget.TextView[@resource-id='hr.asseco.android.jimba.cecro.atest:id/payment_own_accounts_info']")
    public WebElement paymentOwnAccInfoBtn;
    public PaymentsObjects clickPaymentOwnAccInfo(){
        clickOnElement(paymentOwnAccInfoBtn);
        return this;
    }


    @iOSXCUITFindBy(accessibility = "DomesticUrgentInfo")
    @AndroidFindBy(xpath = "//android.widget.TextView[@resource-id='hr.asseco.android.jimba.cecro.atest:id/domestic_urgent_info']")
    public WebElement domesticUrgentInfoBtn;
    public PaymentsObjects clickDomesticUrgentInfo(){
        clickOnElement(domesticUrgentInfoBtn);
        return this;
    }

    @iOSXCUITFindBy(accessibility = "DomesticUrgentInfo")
    @AndroidFindBy(xpath = "//android.widget.TextView[@resource-id='hr.asseco.android.jimba.cecro.atest:id/commissionInfoIcon']")
    public WebElement commissionInfoBtn;
    public PaymentsObjects clickCommissionInfo(){
        scrollToElement("down",commissionInfoBtn);
        clickOnElement(commissionInfoBtn);
        return this;
    }

    @iOSXCUITFindBy(accessibility = "DomesticUrgentInfo")
    @AndroidFindBy(xpath = "//android.widget.TextView[@resource-id='hr.asseco.android.jimba.cecro.atest:id/abaInfoIcon']")
    public WebElement abaInfoBtn;
    public PaymentsObjects clickAbaInfo(){
        scrollToElement("down",abaInfoBtn);
        clickOnElement(abaInfoBtn);
        return this;
    }

    @iOSXCUITFindBy(accessibility = "OK")
    @AndroidFindBy(xpath = "//android.widget.Button[@resource-id='hr.asseco.android.jimba.cecro.atest:id/hintBtnOk']")
    public WebElement hintOkBtn;
    public PaymentsObjects clickHintOk(){
        clickOnElement(hintOkBtn);
        return this;
    }

    @iOSXCUITFindBy(accessibility = "HintOk")
    @AndroidFindBy(xpath = "//android.widget.Button[@resource-id='hr.asseco.android.jimba.cecro.atest:id/buttonDismiss']")
    public WebElement hintOkBtn1;
    public PaymentsObjects clickHintOk1(){
        clickOnElement(hintOkBtn1);
        return this;
    }

    @iOSXCUITFindBy(accessibility = "HintOk")
    @AndroidFindBy(xpath = "//android.widget.Switch[@resource-id='hr.asseco.android.jimba.cecro.atest:id/check_urgent']")
    public WebElement urgentBtn;
    public PaymentsObjects clickUrgent(){
        clickOnElement(urgentBtn);
        return this;
    }

    @iOSXCUITFindBy(iOSClassChain = "**/XCUIElementTypeButton[`name == 'i'`][1]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@resource-id='hr.asseco.android.jimba.cecro.atest:id/instant_payment_info']")
    public WebElement instantPaymentInfoBtn;
    public PaymentsObjects clickInstantPaymentInfo(){
        clickOnElement(instantPaymentInfoBtn);
        return this;
    }

    @iOSXCUITFindBy(accessibility = "edit_amount")
    @AndroidFindBy(xpath = "//android.widget.EditText[contains(@resource-id,'edit_amount')]")
    public WebElement amountField;
    public PaymentsObjects enterAmount(String amount){
        wait(amountField);
        typeInProperty(amountField,amount);
        return this;
    }

    @iOSXCUITFindBy(accessibility = "edit_amount")
    @AndroidFindBy(xpath = "//android.widget.EditText[contains(@resource-id,'edit_amount')]")
    public WebElement verifyAmountField;
    public PaymentsObjects verifyAmount(String amount){
        wait(verifyAmountField);
        typeInProperty(verifyAmountField,amount);
        return this;
    }

    @iOSXCUITFindBy(accessibility = "edit_description")
    @AndroidFindBy(xpath = "//android.widget.EditText[contains(@resource-id,'edit_description')]")
    public WebElement descriptionField;
    public PaymentsObjects enterDescription(String description){
        wait(descriptionField);
        typeInProperty(descriptionField,description);
        return this;
    }

    @iOSXCUITFindBy(accessibility = "edit_description")
    @AndroidFindBy(xpath = "//android.widget.EditText[contains(@resource-id,'edit_description')]")
    public WebElement verifyDescriptionField;
    public PaymentsObjects verifyDescription(String description){
        wait(verifyDescriptionField);
        typeInProperty(verifyDescriptionField,description);
        return this;
    }

    @iOSXCUITFindBy(accessibility = "PAY")
    @AndroidFindBy(xpath = "//android.widget.Button[contains(@resource-id,'button_pay')]")
    public WebElement payBtn;
    public PaymentsObjects clickPay(){
        scrollToElement("down",payBtn);
        clickOnElement(payBtn);
        return this;
    }

    @iOSXCUITFindBy(accessibility = "OK")
    @AndroidFindBy(xpath = "//android.widget.Button[@text='OK']")
    public WebElement okBtn;
    public PaymentsObjects clickOk(){
        scrollToElement("down",okBtn);
        clickOnElement(okBtn);
        return this;
    }

    @iOSXCUITFindBy(accessibility = "OK")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='OK']")
    public WebElement okBtnInfo;
    public PaymentsObjects clickOkInfo(){
        sleep(10000);
        scrollToElement("down",okBtnInfo);
        clickOnElement(okBtnInfo);
        return this;
    }

    @iOSXCUITFindBy(accessibility = "title")
    @AndroidFindBy(id = "hr.asseco.android.jimba.cecro.atest:id/img_status")
    public WebElement informationScreen;
    public PaymentsObjects verifyInformationScreen(){
        wait(informationScreen);
        return this;
    }

    @iOSXCUITFindBy(accessibility = "dashboard")
    @AndroidFindBy(id = "hr.asseco.android.jimba.cecro.atest:id/nav_dashboard")
    public WebElement dashboardBtn;
    public PaymentsObjects clickDashboardButton(){
        sleep(5000);
        wait(dashboardBtn);
        clickOnElement(dashboardBtn);
        return this;
    }

    //@iOSXCUITFindBy(accessibility = "payments")
    @AndroidFindBy(xpath = "//android.widget.TextView[@resource-id='hr.asseco.android.jimba.cecro.atest:id/text_menu' and @text='Payments']")
    public WebElement paymentsBtnOnBurger;
    public PaymentsObjects clickPaymentsButtonOnBurger(){
        wait(paymentsBtnOnBurger);
        clickOnElement(paymentsBtnOnBurger);
        clickOnElement(paymentsBtnOnBurger);
        return this;
    }

    @iOSXCUITFindBy(accessibility = "Transfer Between Own Accounts")
    @AndroidFindBy(xpath = "//android.widget.TextView[@resource-id='hr.asseco.android.jimba.cecro.atest:id/text_submenu' and @text='Transfer Between Own Accounts']")
    public WebElement tboaBtn;
    public PaymentsObjects clickTboaButton(){
        wait(tboaBtn);
        clickOnElement(tboaBtn);
        return this;
    }

    @iOSXCUITFindBy(accessibility = "title")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Transfer between own accounts']")
    public WebElement transferBetweenOwnAccountsTitle;
    public PaymentsObjects verifyTransferBetweenOwnAccountsTitle(){
        wait(transferBetweenOwnAccountsTitle);
        return this;
    }

    @iOSXCUITFindBy(accessibility = "Destination_Account")
    @AndroidFindBy(xpath = "//android.widget.TextView[@resource-id='hr.asseco.android.jimba.cecro.atest:id/tvDestAccount']")
    public WebElement destinationAccountField;
    public PaymentsObjects clickDestinationAccountField(){
        wait(destinationAccountField);
        clickOnElement(destinationAccountField);
        return this;
    }

    @iOSXCUITFindBy(accessibility = "TREASURY PAYMENT")
    @AndroidFindBy(xpath = "//android.widget.TextView[@resource-id='hr.asseco.android.jimba.cecro.atest:id/text_submenu' and @text='Treasury payment']")
    public WebElement treasuryPaymentBtn;
    public PaymentsObjects clickTreasuryPaymentButton(){
        wait(treasuryPaymentBtn);
        clickOnElement(treasuryPaymentBtn);
        return this;
    }

    @iOSXCUITFindBy(accessibility = "edit_beneficiary_fiscal_code")
    @AndroidFindBy(xpath = "//android.widget.EditText[contains(@resource-id,'edit_beneficiary_fiscal_code')]")
    public WebElement cnpField;
    public PaymentsObjects enterCnp(String cnp){
        wait(cnpField);
        typeInProperty(cnpField,cnp);
        return this;
    }

    @iOSXCUITFindBy(accessibility = "Foreign PAYMENT")
    @AndroidFindBy(xpath = "//android.widget.TextView[@resource-id='hr.asseco.android.jimba.cecro.atest:id/text_submenu' and @text='Foreign payment']")
    public WebElement foreignPaymentBtn;
    public PaymentsObjects clickForeignPaymentButton(){
        wait(foreignPaymentBtn);
        clickOnElement(foreignPaymentBtn);
        return this;
    }

    @iOSXCUITFindBy(accessibility = "edit_recipient_address")
    @AndroidFindBy(xpath = "//android.widget.EditText[contains(@resource-id,'edit_recipient_address')]")
    public WebElement beneficiaryAddressField;
    public PaymentsObjects enterBeneficiaryAddress(String beneficiaryAddress){
        wait(beneficiaryAddressField);
        typeInProperty(beneficiaryAddressField,beneficiaryAddress);
        return this;
    }

    @iOSXCUITFindBy(accessibility = "edit_swift_code")
    @AndroidFindBy(xpath = "//android.widget.EditText[contains(@resource-id,'edit_swift_code')]")
    public WebElement swiftField;
    public PaymentsObjects enterSwift(String swift){
        wait(swiftField);
        typeInProperty(swiftField,swift);
        return this;
    }

    @iOSXCUITFindBy(accessibility = "edit_swift_code")
    @AndroidFindBy(xpath = "//android.widget.EditText[@resource-id='hr.asseco.android.jimba.cecro.atest:id/edit_bank_city']")
    public WebElement cityField;
    public PaymentsObjects enterCity(String city){
        wait(cityField);
        typeInProperty(cityField,city);
        return this;
    }

    @iOSXCUITFindBy(accessibility = "edit_bank_name")
    @AndroidFindBy(xpath = "//android.widget.EditText[contains(@resource-id,'edit_bank_name')]")
    public WebElement bankNameField;
    public PaymentsObjects enterBankName(String bankName){
        wait(bankNameField);
        typeInProperty(bankNameField,bankName);
        return this;
    }

    @iOSXCUITFindBy(accessibility = "edit_bank_address")
    @AndroidFindBy(xpath = "//android.widget.EditText[contains(@resource-id,'edit_bank_address')]")
    public WebElement bankAddressField;
    public PaymentsObjects enterBankAddress(String bankAddress){
        scrollToElement("down",bankAddressField);
        wait(bankAddressField);
        typeInProperty(bankAddressField,bankAddress);
        return this;
    }

    @iOSXCUITFindBy(accessibility = "Utilities PAYMENT")
    @AndroidFindBy(xpath = "//android.widget.TextView[@resource-id='hr.asseco.android.jimba.cecro.atest:id/text_submenu' and @text='Utilities payment']")
    public WebElement utilitiesPaymentBtn;
    public PaymentsObjects clickUtilitiesPaymentButton(){
        wait(utilitiesPaymentBtn);
        clickOnElement(utilitiesPaymentBtn);
        return this;
    }

    @iOSXCUITFindBy(accessibility = "spinner_recipient")
    @AndroidFindBy(xpath = "//android.widget.TextView[@resource-id='hr.asseco.android.jimba.cecro.atest:id/text_spinner']")
    public WebElement beneficiaryNameFieldClick;
    public PaymentsObjects clickBeneficiaryNameField(){
        wait(beneficiaryNameFieldClick);
        clickOnElement(beneficiaryNameFieldClick);
        return this;
    }

    public PaymentsObjects selectBeneficiaryName(String beneficiaryName){
        String beneficiaryN = prop.getProperty(beneficiaryName);  // Получаем аккаунт из проперти
        clickOnElement(stringToElementByText(beneficiaryN));  // Кликаем на элемент с текстом аккаунта
        return this;
    }

    @iOSXCUITFindBy(accessibility = "edit_text_1")
    @AndroidFindBy(xpath = "//android.widget.EditText[contains(@resource-id,'edit_text_1')]")
    public WebElement codClientField;
    public PaymentsObjects enterCodClient(String codClient){
        wait(codClientField);
        typeInProperty(codClientField,codClient);
        return this;
    }

    @iOSXCUITFindBy(accessibility = "edit_text_2")
    @AndroidFindBy(xpath = "//android.widget.EditText[contains(@resource-id,'edit_text_2')]")
    public WebElement nrFacturaField;
    public PaymentsObjects enterNrFactura(String nrFactura){
        wait(nrFacturaField);
        typeInProperty(nrFacturaField,nrFactura);
        return this;
    }

    @iOSXCUITFindBy(accessibility = "edit_text_3")
    @AndroidFindBy(xpath = "//android.widget.EditText[contains(@resource-id,'edit_text_3')]")
    public WebElement nrTelefonAbonatField;
    public PaymentsObjects enterNrTelefonAbonat(String nrTelefonAbonat){
        wait(nrTelefonAbonatField);
        typeInProperty(nrTelefonAbonatField,nrTelefonAbonat);
        return this;
    }

    @iOSXCUITFindBy(accessibility = "Payment by barcode scanning")
    @AndroidFindBy(xpath = "//android.widget.TextView[@resource-id='hr.asseco.android.jimba.cecro.atest:id/text_submenu' and @text='Payment by barcode scanning']")
    public WebElement paymentByBarcodeScanningBtn;
    public PaymentsObjects clickPaymentByBarcodeScanningButton(){
        wait(paymentByBarcodeScanningBtn);
        clickOnElement(paymentByBarcodeScanningBtn);
        return this;
    }

    @iOSXCUITFindBy(accessibility = "SCAN")
    @AndroidFindBy(xpath = "//android.widget.Button[contains(@resource-id,'button_continue')]")
    public WebElement scanBtn;
    public PaymentsObjects clickScan(){
        scrollToElement("down",scanBtn);
        clickOnElement(scanBtn);
        return this;
    }

    public PaymentsObjects scanBarcode(){
        sleep(5000);
        return this;
    }

    @iOSXCUITFindBy(accessibility = "Vignettes and Fetesti bridge fee")
    @AndroidFindBy(xpath = "//android.widget.TextView[@resource-id='hr.asseco.android.jimba.cecro.atest:id/text_submenu' and @text='Vignettes and Fetesti bridge fee']")
    public WebElement vignettesAndFetestiBridgeFeeBtn;
    public PaymentsObjects clickVignettesAndFetestiBridgeFeeButton(){
        wait(vignettesAndFetestiBridgeFeeBtn);
        clickOnElement(vignettesAndFetestiBridgeFeeBtn);
        return this;
    }

    @iOSXCUITFindBy(accessibility = "buy_button")
    @AndroidFindBy(xpath = "//android.widget.Button[contains(@resource-id,'buy_button')]")
    public WebElement buyBtn;
    public PaymentsObjects clickBuy(){
        clickOnElement(buyBtn);
        return this;
    }

    @iOSXCUITFindBy(accessibility = "buy_button")
    @AndroidFindBy(xpath = "//android.widget.Button[contains(@resource-id,'buy_button')]")
    public WebElement romanianEvignetteBtn;
    public PaymentsObjects clickRomanianEvignette(){
        clickOnElement(romanianEvignetteBtn);
        return this;
    }

    @iOSXCUITFindBy(accessibility = "history_button")
    @AndroidFindBy(xpath = "//android.widget.Button[contains(@resource-id,'history_button')]")
    public WebElement seeHistoryBtn;
    public PaymentsObjects clickSeeHistory(){
        clickOnElement(seeHistoryBtn);
        return this;
    }

    @iOSXCUITFindBy(accessibility = "spinner_type")
    @AndroidFindBy(xpath = "//android.widget.TextView[@resource-id='hr.asseco.android.jimba.cecro.atest:id/spinner_type']")
    public WebElement selectTheProductField;
    public PaymentsObjects clickSelectTheProductField(){
        wait(selectTheProductField);
        clickOnElement(selectTheProductField);
        return this;
    }

    @iOSXCUITFindBy(accessibility = "spinner_type")
    @AndroidFindBy(xpath = "//android.widget.LinearLayout[@resource-id='hr.asseco.android.jimba.cecro.atest:id/text_account_name_and_hide_account']/android.widget.LinearLayout[1]")
    public WebElement firstTemplateField;
    public PaymentsObjects clickFirstTemplateField(){
        clickOnElement(firstTemplateField);
        return this;
    }

    @iOSXCUITFindBy(accessibility = "spinner_type")
    @AndroidFindBy(xpath = "//android.widget.LinearLayout[@resource-id='hr.asseco.android.jimba.cecro.atest:id/text_account_name_and_hide_account']/android.widget.RelativeLayout")
    public WebElement firstBeneficiaryField;
    public PaymentsObjects clickFirstBeneficiaryField(){
        clickOnElement(firstBeneficiaryField);
        return this;
    }

    @iOSXCUITFindBy(accessibility = "spinner_type")
    @AndroidFindBy(xpath = "//android.widget.RelativeLayout[@resource-id='hr.asseco.android.jimba.cecro.atest:id/account_statement_item']")
    public WebElement firstCountryField;
    public PaymentsObjects clickFirstCountryField(){
        clickOnElement(firstCountryField);
        return this;
    }

    @iOSXCUITFindBy(accessibility = "spinner_type")
    @AndroidFindBy(xpath = "//android.widget.LinearLayout[@resource-id='hr.asseco.android.jimba.cecro.atest:id/transactionView']")
    public WebElement firstBankField;
    public PaymentsObjects clickFirstBankField(){
        clickOnElement(firstBankField);
        return this;
    }

    @iOSXCUITFindBy(accessibility = "spinner_type")
    @AndroidFindBy(xpath = "//android.widget.Spinner[@resource-id='hr.asseco.android.jimba.cecro.atest:id/spinner_recipient_country']")
    public WebElement beneficiaryCountryField;
    public PaymentsObjects clickBeneficiaryCountryField(){
        clickOnElement(beneficiaryCountryField);
        return this;
    }

    @iOSXCUITFindBy(accessibility = "spinner_type")
    @AndroidFindBy(xpath = "//android.widget.Spinner[@resource-id='hr.asseco.android.jimba.cecro.atest:id/spinner_bank_country']")
    public WebElement beneficiaryCountryField1;
    public PaymentsObjects clickBeneficiaryCountryField1(){
        clickOnElement(beneficiaryCountryField1);
        return this;
    }

    @iOSXCUITFindBy(accessibility = "spinner_type")
    @AndroidFindBy(xpath = "//android.widget.Spinner[@resource-id='hr.asseco.android.jimba.cecro.atest:id/spinner_bank_country']")
    public WebElement bankCountryField;
    public PaymentsObjects clickBankCountryField(){
        scrollToElement("down",bankCountryField);
        clickOnElement(bankCountryField);
        return this;
    }

    @iOSXCUITFindBy(accessibility = "spinner_type")
    @AndroidFindBy(xpath = "//android.widget.Spinner[@resource-id='hr.asseco.android.jimba.cecro.atest:id/spinner_commission']")
    public WebElement commissionTypeField;
    public PaymentsObjects clickCommissionTypeField(){
        scrollToElement("down",commissionTypeField);
        clickOnElement(commissionTypeField);
        return this;
    }

    @iOSXCUITFindBy(accessibility = "spinner_type")
    @AndroidFindBy(xpath = "//android.widget.TextView[@resource-id='hr.asseco.android.jimba.cecro.atest:id/text_spinner' and @text='SHA']")
    public WebElement shaField;
    public PaymentsObjects clickShaField(){
        clickOnElement(shaField);
        return this;
    }

    @iOSXCUITFindBy(accessibility = "spinner_type")
    @AndroidFindBy(xpath = "//android.widget.TextView[@resource-id='hr.asseco.android.jimba.cecro.atest:id/text_spinner' and @text='Bridge toll']")
    public WebElement bridgeTollField;
    public PaymentsObjects clickBridgeTollField(){
        wait(bridgeTollField);
        clickOnElement(bridgeTollField);
        return this;
    }

    @iOSXCUITFindBy(accessibility = "spinner_type")
    @AndroidFindBy(xpath = "//android.widget.TextView[@resource-id='hr.asseco.android.jimba.cecro.atest:id/text_spinner' and @text='Hu-vignette']")
    public WebElement huVignetteField;
    public PaymentsObjects clickHuVignetteField(){
        wait(huVignetteField);
        clickOnElement(huVignetteField);
        return this;
    }

    @iOSXCUITFindBy(accessibility = "spinner_type")
    @AndroidFindBy(xpath = "//android.widget.TextView[@resource-id='hr.asseco.android.jimba.cecro.atest:id/text_spinner' and @text='Ro-vignette']")
    public WebElement roVignetteField;
    public PaymentsObjects clickRoVignetteField(){
        wait(roVignetteField);
        clickOnElement(roVignetteField);
        return this;
    }

    @iOSXCUITFindBy(accessibility = "spinner_type")
    @AndroidFindBy(xpath = "(//android.widget.LinearLayout[@resource-id='hr.asseco.android.jimba.cecro.atest:id/layoutExpand'])[1]/android.widget.RelativeLayout")
    public WebElement regNumberField;
    public PaymentsObjects clickRegNumberField(){
        wait(regNumberField);
        clickOnElement(regNumberField);
        return this;
    }

    @iOSXCUITFindBy(accessibility = "history_button")
    @AndroidFindBy(xpath = "//android.widget.Button[@resource-id='hr.asseco.android.jimba.cecro.atest:id/img_pdf_download']")
    public WebElement downloadPdfBtn;
    public PaymentsObjects clickDownloadPdf(){
        clickOnElement(downloadPdfBtn);
        return this;
    }

    @iOSXCUITFindBy(accessibility = "history_button")
    @AndroidFindBy(xpath = "//android.widget.Button[@resource-id='hr.asseco.android.jimba.cecro.atest:id/button_pdf_download']")
    public WebElement downloadPdfBtn2;
    public PaymentsObjects clickDownloadPdf2(){
        clickOnElement(downloadPdfBtn2);
        return this;
    }

    @iOSXCUITFindBy(accessibility = "history_button")
    @AndroidFindBy(xpath = "//android.widget.Button[@resource-id='hr.asseco.android.jimba.cecro.atest:id/btnRepaySchedule']")
    public WebElement repayScheduleBtn;
    public PaymentsObjects clickRepaySchedule(){
        clickOnElement(repayScheduleBtn);
        return this;
    }

    @iOSXCUITFindBy(accessibility = "history_button")
    @AndroidFindBy(xpath = "//android.widget.Button[@resource-id='hr.asseco.android.jimba.cecro.atest:id/button_save_as_template']")
    public WebElement saveTemplateBtn;
    public PaymentsObjects clickSaveTemplate(){
        clickOnElement(saveTemplateBtn);
        return this;
    }

    @iOSXCUITFindBy(accessibility = "history_button")
    @AndroidFindBy(xpath = "//android.widget.Button[@resource-id='hr.asseco.android.jimba.cecro.atest:id/btn_confirm']")
    public WebElement saveBtn;
    public PaymentsObjects clickSave(){
        clickOnElement(saveBtn);
        return this;
    }

    @iOSXCUITFindBy(accessibility = "OK")
    @AndroidFindBy(xpath = "//android.widget.ImageButton[@content-desc='Navigate up']")
    public WebElement leftArrowBtn;
    public PaymentsObjects clickLeftArrow(){
        sleep(5000);
        clickOnElement(leftArrowBtn);
        return this;
    }

    @iOSXCUITFindBy(accessibility = "OK")
    @AndroidFindBy(xpath = "//android.widget.ImageView[@resource-id='hr.asseco.android.jimba.cecro.atest:id/icon']")
    public WebElement leftArrowBtn2;
    public PaymentsObjects clickLeftArrow2(){
        sleep(10000);
        clickOnElement(leftArrowBtn2);
        return this;
    }

    @iOSXCUITFindBy(accessibility = "Direct debit")
    @AndroidFindBy(xpath = "//android.widget.TextView[@resource-id='hr.asseco.android.jimba.cecro.atest:id/text_submenu' and @text='Direct debit']")
    public WebElement directDebitBtn;
    public PaymentsObjects clickDirectDebitButton(){
        wait(directDebitBtn);
        clickOnElement(directDebitBtn);
        return this;
    }

    @iOSXCUITFindBy(accessibility = "add_mandate")
    @AndroidFindBy(xpath = "//android.widget.TextView[@resource-id='hr.asseco.android.jimba.cecro.atest:id/tvAddMandate']")
    public WebElement addMandateBtn;
    public PaymentsObjects clickAddMandate(){
        sleep(23000);
        scrollToElement("down",addMandateBtn);
        clickOnElement(addMandateBtn);
        return this;
    }

    @iOSXCUITFindBy(accessibility = "add_mandate")
    @AndroidFindBy(xpath = "//android.widget.Button[@resource-id='android:id/button2']")
    public WebElement cancel2Btn;
    public PaymentsObjects clickCancel2(){
        clickOnElement(cancel2Btn);
        return this;
    }

    @iOSXCUITFindBy(accessibility = "add_mandate")
    @AndroidFindBy(xpath = "//android.widget.Button[@resource-id='android:id/button1']")
    public WebElement ok1Btn;
    public PaymentsObjects clickOk1(){
        clickOnElement(ok1Btn);
        return this;
    }

    @iOSXCUITFindBy(accessibility = "edit_text_1")
    @AndroidFindBy(xpath = "//android.widget.EditText[@resource-id='hr.asseco.android.jimba.cecro.atest:id/etCustomerCode']")
    public WebElement customerCodField;
    public PaymentsObjects enterCustomerCod(String customerCod){
        scrollToElement("down",customerCodField);
        wait(customerCodField);
        typeInProperty(customerCodField,customerCod);
        return this;
    }


    @iOSXCUITFindBy(accessibility = "edit_text_1")
    @AndroidFindBy(xpath = "//android.widget.EditText[@resource-id='hr.asseco.android.jimba.cecro.atest:id/etMaxAmount']")
    public WebElement maxAmountField;
    public PaymentsObjects enterMaxAmount(String maxAmount){
        scrollToElement("down",maxAmountField);
        wait(maxAmountField);
        typeInProperty(maxAmountField,maxAmount);
        return this;
    }

    @iOSXCUITFindBy(accessibility = "add_mandate")
    @AndroidFindBy(xpath = "//android.widget.Switch[@resource-id='hr.asseco.android.jimba.cecro.atest:id/scTerms']")
    public WebElement iAgreeBtn;
    public PaymentsObjects clickIAgree(){
        scrollToElement("down",iAgreeBtn);
        clickOnElement(iAgreeBtn);
        return this;
    }

    @iOSXCUITFindBy(accessibility = "add_mandate")
    @AndroidFindBy(xpath = "//android.widget.Switch[@resource-id='hr.asseco.android.jimba.cecro.atest:id/scExpireDate']")
    public WebElement unlimitedBtn;
    public PaymentsObjects clickUnlimited(){
        scrollToElement("down",unlimitedBtn);
        clickOnElement(unlimitedBtn);
        return this;
    }

    @iOSXCUITFindBy(accessibility = "PAY")
    @AndroidFindBy(xpath = "//android.widget.Button[@resource-id='hr.asseco.android.jimba.cecro.atest:id/btnContinue']")
    public WebElement continue1Btn;
    public PaymentsObjects clickContinue1(){
        scrollToElement("down",continue1Btn);
        clickOnElement(continue1Btn);
        return this;
    }

    @iOSXCUITFindBy(accessibility = "OK")
    @AndroidFindBy(xpath = "//android.widget.TextView[@resource-id='hr.asseco.android.jimba.cecro.atest:id/btn_confirm']")
    public WebElement okInfoScreenBtn1;
    public PaymentsObjects clickOkInfoScreen1(){
        sleep(10000);
        scrollToElement("down",okInfoScreenBtn1);
        clickOnElement(okInfoScreenBtn1);
        return this;
    }

    @iOSXCUITFindBy(accessibility = "spinner_recipient")
    @AndroidFindBy(xpath = "//android.widget.TextView[@resource-id='hr.asseco.android.jimba.cecro.atest:id/tvBeneficiaries']")
    public WebElement beneficiaryNameField1Click;
    public PaymentsObjects clickBeneficiaryNameField1(){
        wait(beneficiaryNameField1Click);
        clickOnElement(beneficiaryNameField1Click);
        return this;
    }

    @iOSXCUITFindBy(accessibility = "Confirm")
    @AndroidFindBy(xpath = "//android.widget.Button[@resource-id='hr.asseco.android.jimba.cecro.atest:id/btnConfirm']")
    public WebElement confirmBtn;
    public PaymentsObjects clickConfirm(){
        scrollToElement("down",confirmBtn);
        clickOnElement(confirmBtn);
        return this;
    }

    @iOSXCUITFindBy(accessibility = "title")
    @AndroidFindBy(id = "//android.widget.Button[@resource-id='hr.asseco.android.jimba.cecro.atest:id/btnStatus']")
    public WebElement informationScreen1;
    public PaymentsObjects verifyInformationScreen1(){
        wait(informationScreen1);
        return this;
    }

    @iOSXCUITFindBy(accessibility = "spinner_type")
    @AndroidFindBy(xpath = "(//android.widget.ImageButton[@resource-id='hr.asseco.android.jimba.cecro.atest:id/imgExpandCollapse'])[1]")
    public WebElement firstMandateField;
    public PaymentsObjects clickFirstMandateField(){
        sleep(10000);
        wait(firstMandateField);
        clickOnElement(firstMandateField);
        return this;
    }

    @iOSXCUITFindBy(accessibility = "history_button")
    @AndroidFindBy(xpath = "//android.widget.Button[@resource-id='hr.asseco.android.jimba.cecro.atest:id/imgDownloadPdf']")
    public WebElement downloadPdfBtn1;
    public PaymentsObjects clickDownloadPdf1(){
        clickOnElement(downloadPdfBtn1);
        return this;
    }

    @iOSXCUITFindBy(accessibility = "OK")
    @AndroidFindBy(xpath = "//android.widget.Button[@resource-id='hr.asseco.android.jimba.cecro.atest:id/backButton']")
    public WebElement leftArrowBtn1;
    public PaymentsObjects clickLeftArrow1(){
        sleep(30000);
        clickOnElement(leftArrowBtn1);
        return this;
    }

    @iOSXCUITFindBy(accessibility = "history_button")
    @AndroidFindBy(xpath = "//android.widget.Button[@resource-id='hr.asseco.android.jimba.cecro.atest:id/imgDeactivate']")
    public WebElement deactivateBtn;
    public PaymentsObjects clickDeactivate(){
        clickOnElement(deactivateBtn);
        return this;
    }

    @iOSXCUITFindBy(accessibility = "OK")
    @AndroidFindBy(xpath = "//android.widget.TextView[@resource-id='hr.asseco.android.jimba.cecro.atest:id/btn_cancel']")
    public WebElement noDeactivateMandateBtn;
    public PaymentsObjects clickNoDeactivateMandate(){
        clickOnElement(noDeactivateMandateBtn);
        return this;
    }

    @iOSXCUITFindBy(accessibility = "OK")
    @AndroidFindBy(xpath = "//android.widget.TextView[@resource-id='hr.asseco.android.jimba.cecro.atest:id/btn_confirm']")
    public WebElement okDeactivateMandateBtn;
    public PaymentsObjects clickOkDeactivateMandate(){
        clickOnElement(okDeactivateMandateBtn);
        return this;
    }

    @iOSXCUITFindBy(accessibility = "OK")
    @AndroidFindBy(xpath = "//android.widget.TextView[@resource-id='hr.asseco.android.jimba.cecro.atest:id/btn_confirm']")
    public WebElement okInfoMandateDeactivateBtn;
    public PaymentsObjects clickOkInfoMandateDeactivate(){
        sleep(10000);
        scrollToElement("down",okInfoMandateDeactivateBtn);
        clickOnElement(okInfoMandateDeactivateBtn);
        return this;
    }

}
