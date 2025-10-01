package appObjects.accounts;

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
//import org.openqa.selenium.interactions.Actions;
//import java.time.Duration;

public class AccountsObjects extends Base {

    public AccountsObjects(AppiumDriver driver) {
        d = driver;
        PageFactory.initElements(new AppiumFieldDecorator(driver), this);
    }

    //@iOSXCUITFindBy(accessibility = "payments")
    @AndroidFindBy(xpath = "//android.widget.TextView[@resource-id='hr.asseco.android.jimba.cecro.atest:id/text_menu' and @text='Accounts']")
    public WebElement accountsBtnOnBurger;
    public AccountsObjects clickAccountsButtonOnBurger() {
        wait(accountsBtnOnBurger);
        clickOnElement(accountsBtnOnBurger);
        clickOnElement(accountsBtnOnBurger);
        return this;
    }

    @iOSXCUITFindBy(accessibility = "Transfer Between Own Accounts")
    @AndroidFindBy(xpath = "//android.widget.TextView[@resource-id='hr.asseco.android.jimba.cecro.atest:id/text_submenu' and @text='Current']")
    public WebElement currentBtn;
    public AccountsObjects clickCurrentButton() {
        wait(currentBtn);
        clickOnElement(currentBtn);
        return this;
    }

    @iOSXCUITFindBy(accessibility = "Transfer Between Own Accounts")
    @AndroidFindBy(xpath = "//android.widget.TextView[@resource-id='hr.asseco.android.jimba.cecro.atest:id/text_submenu' and @text='Cards']")
    public WebElement cardsBtn;
    public AccountsObjects clickCardsButton() {
        wait(cardsBtn);
        clickOnElement(cardsBtn);
        return this;
    }

    @iOSXCUITFindBy(accessibility = "Transfer Between Own Accounts")
    @AndroidFindBy(xpath = "//android.widget.TextView[@resource-id='hr.asseco.android.jimba.cecro.atest:id/text_submenu' and @text='Savings products']")
    public WebElement savingsBtn;
    public AccountsObjects clickSavingsButton() {
        wait(savingsBtn);
        clickOnElement(savingsBtn);
        return this;
    }

    @iOSXCUITFindBy(accessibility = "Transfer Between Own Accounts")
    @AndroidFindBy(xpath = "//android.widget.TextView[@resource-id='hr.asseco.android.jimba.cecro.atest:id/text_submenu' and @text='Loans']")
    public WebElement loansBtn;
    public AccountsObjects clickLoansButton() {
        wait(loansBtn);
        clickOnElement(loansBtn);
        return this;
    }

    @iOSXCUITFindBy(accessibility = "Transfer Between Own Accounts")
    @AndroidFindBy(xpath = "//android.widget.TextView[@resource-id='hr.asseco.android.jimba.cecro.atest:id/tvAccountName' and @text='Auto Testing']")
    public WebElement currentAcc;
    public AccountsObjects clickCurrentAccount() {
        wait(currentAcc);
        clickOnElement(currentAcc);
        return this;
    }

    @iOSXCUITFindBy(accessibility = "Transfer Between Own Accounts")
    @AndroidFindBy(xpath = "//android.widget.TextView[@resource-id='hr.asseco.android.jimba.cecro.atest:id/tvAccountName' and @text='Auto Testing Card']")
    public WebElement cardsAcc;
    public AccountsObjects clickCardsAccount() {
        wait(cardsAcc);
        clickOnElement(cardsAcc);
        return this;
    }

    @iOSXCUITFindBy(accessibility = "Transfer Between Own Accounts")
    @AndroidFindBy(xpath = "//android.widget.TextView[@resource-id='hr.asseco.android.jimba.cecro.atest:id/tvAccountName' and @text='Auto Testing Saving']")
    public WebElement savingsAcc;
    public AccountsObjects clickSavingsAccount() {
        wait(savingsAcc);
        clickOnElement(savingsAcc);
        return this;
    }

    @iOSXCUITFindBy(accessibility = "Transfer Between Own Accounts")
    @AndroidFindBy(xpath = "//android.widget.TextView[@resource-id='hr.asseco.android.jimba.cecro.atest:id/tvAccountName' and @text='Auto Testing Loan']")
    public WebElement loansAcc;
    public AccountsObjects clickLoansAccount() {
        wait(loansAcc);
        clickOnElement(loansAcc);
        return this;
    }

    //@iOSXCUITFindBy(accessibility = "payments")
    @AndroidFindBy(xpath = "//android.widget.Button[@resource-id='hr.asseco.android.jimba.cecro.atest:id/btnShare']")
    public WebElement shareBtn;
    public AccountsObjects clickShareButton() {
        scrollToElement("down", shareBtn);
        wait(shareBtn);
        clickOnElement(shareBtn);
        return this;
    }

    //@iOSXCUITFindBy(accessibility = "payments")
    @AndroidFindBy(xpath = "//android.widget.Button[@resource-id='hr.asseco.android.jimba.cecro.atest:id/btn_copy']")
    public WebElement copyBtn;
    public AccountsObjects clickCopyButton() {
        wait(copyBtn);
        clickOnElement(copyBtn);
        return this;
    }

    //@iOSXCUITFindBy(accessibility = "payments")
    @AndroidFindBy(xpath = "//android.widget.Button[@resource-id='hr.asseco.android.jimba.cecro.atest:id/btn_share']")
    public WebElement shareBtn1;
    public AccountsObjects clickShareButton1() {
        wait(shareBtn1);
        clickOnElement(shareBtn1);
        return this;
    }

    //@iOSXCUITFindBy(accessibility = "payments")
    @AndroidFindBy(xpath = "//android.widget.TextView[@resource-id='android:id/text']")
    public WebElement copy;
    public AccountsObjects clickCopy() {
        wait(copy);
        clickOnElement(copy);
        return this;
    }

    //@iOSXCUITFindBy(accessibility = "payments")
    @AndroidFindBy(xpath = "//android.widget.Button[@resource-id='hr.asseco.android.jimba.cecro.atest:id/btn_generate_qr']")
    public WebElement qrBtn;
    public AccountsObjects clickQRButton() {
        wait(qrBtn);
        clickOnElement(qrBtn);
        return this;
    }

    //@iOSXCUITFindBy(accessibility = "payments")
    @AndroidFindBy(xpath = "//android.widget.Button[@resource-id='hr.asseco.android.jimba.cecro.atest:id/share_btn']")
    public WebElement shareBtn2;
    public AccountsObjects clickShareButton2() {
        wait(shareBtn2);
        clickOnElement(shareBtn2);
        return this;
    }

    //@iOSXCUITFindBy(accessibility = "payments")
    @AndroidFindBy(xpath = "//android.widget.Button[@resource-id='hr.asseco.android.jimba.cecro.atest:id/btnPayment']")
    public WebElement payBtn;
    public AccountsObjects clickPayButton1() {
        wait(payBtn);
        clickOnElement(payBtn);
        return this;
    }

    //@iOSXCUITFindBy(accessibility = "payments")
    @AndroidFindBy(xpath = "//android.widget.Button[@resource-id='hr.asseco.android.jimba.cecro.atest:id/btnReimbursement']")
    public WebElement repayBtn;
    public AccountsObjects clickRepayButton() {
        wait(repayBtn);
        clickOnElement(repayBtn);
        return this;
    }

    //@iOSXCUITFindBy(accessibility = "payments")
    @AndroidFindBy(xpath = "//android.widget.TextView[@resource-id='hr.asseco.android.jimba.cecro.atest:id/activationInfo']")
    public WebElement infoBtn;
    public AccountsObjects clickInfoButton() {
        wait(infoBtn);
        clickOnElement(infoBtn);
        return this;
    }

    //@iOSXCUITFindBy(accessibility = "payments")
    @AndroidFindBy(xpath = "//android.widget.Button[@resource-id='hr.asseco.android.jimba.cecro.atest:id/btnPayment']")
    public WebElement liquidateBtn;
    public AccountsObjects clickLiquidateButton() {
        scrollToElement("down", liquidateBtn);
        wait(liquidateBtn);
        clickOnElement(liquidateBtn);
        return this;
    }

    //@iOSXCUITFindBy(accessibility = "payments")
    @AndroidFindBy(xpath = "//android.widget.FrameLayout[@resource-id='hr.asseco.android.jimba.cecro.atest:id/container_menu']/android.widget.LinearLayout")
    public WebElement containerMenuScreen;
    public AccountsObjects clickContainerMenuScreen() {
        wait(containerMenuScreen);
        clickOnElement(containerMenuScreen);
        return this;
    }

    //@iOSXCUITFindBy(accessibility = "payments")
    @AndroidFindBy(xpath = "//android.widget.Button[@resource-id='hr.asseco.android.jimba.cecro.atest:id/btnHide']")
    public WebElement hideBtn;
    public AccountsObjects clickHideButton() {
        scrollToElement("down", hideBtn);
        wait(hideBtn);
        clickOnElement(hideBtn);
        return this;
    }

    @iOSXCUITFindBy(accessibility = "OK")
    @AndroidFindBy(xpath = "//android.widget.TextView[@resource-id='hr.asseco.android.jimba.cecro.atest:id/btn_confirm']")
    public WebElement okBtnInfo2;
    public AccountsObjects clickOkInfo2() {
        wait(okBtnInfo2);
        clickOnElement(okBtnInfo2);
        return this;
    }

    @iOSXCUITFindBy(accessibility = "OK")
    @AndroidFindBy(xpath = "//android.widget.TextView[@resource-id='hr.asseco.android.jimba.cecro.atest:id/btn_cancel']")
    public WebElement cancelBtnInfo2;
    public AccountsObjects clickCancelInfo2() {
        wait(cancelBtnInfo2);
        clickOnElement(cancelBtnInfo2);
        return this;
    }

    @iOSXCUITFindBy(accessibility = "OK")
    @AndroidFindBy(xpath = "//android.widget.Button[@resource-id='hr.asseco.android.jimba.cecro.atest:id/btnDepositCancel']")
    public WebElement cancelBtn2;
    public AccountsObjects clickCancel3() {
        wait(cancelBtn2);
        clickOnElement(cancelBtn2);
        return this;
    }

    @iOSXCUITFindBy(accessibility = "Transfer Between Own Accounts")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Other accounts']")
    public WebElement otherAccField;
    public AccountsObjects clickOtherAccField() {
        scrollToElement("down", otherAccField);
        wait(otherAccField);
        clickOnElement(otherAccField);
        return this;
    }

    @iOSXCUITFindBy(accessibility = "Transfer Between Own Accounts")
    @AndroidFindBy(xpath = "//android.widget.LinearLayout[@resource-id='hr.asseco.android.jimba.cecro.atest:id/layoutOtherAccount']")
    public WebElement otherAccField1;
    public AccountsObjects clickOtherAccField1() {
        scrollToElement("down", otherAccField1);
        wait(otherAccField1);
        clickOnElement(otherAccField1);
        return this;
    }

    //@iOSXCUITFindBy(accessibility = "payments")
    @AndroidFindBy(xpath = "//android.widget.Button[@resource-id='hr.asseco.android.jimba.cecro.atest:id/btnShow']")
    public WebElement showBtn;
    public AccountsObjects clickShowButton() {
        scrollToElement("down", showBtn);
        wait(showBtn);
        clickOnElement(showBtn);
        return this;
    }

    //@iOSXCUITFindBy(accessibility = "payments")
    @AndroidFindBy(xpath = "(//android.widget.ImageView[@content-desc='Show hidden'])[1]")
    public WebElement showHiddenIcon;
    public AccountsObjects clickShowHiddenIcon() {
        wait(showHiddenIcon);
        clickOnElement(showHiddenIcon);
        return this;
    }

    //@iOSXCUITFindBy(accessibility = "payments")
    @AndroidFindBy(xpath = "//android.widget.ImageView[@content-desc='Show hidden']")
    public WebElement showHiddenIcon1;
    public AccountsObjects clickShowHiddenIcon1() {
        wait(showHiddenIcon1);
        clickOnElement(showHiddenIcon1);
        return this;
    }

    //@iOSXCUITFindBy(accessibility = "payments")
    @AndroidFindBy(xpath = "//android.widget.Button[@resource-id='hr.asseco.android.jimba.cecro.atest:id/btnDetails']")
    public WebElement detailsBtn;
    public AccountsObjects clickDetailsButton() {
        scrollToElement("down", detailsBtn);
        wait(detailsBtn);
        clickOnElement(detailsBtn);
        return this;
    }

    //@iOSXCUITFindBy(accessibility = "payments")
    @AndroidFindBy(xpath = "//android.widget.ImageView[@resource-id='hr.asseco.android.jimba.cecro.atest:id/backBtn']")
    public WebElement backBtn2;
    public AccountsObjects clickBackButton2() {
        sleep(10000);
        wait(backBtn2);
        clickOnElement(backBtn2);
        return this;
    }

    //@iOSXCUITFindBy(accessibility = "payments")
    @AndroidFindBy(xpath = "//android.widget.ImageView[@resource-id='hr.asseco.android.jimba.cecro.atest:id/btnEditAllias']")
    public WebElement editAlliasBtn;
    public AccountsObjects clickEditAlliasButton() {
        sleep(5000);
        wait(editAlliasBtn);
        clickOnElement(editAlliasBtn);
        return this;
    }

    //@iOSXCUITFindBy(accessibility = "payments")
    @AndroidFindBy(xpath = "//android.widget.ImageView[@resource-id='hr.asseco.android.jimba.cecro.atest:id/btnClose']")
    public WebElement closeBtn;
    public AccountsObjects clickCloseButton() {
        wait(closeBtn);
        clickOnElement(closeBtn);
        return this;
    }

    //@iOSXCUITFindBy(accessibility = "payments")
    @AndroidFindBy(xpath = "//android.widget.TextView[@resource-id='hr.asseco.android.jimba.cecro.atest:id/btnReset']")
    public WebElement resetBtn;
    public AccountsObjects clickResetButton() {
        wait(resetBtn);
        clickOnElement(resetBtn);
        return this;
    }

    @iOSXCUITFindBy(accessibility = "edit_amount")
    @AndroidFindBy(xpath = "//android.widget.EditText[@resource-id='hr.asseco.android.jimba.cecro.atest:id/edAlias']")
    public WebElement alliasField;
    public AccountsObjects enterAllias(String allias) {
        wait(alliasField);
        typeInProperty(alliasField, allias);
        return this;
    }

    //@iOSXCUITFindBy(accessibility = "payments")
    @AndroidFindBy(xpath = "//android.widget.TextView[@resource-id='hr.asseco.android.jimba.cecro.atest:id/btnConfirm']")
    public WebElement okBtn2;
    public AccountsObjects clickOKButton2() {
        wait(okBtn2);
        clickOnElement(okBtn2);
        return this;
    }

    //@iOSXCUITFindBy(accessibility = "payments")
    @AndroidFindBy(xpath = "//android.widget.Button[@resource-id='hr.asseco.android.jimba.cecro.atest:id/hintBtnOk']")
    public WebElement okBtn3;
    public AccountsObjects clickOKButton3() {
        wait(okBtn3);
        clickOnElement(okBtn3);
        return this;
    }

    //@iOSXCUITFindBy(accessibility = "payments")
    @AndroidFindBy(xpath = "//android.widget.RelativeLayout[@resource-id='hr.asseco.android.jimba.cecro.atest:id/blockedparent']")
    public WebElement blockedAmountBtn;
    public AccountsObjects clickBlockedAmountButton() {
        wait(blockedAmountBtn);
        clickOnElement(blockedAmountBtn);
        return this;
    }

    //@iOSXCUITFindBy(accessibility = "payments")
    @AndroidFindBy(xpath = "(//android.widget.LinearLayout[@resource-id='hr.asseco.android.jimba.cecro.atest:id/transactionView'])[1]/android.widget.LinearLayout")
    public WebElement blockedAmountfieldBtn;
    public AccountsObjects clickBlockedAmountFieldButton() {
        wait(blockedAmountfieldBtn);
        clickOnElement(blockedAmountfieldBtn);
        return this;
    }

    //@iOSXCUITFindBy(accessibility = "payments")
    @AndroidFindBy(xpath = "//android.widget.Button[@resource-id='hr.asseco.android.jimba.cecro.atest:id/button_share']")
    public WebElement shareBtn3;
    public AccountsObjects clickShareButton3() {
        wait(shareBtn3);
        clickOnElement(shareBtn3);
        return this;
    }

    //@iOSXCUITFindBy(accessibility = "payments")
    @AndroidFindBy(xpath = "//android.widget.Button[@resource-id='hr.asseco.android.jimba.cecro.atest:id/button_payment']")
    public WebElement payBtn2;
    public AccountsObjects clickPayButton2() {
        wait(payBtn2);
        clickOnElement(payBtn2);
        return this;
    }

    //@iOSXCUITFindBy(accessibility = "payments")
    @AndroidFindBy(xpath = "//android.widget.Button[@resource-id='hr.asseco.android.jimba.cecro.atest:id/btnHide']")
    public WebElement hideBtn1;
    public AccountsObjects clickHideButton1() {
        wait(hideBtn1);
        clickOnElement(hideBtn1);
        return this;
    }

    //@iOSXCUITFindBy(accessibility = "payments")
    @AndroidFindBy(xpath = "//android.widget.Button[@resource-id='hr.asseco.android.jimba.cecro.atest:id/button_show_hide_acc']")
    public WebElement hideBtn2;
    public AccountsObjects clickHideButton2() {
        wait(hideBtn2);
        clickOnElement(hideBtn2);
        return this;
    }

    //@iOSXCUITFindBy(accessibility = "payments")
    @AndroidFindBy(xpath = "//android.widget.LinearLayout[@content-desc='LAST MONTH']")
    public WebElement lastMonthBtn;
    public AccountsObjects clickLastMonthButton() {
        wait(lastMonthBtn);
        clickOnElement(lastMonthBtn);
        return this;
    }

    //@iOSXCUITFindBy(accessibility = "payments")
    @AndroidFindBy(xpath = "//android.widget.LinearLayout[@content-desc='3 MONTHS']")
    public WebElement threeMonthBtn;
    public AccountsObjects click3MonthButton() {
        wait(threeMonthBtn);
        clickOnElement(threeMonthBtn);
        return this;
    }

    //@iOSXCUITFindBy(accessibility = "payments")
    @AndroidFindBy(xpath = "//android.widget.LinearLayout[@content-desc='LAST WEEK']")
    public WebElement lastWeekBtn;
    public AccountsObjects clickLastWeekButton() {
        wait(lastWeekBtn);
        clickOnElement(lastWeekBtn);
        return this;
    }

    //@iOSXCUITFindBy(accessibility = "payments")
    @AndroidFindBy(xpath = "//android.widget.Button[@resource-id='hr.asseco.android.jimba.cecro.atest:id/transactionsFilter']")
    public WebElement listBtn;
    public AccountsObjects clickListButton() {
        scrollToElement("down", listBtn);
        wait(listBtn);
        clickOnElement(listBtn);
        return this;
    }

    @iOSXCUITFindBy(accessibility = "Transfer Between Own Accounts")
    @AndroidFindBy(xpath = "//android.widget.TextView[@resource-id='hr.asseco.android.jimba.cecro.atest:id/accountsTV']")
    public WebElement sourceAccField1;
    public AccountsObjects clickSourceAccField1() {
        wait(sourceAccField1);
        clickOnElement(sourceAccField1);
        return this;
    }

    //@iOSXCUITFindBy(accessibility = "payments")
    @AndroidFindBy(xpath = "//android.widget.TextView[@resource-id='hr.asseco.android.jimba.cecro.atest:id/filterTV']")
    public WebElement filterBtn;
    public AccountsObjects clickFilterButton() {
        wait(filterBtn);
        clickOnElement(filterBtn);
        return this;
    }

    //@iOSXCUITFindBy(accessibility = "payments")
    @AndroidFindBy(xpath = "//android.widget.Button[@resource-id='hr.asseco.android.jimba.cecro.atest:id/btnDepositConfirm']")
    public WebElement liquidateBtn1;
    public AccountsObjects clickLiquidateButton1() {
        wait(liquidateBtn1);
        clickOnElement(liquidateBtn1);
        return this;
    }

    //@iOSXCUITFindBy(accessibility = "payments")
    @AndroidFindBy(xpath = "//android.widget.Button[@resource-id='hr.asseco.android.jimba.cecro.atest:id/button_close_account']")
    public WebElement liquidateBtn2;
    public AccountsObjects clickLiquidateButton2() {
        wait(liquidateBtn2);
        clickOnElement(liquidateBtn2);
        return this;
    }

    @iOSXCUITFindBy(accessibility = "Source_Account")
    @AndroidFindBy(xpath = "//android.widget.EditText[@resource-id='hr.asseco.android.jimba.cecro.atest:id/edit_date']")
    public WebElement startDateField1;
    public AccountsObjects clickStartDateField1() {
        wait(startDateField1);
        clickOnElement(startDateField1);
        return this;
    }

    @iOSXCUITFindBy(accessibility = "Source_Account")
    @AndroidFindBy(xpath = "//android.widget.EditText[@resource-id='hr.asseco.android.jimba.cecro.atest:id/edit_date2']")
    public WebElement endDateField;
    public AccountsObjects clickEndDateField() {
        wait(endDateField);
        clickOnElement(endDateField);
        return this;
    }

    @iOSXCUITFindBy(accessibility = "edit_text_1")
    @AndroidFindBy(xpath = "//android.widget.EditText[@resource-id='hr.asseco.android.jimba.cecro.atest:id/edit_min']")
    public WebElement minAmountField;
    public AccountsObjects enterMinAmount(String minAmount){
        wait(minAmountField);
        typeInProperty(minAmountField,minAmount);
        return this;
    }

    @iOSXCUITFindBy(accessibility = "edit_text_1")
    @AndroidFindBy(xpath = "//android.widget.EditText[@resource-id='hr.asseco.android.jimba.cecro.atest:id/edit_max']")
    public WebElement maxAmountField1;
    public AccountsObjects enterMaxAmountfirst1(String maxAmount1){
        wait(maxAmountField1);
        typeInProperty(maxAmountField1,maxAmount1);
        return this;
    }

    //@iOSXCUITFindBy(accessibility = "payments")
    @AndroidFindBy(xpath = "//android.widget.Button[@resource-id='hr.asseco.android.jimba.cecro.atest:id/button_filter']")
    public WebElement showResultsBtn;
    public AccountsObjects clickShowResultsButton() {
        scrollToElement("down", showResultsBtn);
        wait(showResultsBtn);
        clickOnElement(showResultsBtn);
        return this;
    }

    //@iOSXCUITFindBy(accessibility = "payments")
    @AndroidFindBy(xpath = "(//android.widget.LinearLayout[@resource-id='hr.asseco.android.jimba.cecro.atest:id/transactionView'])[1]/android.widget.LinearLayout")
    public WebElement firstTranField;
    public AccountsObjects clickFirstTranField() {
        sleep(5000);
        scrollToElement("down", firstTranField);
        wait(firstTranField);
        clickOnElement(firstTranField);
        return this;
    }

    @iOSXCUITFindBy(accessibility = "history_button")
    @AndroidFindBy(xpath = "//android.widget.Button[@resource-id='hr.asseco.android.jimba.cecro.atest:id/buttonDownloadPdf']")
    public WebElement downloadPdfBtn3;
    public AccountsObjects clickDownloadPdf3(){
        clickOnElement(downloadPdfBtn3);
        return this;
    }

}
