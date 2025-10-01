package steps.cards;

import appObjects.accounts.AccountsObjects;
import appObjects.cards.CardsObjects;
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

public class CardsSteps extends Base {

    private final Base base;
    public CardsSteps(Base base) {
        this.base = base;
    }

    protected CardsObjects card;

    @Before
    public void getData() throws IOException {
        prop.load(new FileInputStream(testData));
        config.load(new FileInputStream(configData));
        card = new CardsObjects(d);
    }

    @Then("click CARDS button$")
    public void click_CARDS_button() {
        card
                .clickCardsButton();
    }

    @Then("click VISA GOLD CARD with number 0824$")
    public void click_VISA_GOLD_CARD_with_number_0824() {
        card
                .clickVisaGold();
    }

    @Then("click on BLOCKED AMOUNT field1$")
    public void click_on_BLOCKED_AMOUNT_field1() {
        card
                .clickBlockedAmountField1();
    }

    @Then("open DETAIL field$")
    public void open_DETAIL_field() {
        card
                .openDetailField();
    }

    @Then("click CASHBACK INFO button$")
    public void click_CASHBACK_INFO_button() {
        card
                .clickCashbackInfoButton();
    }

    @Then("click CARD TRANSACTIONS ON INTERNET button$")
    public void click_CARD_TRANSACTIONS_ON_INTERNET_button() {
        card
                .clickCardTranButton();
    }

    @Then("^click ACTIVATE toggle button$")
    public void click_ACTIVATE_toggle_button(){
        card
                .clickActivate();
    }

    @Then("^click CONFIRM button1$")
    public void click_CONFIRM_button1() {
        card
                .clickConfirm1();
    }

    @Then("^enter (.*?) in phone number field$")
    public void enter_PHONE_NUMBER1_in_phone_number_field(String phoneNumber) {
        card
                .enterPhoneNumber(phoneNumber);
    }

    @Then("^click CARD PAYMENT AUTHORIZATION toggle button$")
    public void click_CARD_PAYMENT_AUTHORIZATION_toggle_button(){
        card
                .clickCardPaymentAut();
    }

    @Then("^click CANCEL button4$")
    public void click_CANCEL_button4(){
        card
                .clickCancel4();
    }

    @Then("click REGENERATION OF CARD PIN button$")
    public void click_REGENERATION_OF_CARD_PIN_button() {
        card
                .clickRegenerationButton();
    }

    @Then("click REGENERATION OF CARD PIN button1$")
    public void click_REGENERATION_OF_CARD_PIN_button1() {
        card
                .clickRegenerationButton1();
    }

    @Then("click CHARGING COMMISSION LIST button$")
    public void click_CHARGING_COMMISSION_LIST_button() {
        card
                .clickChargingListButton();
    }

    @Then("^click CONFIRM button2$")
    public void click_CONFIRM_button2() {
        card
                .clickConfirm2();
    }

    @Then("click RECEIVE CARD PIN button$")
    public void click_RECEIVE_CARD_PIN_button() {
        card
                .clickReceiveButton();
    }

    @Then("click SELECT CHANNEL field")
    public void click_SELECT_CHANNEL_field() {
        card
                .clickSelectChannelField();
    }

    @Then("click SMS field")
    public void click_SMS_field() {
        card
                .clickSMSField();
    }

    @Then("click PAPER field")
    public void click_PAPER_field() {
        card
                .clickPaperField();
    }

    @Then("click ISSUE VIRTUAL CARD button$")
    public void click_ISSUE_VIRTUAL_CARD_button() {
        card
                .clickIssueVirtualCardButton();
    }

    @Then("click ISSUE VIRTUAL CARD INFO button$")
    public void click_ISSUE_VIRTUAL_CARD_INFO_button() {
        card
                .clickIssueVirtualCardInfoButton();
    }

    @Then("click ISSUE CARD button$")
    public void click_ISSUE_CARD_button() {
        card
                .clickIssueCardButton();
    }

    @Then("^click I AGREE TO THE TERMS AND CONDITIONS toggle button$")
    public void click_I_AGREE_TO_THE_TERMS_AND_CONDITIONS_toggle_button(){
        card
                .clickIAgreeToThe();
    }

    @Then("click CLOSE PHYSICAL CARD button$")
    public void click_CLOSE_PHYSICAL_CARD_button() {
        card
                .clickClosePhysicalCardButton();
    }

    @Then("click CLOSE PHYSICAL CARD INFO button$")
    public void click_CLOSE_PHYSICAL_CARD_INFO_button() {
        card
                .clickClosePhysicalCardInfoButton();
    }

    @Then("click CLOSE THE CARD button$")
    public void click_CLOSE_THE_CARD_button() {
        card
                .clickCloseTheCardButton();
    }

    @Then("click CARD LIMITS button$")
    public void click_CARD_LIMITS_button() {
        card
                .clickCardLimitsButton();
    }

    @Then("moves ATM WITHDRAWAL AMOUNT slider to {int} percent")
    public void moves_ATM_WITHDRAWAL_AMOUNT_slider_to_50_percent(int percent) {
        card
                .moveSliderToAmount(percent);
    }

    @Then("^click CANCEL button5$")
    public void click_CANCEL_button5() {
        card
                .clickCancel5();
    }

    @Then("^click CONFIRM button3$")
    public void click_CONFIRM_button3() {
        card
                .clickConfirm3();
    }

    @Then("^click CONFIRM button4$")
    public void click_CONFIRM_button4() {
        card
                .clickConfirm4();
    }

    @Then("^click CONFIRM button5$")
    public void click_CONFIRM_button5() {
        card
                .clickConfirm5();
    }

    @Then("moves ATM WITHDRAWAL NUMBER slider to {int} percent")
    public void moves_ATM_WITHDRAWAL_NUMBER_slider_to_50_percent(int percent) {
        card
                .moveSliderToNumber(percent);
    }

    @Then("moves POS WITHDRAWAL AMOUNT slider to {int} percent")
    public void moves_POS_WITHDRAWAL_AMOUNT_slider_to_50_percent(int percent) {
        card
                .moveSliderToPosAmount(percent);
    }

    @Then("moves POS WITHDRAWAL NUMBER slider to {int} percent")
    public void moves_POS_WITHDRAWAL_NUMBER_slider_to_50_percent(int percent) {
        card
                .moveSliderToPosNumber(percent);
    }

    @Then("moves POS TRANSACTION AMOUNT slider to {int} percent")
    public void moves_POS_TRANSACTION_AMOUNT_slider_to_50_percent(int percent) {
        card
                .moveSliderToPosTransactionAmount(percent);
    }

    @Then("moves POS TRANSACTION NUMBER slider to {int} percent")
    public void moves_POS_TRANSACTION_NUMBER_slider_to_50_percent(int percent) {
        card
                .moveSliderToPosTransactionNumber(percent);
    }

    @Then("moves VALUE OF E COMMERCE TRANSACTIONS slider to {int} percent")
    public void moves_VALUE_OF_E_COMMERCE_TRANSACTIONS_slider_to_50_percent(int percent) {
        card
                .moveSliderToValueOfECommerce(percent);
    }

    @Then("moves NUMBER OF E COMMERCE TRANSACTIONS slider to {int} percent")
    public void moves_NUMBER_OF_E_COMMERCE_TRANSACTIONS_slider_to_50_percent(int percent) {
        card
                .moveSliderToNumberOfECommerce(percent);
    }

    @Then("click INTERNATIONAL button$")
    public void click_INTERNATIONAL_button() {
        card
                .clickInternationalButton();
    }

    @Then("moves INT VALUE OF E COMMERCE TRANSACTIONS slider to {int} percent")
    public void moves_INT_VALUE_OF_E_COMMERCE_TRANSACTIONS_slider_to_50_percent(int percent) {
        card
                .moveIntSliderToValueOfECommerce(percent);
    }

    @Then("moves INT NUMBER OF E COMMERCE TRANSACTIONS slider to {int} percent")
    public void moves_INT_NUMBER_OF_E_COMMERCE_TRANSACTIONS_slider_to_50_percent(int percent) {
        card
                .moveIntSliderToNumberOfECommerce(percent);
    }

    @Then("click CONTACTLESS button$")
    public void click_CONTACTLESS_button() {
        card
                .clickContactlessButton();
    }

    @Then("moves VALUE OF CONTACTLESS TRANSACTIONS slider to {int} percent")
    public void moves_VALUE_OF_CONTACTLESS_TRANSACTIONS_slider_to_50_percent(int percent) {
        card
                .moveSliderToValueOfContactless(percent);
    }

    @Then("moves NUMBER OF CONTACTLESS TRANSACTIONS slider to {int} percent")
    public void moves_NUMBER_OF_CONTACTLESS_TRANSACTIONS_slider_to_50_percent(int percent) {
        card
                .moveSliderToNamberOfContactless(percent);
    }

    @Then("click BLOCKING AND REISSUING button$")
    public void click_BLOCKING_AND_REISSUING_button() {
        card
                .clickBlocckingAndReissuingButton();
    }

    @Then("click SELECT ACTION INFO button$")
    public void click_SELECT_ACTION_INFO_button() {
        card
                .clickSelectActionInfoButton();
    }

    @Then("click OK button4$")
    public void click_OK_button4() {
        card
                .clickOKButton4();
    }

    @Then("click SELECT ACTION field")
    public void click_SELECT_ACTION_field() {
        card
                .clickSelectActionField();
    }

    @Then("click CARD TEMPORARY LOCKING field")
    public void click_CARD_TEMPORARY_LOCKING_field() {
        card
                .clickCardLockingField();
    }

    @Then("^click CONFIRM button6$")
    public void click_CONFIRM_button6() {
        card
                .clickConfirm6();
    }

    @Then("click UNLOCKING AND REISSUING button$")
    public void click_UNLOCKING_AND_REISSUING_button() {
        card
                .clickUnlocckingAndReissuingButton();
    }

    @Then("click CARD UNLOCK field")
    public void click_CARD_UNLOCK_field() {
        card
                .clickCardUnlockField();
    }

    @Then("click VISA CREDIT CARD with number 0190$")
    public void click_VISA_CREDIT_CARD_with_number_0190() {
        card
                .clickVisaCredit();
    }

    @Then("click PAYMENT INFORMATION button$")
    public void click_PAYMENT_INFORMATION_button() {
        card
                .clickPaymentInfoButton();
    }

    @Then("click PAYMENT IN INSTALLMENTS button$")
    public void click_PAYMENT_IN_INSTALLMENTS_button() {
        card
                .clickPaymentInstallmentsButton();
    }

    @Then("click PAYMENT IN INSTALLMENTS INFO button$")
    public void click_PAYMENT_IN_INSTALLMENTS_INFO_button() {
        card
                .clickPaymentInstallmentsInfoButton();
    }

    @Then("^click ACTIVATE toggle button1$")
    public void click_ACTIVATE_toggle_button1(){
        card
                .clickActivate1();
    }

    @Then("click CREDIT LIMIT REDUCTION button$")
    public void click_CREDIT_LIMIT_REDUCTION_button() {
        card
                .clickCreditLimitReductionButton();
    }

    @Then("click CREDIT LIMIT REDUCTION INFO button$")
    public void click_CREDIT_LIMIT_REDUCTION_INFO_button() {
        card
                .clickCreditLimitReductionInfoButton();
    }

    @Then("moves CREDIT LIMIT slider to {int} percent")
    public void moves_CREDIT_LIMIT_slider_to_50_percent(int percent) {
        card
                .moveCreditLimit(percent);
    }

    @Then("click EARLY REPAYMENT button$")
    public void click_EARLY_REPAYMENT_button() {
        card
                .clickEarlyRepaymentButton();
    }

    @Then("click EARLY REPAYMENT INFO button$")
    public void click_EARLY_REPAYMENT_INFO_button() {
        card
                .clickEarlyRepaymentInfoButton();
    }

    @Then("click EARLY REPAYMENT field$")
    public void click_EARLY_REPAYMENT_field() {
        card
                .clickEarlyRepaymentField();
    }

    @Then("click EARLY REPAYMENT PAY button$")
    public void click_EARLY_REPAYMENT_PAY_button() {
        card
                .clickEarlyRepaymentPayButton();
    }

    @Then("^click CONFIRM PAY button$")
    public void click_CONFIRM_PAY_button() {
        card
                .clickConfirmPay();
    }

    @Then("click CHANGE NUMBER OF INSTALLMENTS button$")
    public void click_CHANGE_NUMBER_OF_INSTALLMENTS_button() {
        card
                .clickChangeInstallmentsButton();
    }

    @Then("click CHANGE NUMBER OF INSTALLMENTS INFO button$")
    public void click_CHANGE_NUMBER_OF_INSTALLMENTS_INFO_button() {
        card
                .clickChangeInstallmentsInfoButton();
    }

    @Then("click DONATIONS button$")
    public void click_DONATIONS_button() {
        card
                .clickDonationsButton();
    }

    @Then("^click ACTIVATE toggle button2$")
    public void click_ACTIVATE_toggle_button2(){
        card
                .clickActivate2();
    }

    @Then("click SELECT THE ORGANIZATION field$")
    public void click_SELECT_THE_ORGANIZATION_field() {
        card
                .clickSelectOrganField();
    }

    @Then("click HABITAT FOR HUMANITY field")
    public void click_HABITAT_FOR_HUMANITY_field() {
        card
                .clickHabitatHumanityField();
    }

    @Then("click FUNDATIA REGINA MARIA field")
    public void click_FUNDATIA_REGINA_MARIA_field() {
        card
                .clickFundatiaReginaField();
    }

    @Then("click WWF field")
    public void click_WWF_field() {
        card
                .clickWWFField();
    }

    @Then("^click CONFIRM button7$")
    public void click_CONFIRM_button7() {
        card
                .clickConfirm7();
    }

    @Then("^click ADDITIONAL MONTHLY DONATION toggle button$")
    public void click_ADDITIONAL_MONTHLY_DONATION_toggle_button(){
        card
                .clickAddDonation();
    }

    @Then("click SELECT THE AMOUNT field$")
    public void click_SELECT_THE_AMOUNT_field() {
        card
                .clickSelectAmountField();
    }

    @Then("click 2 LEI field")
    public void click_2_LEI_field() {
        card
                .clickTwoLeiField();
    }

}
