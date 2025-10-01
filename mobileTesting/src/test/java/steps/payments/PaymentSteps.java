package steps.payments;

import appObjects.payments.PaymentsObjects;
import appObjects.preLogin.ActivationObjects;
import appObjects.preLogin.LoginObjects;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;
import io.cucumber.java.Before;
import io.cucumber.java.en.Then;
import org.openqa.selenium.WebElement;
import testSetup.Base;

import java.io.FileInputStream;
import java.io.IOException;

public class PaymentSteps extends Base {

    private final Base base;
    public PaymentSteps(Base base) {
        this.base = base;
    }

    protected PaymentsObjects payment;

    @Before
    public void getData() throws IOException {
        prop.load(new FileInputStream(testData));
        config.load(new FileInputStream(configData));
        payment = new PaymentsObjects(d);
    }

    @Then("click BURGER MENU button")
    public void click_BURGER_MENU_button() {
        payment
                .clickBurgerMenu();
    }

    @Then("go to PAYMENTS page")
    public void go_to_PAYMENTS_page() {
        payment
                .clickPaymentsButton();
    }


    @Then("verify PAYMENTS page")
    public void verify_PAYMENTS_page() {
        payment
                .verifyPaymentsTitle();
    }


    @Then("open DOMESTIC PAYMENT page")
    public void open_DOMESTIC_PAYMENT_page() {
        payment
                .clickDomesticPaymentButton();
    }

    @Then("click SOURCE ACCOUNT field")
    public void click_SOURCE_ACCOUNT_field() {
        payment
                .clickSourceAccountField();
    }

    @Then("click START DATE field")
    public void click_START_DATE_field() {
        payment
                .clickStartDateField();
    }

    @Then("click EXPIRE DATE field")
    public void click_EXPIRE_DATE_field() {
        payment
                .clickExpireDateField();
    }

    //@Then("click SOURCE ACCOUNT field")
    //public void longPressSourceAccount() {
    //    payment.clickAndHoldSourceAccountField();
    //}

    @Then("^select (.*?) as source account$")
    public void select_ACCOUNT_ONE_as_source_account(String sourceAccount) {
        payment
                .selectAccount(sourceAccount);
    }


    @Then("^enter (.*?) in beneficiary account field$")
    public void enter_BENEFICIARY_ONE_in_beneficiary_account_field(String beneficiaryAccount) {
        payment
                .enterBeneficiaryAccount(beneficiaryAccount);
    }

    @Then("^enter (.*?) in template name field$")
    public void enter_TEMPLATE_NAME_ONE_in_template_name_field(String templateName) {
        payment
                .enterTemplateName(templateName);
    }

    @Then("^enter (.*?) in beneficiary account field1$")
    public void enter_BENEFICIARY_TWO_in_beneficiary_account_field1(String beneficiaryAccount1) {
        payment
                .enterBeneficiaryAccount1(beneficiaryAccount1);
    }

    @Then("^enter (.*?) in beneficiary account field2$")
    public void enter_BENEFICIARY_EUR_ACCOUNT_in_beneficiary_account_field2(String beneficiaryAccount2) {
        payment
                .enterBeneficiaryAccount2(beneficiaryAccount2);
    }

    @Then("^enter (.*?) in beneficiary name field$")
    public void enter_BENEFICIARY_NAME_in_beneficiary_name_field(String beneficiaryName) {
        payment
                .enterBeneficiaryName(beneficiaryName);
    }

    @Then("^enter (.*?) in beneficiary name field1$")
    public void enter_BENEFICIARY_TWO_NAME_in_beneficiary_name_field1(String beneficiaryName1) {
        payment
                .enterBeneficiaryName1(beneficiaryName1);
    }

    @Then("^enter (.*?) in beneficiary name field2$")
    public void enter_BENEFICIARY_EUR_NAME_in_beneficiary_name_field2(String beneficiaryName2) {
        payment
                .enterBeneficiaryName2(beneficiaryName2);
    }

    @Then("click BENEFICIARY SEARCH button")
    public void click_BENEFICIARY_SEARCH_button() {
        payment
                .clickBeneficiarySearchButton();
    }

    @Then("click SWIFT CODE SEARCH button")
    public void click_SWIFT_CODE_SEARCH_button() {
        payment
                .clickSwiftCodeSearchButton();
    }

    @Then("click BENEFICIARY SEARCH button1")
    public void click_BENEFICIARY_SEARCH_button1() {
        payment
                .clickBeneficiarySearchButton1();
    }

    @Then("click SOURCE ACCOUNT button")
    public void click_SOURCE_ACCOUNT_button() {
        payment
                .clickSourceAccountButton();
    }

    @Then("^select (.*?) as beneficiary$")
    public void select_BENEFICIARY_ONE_as_account(String beneficiary) {
        payment
                .selectBeneficiary(beneficiary);
    }

    @Then("^verify (.*?) in beneficiary account field$")
    public void verify_BENEFICIARY_ONE_in_beneficiary_account_field(String beneficiaryAccount) {
        payment
                .verifyBeneficiaryAccount(beneficiaryAccount);
    }

    @Then("^verify (.*?) in beneficiary account field1$")
    public void verify_BENEFICIARY_TWO_in_beneficiary_account_field1(String beneficiaryAccount1) {
        payment
                .verifyBeneficiaryAccount1(beneficiaryAccount1);
    }

    @Then("^verify (.*?) in beneficiary name field$")
    public void verify_BENEFICIARY_ONE_NAME_in_beneficiary_name_field(String beneficiaryName) {
        payment
                .verifyBeneficiaryName(beneficiaryName);
    }

    @Then("^verify (.*?) in beneficiary name field1$")
    public void verify_BENEFICIARY_TWO_NAME_in_beneficiary_name_field1(String beneficiaryName1) {
        payment
                .verifyBeneficiaryName1(beneficiaryName1);
    }

    @Then("^click CONTINUE button$")
    public void click_CONTINUE_button(){
        payment
                .clickContinue();
    }

    @Then("^click SEARCH button$")
    public void click_SEARCH_button(){
        payment
                .clickSearch();
    }

    @Then("^click CANCEL button$")
    public void click_CANCEL_button(){
        payment
                .clickCancel();
    }

    @Then("^click CANCEL button1$")
    public void click_CANCEL_button1(){
        payment
                .clickCancel1();
    }

    @Then("^click CANCEL urgent button$")
    public void click_CANCEL_urgent_button(){
        payment
                .clickCancelUrgent();
    }

    @Then("^click CONTINUE WITH URGENT button$")
    public void click_CONTINUE_WITH_URGENT_button(){
        payment
                .clickContinueUrgent();
    }

    @Then("^click PAYMENT DOMESTIC INFO button$")
    public void click_PAYMENT_DOMESTIC_INFO_button(){
        payment
                .clickPaymentDomesticInfo();
    }

    @Then("^click PAYMENT TREASURY INFO button$")
    public void click_PAYMENT_TREASURY_INFO_button(){
        payment
                .clickPaymentTreasuryInfo();
    }

    @Then("^click LIMIT HOURS INFO button$")
    public void click_LIMIT_HOURS_INFO_button(){
        payment
                .clickLimitHoursInfo();
    }

    @Then("^click URGENT INFO button$")
    public void click_URGENT_INFO_button(){
        payment
                .clickUrgentInfo();
    }

    @Then("^click PAYMENT OWN ACCOUNT INFO button$")
    public void click_OWN_ACCOUNT_INFO_button(){
        payment
                .clickPaymentOwnAccInfo();
    }


    @Then("^click DOMESTIC URGENT INFO button$")
    public void click_DOMESTIC_URGENT_INFO_button(){
        payment
                .clickDomesticUrgentInfo();
    }

    @Then("^click COMMISSION INFO button$")
    public void click_COMMISSION_INFO_button(){
        payment
                .clickCommissionInfo();
    }

    @Then("^click ABA INFO button$")
    public void click_ABA_INFO_button(){
        payment
                .clickAbaInfo();
    }

    @Then("^click HINT OK button$")
    public void click_HINT_OK_button(){
        payment
                .clickHintOk();
    }

    @Then("^click HINT OK button1$")
    public void click_HINT_OK_button1(){
        payment
                .clickHintOk1();
    }

    @Then("^click URGENT toggle button$")
    public void click_URGENT_toggle_button(){
        payment
                .clickUrgent();
    }

    @Then("^click INSTANT PAYMENT INFO button$")
    public void click_INSTANT_PAYMENT_INFO_button(){
        payment
                .clickInstantPaymentInfo();
    }

    @Then("^enter (.*?) in search field$")
    public void enter_BENEFICIARY_ONE_NAME_in_search_field(String beneficiarySearch) {
        payment
                .enterBeneficiarySearch(beneficiarySearch);
    }

    @Then("^enter (.*?) in search field1$")
    public void enter_COUNTRY_NAME_in_search_field1(String beneficiaryCountrySearch) {
        payment
                .enterBeneficiaryCountrySearch(beneficiaryCountrySearch);
    }

    @Then("^enter (.*?) in amount field$")
    public void enter_AMOUNT_in_amount_field(String amount) {
        payment
                .enterAmount(amount);
    }

    @Then("^verify (.*?) in amount field$")
    public void verify_AMOUNT_in_amount_field(String amount) {
        payment
                .verifyAmount(amount);
    }

    @Then("enter (.*?) in description field$")
    public void enter_DESCRIPTION_in_description_field(String description) {
        payment
                .enterDescription(description);
        // Write code here that turns the phrase above into concrete actions
        //throw new io.cucumber.java.PendingException();
    }

    @Then("verify (.*?) in description field$")
    public void verify_DESCRIPTION_in_description_field(String description) {
        payment
                .verifyDescription(description);
        // Write code here that turns the phrase above into concrete actions
        //throw new io.cucumber.java.PendingException();
    }

    //@Then("verify ACCOUNT_ONE_NUME as platitor nume")
    public void verify_ACCOUNT_ONE_NUME_as_platitor_nume() {
        // Write code here that turns the phrase above into concrete actions
        //throw new io.cucumber.java.PendingException();
    }

    //@Then("verify ACCOUNT_ONE as platitor")
    public void verify_ACCOUNT_ONE_as_platitor() {
        // Write code here that turns the phrase above into concrete actions
        //throw new io.cucumber.java.PendingException();
    }

    //@Then("verify AMOUNT as amount")
    public void verify_AMOUNT_as_amount() {
        // Write code here that turns the phrase above into concrete actions
       // throw new io.cucumber.java.PendingException();
    }

    //@Then("verify BENEFICARY_ONE_NUME as beneficari nume")
    public void verify_BENEFICARY_ONE_NUME_as_beneficari_nume() {
        // Write code here that turns the phrase above into concrete actions
        //throw new io.cucumber.java.PendingException();
    }

    //@Then("verify BENEFICARY_ONE as beneficari")
    public void verify_BENEFICARY_ONE_as_beneficari() {
        // Write code here that turns the phrase above into concrete actions
        //throw new io.cucumber.java.PendingException();
    }

    @Then("^click PAY button$")
    public void click_PAY_button() {
        payment
                .clickPay();
    }

    @Then("^click OK button$")
    public void click_OK_button() {
        payment
                .clickOk();
        // Write code here that turns the phrase above into concrete actions
        //throw new io.cucumber.java.PendingException();
    }

    @Then("^click OK button on info message screen$")
    public void click_OK_button_info() {
        payment
                .clickOkInfo();
    }

    @Then("verify INFORMATION screen")
    public void verify_INFORMATION_screen() {
        payment
                .verifyInformationScreen();
    }

    @Then("go to DASHBOARD")
    public void go_to_DASHBOARD() {
        payment
                .clickDashboardButton();
    }

    @Then("click PAYMENTS button")
    public void click_PAYMENTS_button() {
        payment
                .clickPaymentsButtonOnBurger();
    }

    @Then("open TRANSFER BETWEEN OWN ACCOUNTS page")
    public void open_TRANSFER_BETWEEN_OWN_ACCOUNTS_page() {
        payment
                .clickTboaButton();
    }

    @Then("verify TRANSFER BETWEEN OWN ACCOUNTS page")
    public void verify_TRANSFER_BETWEEN_OWN_ACCOUNTS_page() {
        payment
                .verifyTransferBetweenOwnAccountsTitle();
    }

    @Then("click DESTINATION ACCOUNT field")
    public void click_DESTINATION_ACCOUNT_field() {
        payment
                .clickDestinationAccountField();
    }

    @Then("^select (.*?) as destination account$")
    public void select_ACCOUNT_TWO_as_destination_account(String destinationAccount) {
        payment
                .selectAccount(destinationAccount);
    }

    @Then("open TREASURY PAYMENT page")
    public void open_TREASURY_PAYMENT_page() {
        payment
                .clickTreasuryPaymentButton();
    }

    @Then("enter (.*?) in cnp field$")
    public void enter_CNP_in_cnp_field(String cnp) {
        payment
                .enterCnp(cnp);
    }

    @Then("open FOREIGN PAYMENT page")
    public void open_FOREIGN_PAYMENT_page() {
        payment
                .clickForeignPaymentButton();
    }

    @Then("^enter (.*?) in beneficiary address field$")
    public void enter_BENEFICIARY_ADDRESS_in_beneficiary_address_field(String beneficiaryAddress) {
        payment
                .enterBeneficiaryAddress(beneficiaryAddress);
    }

    @Then("enter (.*?) in swift code field$")
    public void enter_SWIFT_CODE_in_swift_code_field(String swift) {
        payment
                .enterSwift(swift);
    }

    @Then("enter (.*?) in city field$")
    public void enter_CITY_in_city_field(String city) {
        payment
                .enterCity(city);
    }

    @Then("enter (.*?) in bank name field$")
    public void enter_BANK_NAME_in_bank_name_field(String bankName) {
        payment
                .enterBankName(bankName);
    }

    @Then("enter (.*?) in bank address field$")
    public void enter_BANK_ADDRESS_in_bank_address_field(String bankAddress) {
        payment
                .enterBankAddress(bankAddress);
    }

    @Then("open UTILITIES PAYMENT page")
    public void open_UTILITIES_PAYMENT_page() {
        payment
                .clickUtilitiesPaymentButton();
    }

    @Then("click BENEFICIARY NAME field")
    public void click_BENEFICIARY_NAME_field() {
        payment
                .clickBeneficiaryNameField();
    }

    @Then("^select (.*?) as beneficiary name$")
    public void select_BENEFICIARY_NAME_ONE_as_beneficiary_name(String beneficiaryName) {
        payment
                .selectBeneficiaryName(beneficiaryName);
    }

    @Then("^enter (.*?) in cod client field$")
    public void enter_COD_CLIENT_in_cod_client_field(String codClient) {
        payment
                .enterCodClient(codClient);
    }

    @Then("^enter (.*?) in nr factura field$")
    public void enter_NR_FACTURA_in_nr_factura_field(String nrFactura) {
        payment
                .enterNrFactura(nrFactura);
    }

    @Then("^enter (.*?) in nr telefon abonat field$")
    public void enter_NR_TELEFON_ABONAT_in_telefon_abonat_field(String nrTelefonAbonat) {
        payment
                .enterNrTelefonAbonat(nrTelefonAbonat);
    }

    @Then("open PAYMENT BY BARCODE SCANNING page")
    public void open_PAYMENT_BY_BARCODE_SCANNING_page() {
        payment
                .clickPaymentByBarcodeScanningButton();
    }

    @Then("^click SCAN button$")
    public void click_SCAN_button(){
        payment
                .clickScan();
    }

    @Then("^scan barcode$")
    public void scan_barcode() {
        payment
                .scanBarcode();
    }

    @Then("open VIGNETTES AND FETESTI BRIDGE FEE page")
    public void open_VIGNETTES_AND_FETESTI_BRIDGE_FEE_page() {
        payment
                .clickVignettesAndFetestiBridgeFeeButton();
    }

   @Then("^click BUY button$")
    public void click_BUY_button(){
        payment
                .clickBuy();
    }

    @Then("^click ROMANIAN EVIGNETTE button$")
    public void click_ROMANIAN_EVIGNETTE_button(){
        payment
                .clickRomanianEvignette();
    }

    @Then("^click SEE HISTORY button$")
    public void click_SEE_HISTORY_button(){
        payment
                .clickSeeHistory();
    }

    @Then("click SELECT THE PRODUCT field")
    public void click_SELECT_THE_PRODUCT_field() {
        payment
                .clickSelectTheProductField();
    }

    @Then("click FIRST TEMPLATE field")
    public void click_FIRST_TEMPLATE_field() {
        payment
                .clickFirstTemplateField();
    }

    @Then("click BENEFICIARY COUNTRY field")
    public void click_BENEFICIARY_COUNTRY_field() {
        payment
                .clickBeneficiaryCountryField();
    }

    @Then("click BENEFICIARY COUNTRY field1")
    public void click_BENEFICIARY_COUNTRY_field1() {
        payment
                .clickBeneficiaryCountryField1();
    }

    @Then("click BANK COUNTRY field")
    public void click_BANK_COUNTRY_field() {
        payment
                .clickBankCountryField();
    }

    @Then("click COMMISSION TYPE field")
    public void click_COMMISSION_TYPE_field() {
        payment
                .clickCommissionTypeField();
    }

    @Then("click SHA field")
    public void click_SHA_field() {
        payment
                .clickShaField();
    }

    @Then("click FIRST BENEFICIARY field")
    public void click_FIRST_BENEFICIARY_field() {
        payment
                .clickFirstBeneficiaryField();
    }

    @Then("click FIRST COUNTRY field")
    public void click_FIRST_COUNTRY_field() {
        payment
                .clickFirstCountryField();
    }

    @Then("click FIRST BANK field")
    public void click_FIRST_BANK_field() {
        payment
                .clickFirstBankField();
    }

    @Then("click BRIDGE TOLL field")
    public void click_BRIDGE_TOLL_field() {
        payment
                .clickBridgeTollField();
    }

    @Then("click HU-VIGNETTE field")
    public void click_HU_VIGNETTE_field() {
        payment
                .clickHuVignetteField();
    }

    @Then("click RO-VIGNETTE field")
    public void click_RO_VIGNETTE_field() {
        payment
                .clickRoVignetteField();
    }

    @Then("click REGISTRATION NUMBER field")
    public void click_REGISTRATION_NUMBER_field() {
        payment
                .clickRegNumberField();
    }

    @Then("^click DOWNLOAD PDF button$")
    public void click_DOWNLOAD_PDF_button(){
        payment
                .clickDownloadPdf();
    }

    @Then("^click DOWNLOAD PDF button2$")
    public void click_DOWNLOAD_PDF_button2(){
        payment
                .clickDownloadPdf2();
    }

    @Then("^click REPAY SCHEDULE button$")
    public void click_REPAY_SCHEDULE_button(){
        payment
                .clickRepaySchedule();
    }

    @Then("^click SAVE TEMPLATE button$")
    public void click_SAVE_TEMPLATE_button(){
        payment
                .clickSaveTemplate();
    }

    @Then("^click SAVE button$")
    public void click_SAVE_button(){
        payment
                .clickSave();
    }

    @Then("^click LEFT ARROW button$")
    public void click_LEFT_ARROW_button() {
        payment
                .clickLeftArrow();
    }

    @Then("^click LEFT ARROW button2$")
    public void click_LEFT_ARROW_button2() {
        payment
                .clickLeftArrow2();
    }

    @Then("open DIRECT DEBIT page")
    public void open_DIRECT_DEBIT_page() {
        payment
                .clickDirectDebitButton();
    }

    @Then("^click ADD MANDATE button$")
    public void click_ADD_MANDATE_button(){
        payment
                .clickAddMandate();
    }

    @Then("^click CANCEL button2$")
    public void click_CANCEL_button2(){
        payment
                .clickCancel2();
    }

    @Then("^click OK button1$")
    public void click_OK_button1(){
        payment
                .clickOk1();
    }

    @Then("^enter (.*?) in customer code at supplier field$")
    public void enter_CUSTOMER_CODE_AT_SUPPLIER_in_customer_code_at_supplier_field(String customerCod) {
        payment
                .enterCustomerCod(customerCod);
    }

    @Then("^enter (.*?) in maximum amount field$")
    public void enter_AMOUNT_in_maximum_amount_field(String maxAmount) {
        payment
                .enterMaxAmount(maxAmount);
    }

    @Then("^click I AGREE WITH TERMS AND CONDITIONS toggle button$")
    public void click_I_AGREE_WITH_TERMS_AND_CONDITIONS_toggle_button(){
        payment
                .clickIAgree();
    }

    @Then("^click UNLIMITED toggle button$")
    public void click_UNLIMITED_toggle_button(){
        payment
                .clickUnlimited();
    }

    @Then("^click CONTINUE button1$")
    public void click_CONTINUE_button1() {
        payment
                .clickContinue1();
    }

    @Then("^click OK button on info message screen1$")
    public void click_OK_button_on_info_message_screen1() {
        payment
                .clickOkInfoScreen1();
    }

    @Then("click BENEFICIARY NAME field1")
    public void click_BENEFICIARY_NAME_field1() {
        payment
                .clickBeneficiaryNameField1();
    }

    @Then("^click CONFIRM button$")
    public void click_CONFIRM_button() {
        payment
                .clickConfirm();
    }

    @Then("verify INFORMATION screen1")
    public void verify_INFORMATION_screen1() {
        payment
                .verifyInformationScreen1();
    }

    @Then("click FIRST MANDATE field")
    public void click_FIRST_MANDATE_field() {
        payment
                .clickFirstMandateField();
    }

    @Then("^click DOWNLOAD PDF button1$")
    public void click_DOWNLOAD_PDF_button1(){
        payment
                .clickDownloadPdf1();
    }

    @Then("^click LEFT ARROW button1$")
    public void click_LEFT_ARROW_button1() {
        payment
                .clickLeftArrow1();
    }

    @Then("^click DEACTIVATE button$")
    public void click_DEACTIVATE_button(){
        payment
                .clickDeactivate();
    }

    @Then("^click NO button on info message deactivate mandate$")
    public void click_NO_button_on_info_message_deactivate_mandate() {
        payment
                .clickNoDeactivateMandate();
    }

    @Then("^click YES button on info message deactivate mandate$")
    public void click_YES_button_on_info_message_deactivate_mandate() {
        payment
                .clickOkDeactivateMandate();
    }

    @Then("^click OK button on info message successfully deactivate mandate$")
    public void click_OK_button_on_info_message_successfully_deactivate_mandate() {
        payment
                .clickOkInfoMandateDeactivate();
    }

}
