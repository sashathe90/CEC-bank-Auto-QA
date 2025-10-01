package steps.prelogin;

import appObjects.preLogin.ActivationObjects;
import io.cucumber.java.Before;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import testSetup.Base;

import java.io.FileInputStream;
import java.io.IOException;

public class ActivationSteps extends Base {
    private final Base base;
    public ActivationSteps(Base base) {
        this.base = base;
    }

    protected ActivationObjects activation;

    @Before
    public void getData() throws IOException {
        prop.load(new FileInputStream(testData));
        config.load(new FileInputStream(configData));
        activation = new ActivationObjects(d);
    }

    @Given("^verify deactivated app is open$")
    public void verify_deactivated_app_is_open() {
        activation
                .verifyActivationTitle();
    }

//BANKING ACTIVATION
 /*   @Then("^click CONTINUA button$")
    public void click_CONTINUA_button(){
        activation
                .clickContinua();
    }*/


    @Then("^enter (.*?) digits in FIRST ACTIVATION field$")
    public void enter_first_activation_digits(String firstDigits){
        activation
                .enterFirstDigits(firstDigits);
    }

    @Then("^enter (.*?) digits in SECOND ACTIVATION field$")
    public void enter_second_activation_digits(String secondDigits){
        activation
                .enterSecondDigits(secondDigits);
    }

//ACTIVATION INFORMATION

    @Then("^click ACTIVATION INFO button$")
    public void click_ACTIVATION_INFO_button() {
        activation
                .clickActivationInfo();
    }


    @Then("^verify ACTIVATION INFO screen$")
    public void verify_ACTIVATION_INFO_screen() {

    }

    @Then("^click ACTIVATION INFO OK button$")
    public void click_OK_button() {
        activation
                .clickActivationInfoOK();
    }

//RESEND CODE

    @Then("^click SOLICITA UN COD DE ACTIVARE button$")
    public void click_SOLICITA_UN_COD_DE_ACTIVARE_button() {
        activation
                .clickResend();
    }


    @Then("^verify SOLICITA UN COD DE ACTIVARE page$")
    public void verify_SOLICITA_UN_COD_DE_ACTIVARE_page() {
        activation
                .verifyResendTitle();
    }

    @Then("^click BACK button$")
    public void click_BACK_button() {
        activation
                .clickBack();
    }

    @Then("^click BACK button1$")
    public void click_BACK_button1() {
        activation
                .clickBack1();
    }

    @Then("^click DECLINE button$")
    public void click_DECLINE_button() {
        activation
                .clickDecline();
    }

    @Then("^click SOLICITA UN COD DE ACTIVARE INFO button$")
    public void click_SOLICITA_UN_COD_DE_ACTIVARE_INFO_button() {
        activation
                .clickResendInfo();
    }

    @Then("^click RESEND INFO OK button$")
    public void click_OK() {
        activation
                .clickResendInfoOK();
    }

    @Then("^click USER TYPE dropdown$")
    public void click_USER_TYPE_dropdown() {
        activation
                .clickUserTypeDropdown();
    }

    @Then("^select (.*?) user type$")
    public void select_user_type(String type) {
        activation
                .clickUserTypeSelection(type);
    }

    @Then("^enter (.*?) in FIRST 6 DIGITS field$")
    public void enter__DIGITS_in_FIRST_DIGITS_field(String sixDigits) {
        activation
                .enterFirstSixDigits(sixDigits);
    }

    @Then("^enter (.*?) in LAST 4 DIGITS field$")
    public void enter__DIGITS_in_LAST_DIGITS_field(String fourDigits) {
        activation
                .enterLastFourDigits(fourDigits);
    }

    @Then("^enter (.*?) in CNP field$")
    public void enter_CNP_DIGITS_in_CNP_field(String CNP) {
        activation
                .enterCNP(CNP);
    }

    @Then("^enter (.*?) in PHONE NUMBER field$")
    public void enter_PHONE_NUMBER_in_PHONE_NUMBER_field(String phoneNumber) {
        activation
                .enterPhoneNumber(phoneNumber);
    }

    @Then("^enter (.*?) in CUI field$")
    public void enter_CUI_DIGITS_in_CUI_field(String CUI) {
        activation
                .enterCUI(CUI);
    }

//CONTACT US PAGE

    @Then("^click CONTACT US button$")
    public void click_CONTACT_US_button() {
        activation
                .clickContactUsButton();
    }

    @Then("^verify CONTACT page$")
    public void verify_CONTACT_page() {
        activation
                .verifyContactUsTitle();
    }

}
