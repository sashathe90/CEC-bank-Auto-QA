package steps.cash;

import appObjects.cash.CashObjects;
import io.cucumber.java.Before;
import io.cucumber.java.en.Then;
import testSetup.Base;

import java.io.FileInputStream;
import java.io.IOException;

public class CashSteps extends Base {

    private final Base base;

    public CashSteps(Base base) {
        this.base = base;
    }

    protected CashObjects cash;

    @Before
    public void getData() throws IOException {
        prop.load(new FileInputStream(testData));
        config.load(new FileInputStream(configData));
        cash = new CashObjects(d);
    }

    @Then("click CASH WITHDRAWAL button$")
    public void click_CASH_WITHDRAWAL_button() {
        cash
                .clickCashButtonOnBurger();
    }

    @Then("click CASH WITHDRAWAL WITHOUT CARD button$")
    public void click_CASH_WITHDRAWAL_WITHOUT_CARD_button() {
        cash
                .clickCashCardButtonOnBurger();
    }

    @Then("^click CASH WITHDRAWAL WITHOUT CARD INFO button$")
    public void click_CASH_WITHDRAWAL_WITHOUT_CARD_INFO_button(){
        cash
                .clickCashCardInfo();
    }

    @Then("click SELECT THE ACCOUNT field")
    public void click_SELECT_THE_ACCOUNT_field() {
        cash
                .clickSelectAccountField();
    }

    @Then("click SELECT THE AMOUNT1 field$")
    public void click_SELECT_THE_AMOUNT1_field() {
        cash
                .clickSelectAmountField1();
    }

    @Then("click 50 RON field")
    public void click_50_RON_field() {
        cash
                .click50RonField();
    }

    @Then("^click I AGREE WITH COMMISSION TARIFF toggle button$")
    public void click_I_AGREE_WITH_COMMISSION_TARIFF_toggle_button(){
        cash
                .clickIAgreeTariff();
    }

    @Then("^click GENERATE CODE button$")
    public void click_GENERATE_CODE_button() {
        cash
                .clickGenerate();
    }

    @Then("click CASH WITHDRAWAL SCHEDULING button$")
    public void click_CASH_WITHDRAWAL_SCHEDULING_button() {
        cash
                .clickCashCard1ButtonOnBurger();
    }

    @Then("click THREE POINTS button$")
    public void click_THREE_POINTS_button() {
        cash
                .clickThreePoints();
    }

    @Then("click SCHEDULE AMENDMENT button$")
    public void click_SCHEDULE_AMENDMENT_button() {
        cash
                .clickScheduleAmendment();
    }

    @Then("click COUNTY field")
    public void click_COUNTY_field() {
        cash
                .clickCountyField();
    }

    @Then("click FIRST COUNTY field")
    public void click_FIRST_COUNTY_field() {
        cash
                .clickFirstCountyField();
    }

    @Then("click UNIT TRADE NAME field")
    public void click_UNIT_TRADE_NAME_field() {
        cash
                .clickUnitNameField();
    }

    @Then("click SCHEDULE CANCELLATION button$")
    public void click_SCHEDULE_CANCELLATION_button() {
        cash
                .clickScheduleCancellation();
    }

    @Then("click ADDING SCHEDULING button$")
    public void click_ADDING_SCHEDULING_button() {
        cash
                .clickAddingSchedulingBtn();
    }

    @Then("^enter (.*?) in series and number field$")
    public void enter_ID_NUMBER_in_series_and_number_field(String idNumberSearch) {
        cash
                .enterIdNumberSearch(idNumberSearch);
    }

}