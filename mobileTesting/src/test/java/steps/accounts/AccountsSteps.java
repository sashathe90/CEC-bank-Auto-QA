package steps.accounts;

import appObjects.accounts.AccountsObjects;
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

public class AccountsSteps extends Base {

    private final Base base;
    public AccountsSteps(Base base) {
        this.base = base;
    }

    protected AccountsObjects account;

    @Before
    public void getData() throws IOException {
        prop.load(new FileInputStream(testData));
        config.load(new FileInputStream(configData));
        account = new AccountsObjects(d);
    }

    @Then("click ACCOUNTS button$")
    public void click_ACCOUNTS_button() {
        account
                .clickAccountsButtonOnBurger();
    }

    @Then("open CURRENT page$")
    public void open_CURRENT_page() {
        account
                .clickCurrentButton();
    }

    @Then("open CARDS page$")
    public void open_CARDS_page() {
        account
                .clickCardsButton();
    }

    @Then("open SAVINGS page$")
    public void open_SAVINGS_page() {
        account
                .clickSavingsButton();
    }

    @Then("open LOANS page$")
    public void open_LOANS_page() {
        account
                .clickLoansButton();
    }

    @Then("open CURRENT account$")
    public void open_CURRENT_account() {
        account
                .clickCurrentAccount();
    }

    @Then("open CARDS account$")
    public void open_CARDS_account() {
        account
                .clickCardsAccount();
    }

    @Then("open SAVINGS account$")
    public void open_SAVINGS_account() {
        account
                .clickSavingsAccount();
    }

    @Then("open LOANS account$")
    public void open_LOANS_account() {
        account
                .clickLoansAccount();
    }

    @Then("click SHARE button$")
    public void click_SHARE_button() {
        account
                .clickShareButton();
    }

    @Then("click COPY button$")
    public void click_COPY_button() {
        account
                .clickCopyButton();
    }

    @Then("click SHARE button1$")
    public void click_SHARE_button1() {
        account
                .clickShareButton1();
    }

    @Then("click COPY$")
    public void click_COPY() {
        account
                .clickCopy();
    }

    @Then("click QR CODE button$")
    public void click_QR_CODE_button() {
        account
                .clickQRButton();
    }

    @Then("click SHARE button2$")
    public void click_SHARE_button2() {
        account
                .clickShareButton2();
    }

    @Then("click PAY button1$")
    public void click_PAY_button1() {
        account
                .clickPayButton1();
    }

    @Then("click REPAY button$")
    public void click_REPAY_button() {
        account
                .clickRepayButton();
    }

    @Then("click INFO button$")
    public void click_INFO_button() {
        account
                .clickInfoButton();
    }


    @Then("click LIQUIDATE button$")
    public void click_LIQUIDATE_button() {
        account
                .clickLiquidateButton();
    }

    @Then("click on CONTAINER MENU screen$")
    public void click_on_CONTAINER_MENU_screen() {
        account
                .clickContainerMenuScreen();
    }

    @Then("click HIDE button$")
    public void click_HIDE_button() {
        account
                .clickHideButton();
    }

    @Then("^click OK button on info message screen2$")
    public void click_OK_button_on_info_message_screen2() {
        account
                .clickOkInfo2();
    }

    @Then("^click CANCEL button on info message screen2$")
    public void click_CANCEL_button_on_info_message_screen2() {
        account
                .clickCancelInfo2();
    }

    @Then("^click CANCEL button3$")
    public void click_CANCEL_button3() {
        account
                .clickCancel3();
    }

    @Then("open OTHER ACCOUNTS field$")
    public void open_OTHER_ACCOUNTS_field() {
        account
                .clickOtherAccField();
    }

    @Then("open OTHER ACCOUNTS field1$")
    public void open_OTHER_ACCOUNTS_field1() {
        account
                .clickOtherAccField1();
    }

    @Then("click SHOW button$")
    public void click_SHOW_button() {
        account
                .clickShowButton();
    }

    @Then("click SHOW HIDDEN icon$")
    public void click_SHOW_HIDDEN_icon() {
        account
                .clickShowHiddenIcon();
    }

    @Then("click SHOW HIDDEN icon1$")
    public void click_SHOW_HIDDEN_icon1() {
        account
                .clickShowHiddenIcon1();
    }

    @Then("click DETAILS button$")
    public void click_DETAILS_button() {
        account
                .clickDetailsButton();
    }

    @Then("click BACK button2$")
    public void click_BACK_button2() {
        account
                .clickBackButton2();
    }

    @Then("click EDIT ALLIAS button$")
    public void click_EDIT_ALLIAS_button() {
        account
                .clickEditAlliasButton();
    }

    @Then("click CLOSE button$")
    public void click_CLOSE_button() {
        account
                .clickCloseButton();
    }

    @Then("click RESET button$")
    public void click_RESET_button() {
        account
                .clickResetButton();
    }

    @Then("^enter (.*?) in allias name field$")
    public void enter_ALLIAS_NAME_in_allias_name_field(String allias) {
        account
                .enterAllias(allias);
    }

    @Then("click OK button2$")
    public void click_OK_button2() {
        account
                .clickOKButton2();
    }

    @Then("click OK button3$")
    public void click_OK_button3() {
        account
                .clickOKButton3();
    }

    @Then("click BLOCKED AMOUNT button$")
    public void click_BLOCKED_AMOUNT_button() {
        account
                .clickBlockedAmountButton();
    }

    @Then("click on BLOCKED AMOUNT field$")
    public void click_on_BLOCKED_AMOUNT_field() {
        account
                .clickBlockedAmountFieldButton();
    }

    @Then("click SHARE button3$")
    public void click_SHARE_button3() {
        account
                .clickShareButton3();
    }

    @Then("click PAY button2$")
    public void click_PAY_button2() {
        account
                .clickPayButton2();
    }

    @Then("click HIDE button1$")
    public void click_HIDE_button1() {
        account
                .clickHideButton1();
    }

    @Then("click HIDE button2$")
    public void click_HIDE_button2() {
        account
                .clickHideButton2();
    }

    @Then("click LAST MONTH button$")
    public void click_LAST_MONTH_button() {
        account
                .clickLastMonthButton();
    }

    @Then("click 3 MONTH button$")
    public void click_3_MONTH_button() {
        account
                .click3MonthButton();
    }

    @Then("click LAST WEEK button$")
    public void click_LAST_WEEK_button() {
        account
                .clickLastWeekButton();
    }

    @Then("click LIST button$")
    public void click_LIST_button() {
        account
                .clickListButton();
    }

    @Then("click SOURCE ACCOUNT field1$")
    public void click_SOURCE_ACCOUNT_field1() {
        account
                .clickSourceAccField1();
    }

    @Then("click FILTER button$")
    public void click_FILTER_button() {
        account
                .clickFilterButton();
    }

    @Then("click LIQUIDATE button1$")
    public void click_LIQUIDATE_button1() {
        account
                .clickLiquidateButton1();
    }

    @Then("click LIQUIDATE button2$")
    public void click_LIQUIDATE_button2() {
        account
                .clickLiquidateButton2();
    }

    @Then("click START DATE field1")
    public void click_START_DATE_field1() {
        account
                .clickStartDateField1();
    }

    @Then("click END DATE field")
    public void click_END_DATE_field() {
        account
                .clickEndDateField();
    }

    @Then("^enter (.*?) in minimum amount field$")
    public void enter_AMOUNT_in_minimum_amount_field(String minAmount) {
        account
                .enterMinAmount(minAmount);
    }

    @Then("^enter (.*?) in maximum amount field1$")
    public void enter_AMOUNTFIRST_in_maximum_amount_field1(String maxAmount1) {
        account
                .enterMaxAmountfirst1(maxAmount1);
    }

    @Then("click SHOW RESULTS button$")
    public void click_SHOW_RESULTS_button() {
        account
                .clickShowResultsButton();
    }

    @Then("click FIRST TRANSACTION field$")
    public void click_FIRST_TRANSACTION_field() {
        account
                .clickFirstTranField();
    }

    @Then("^click DOWNLOAD PDF button3$")
    public void click_DOWNLOAD_PDF_button3(){
        account
                .clickDownloadPdf3();
    }


}