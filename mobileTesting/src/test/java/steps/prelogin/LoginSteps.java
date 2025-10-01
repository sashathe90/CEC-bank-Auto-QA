package steps.prelogin;

import appObjects.preLogin.LoginObjects;
import io.cucumber.java.Before;
import io.cucumber.java.en.Then;
import testSetup.Base;

import java.io.FileInputStream;
import java.io.IOException;

public class LoginSteps extends Base{

    private final Base base;
    public LoginSteps(Base base) {
        this.base = base;
    }

    protected LoginObjects login;

    @Before
    public void getData() throws IOException {
        prop.load(new FileInputStream(testData));
        config.load(new FileInputStream(configData));
        login = new LoginObjects(d);
    }

//LOGGING IN

    @Then("^verify activated app is open$")
    public void verify_activated_app_is_open(){
        login
                .verifyActivatedApp();
    }

    @Then("^click ENTER YOUR ACCOUNT button$")
    public void click_ENTER_YOUR_ACCOUNT_button(){
        login
                .clickEnterYourAccount();
    }

    @Then("^verify ENTER PIN title$")
    public void verify_ENTER_PIN_title(){
        login
                .verifyEnterPinTitle();
    }

    //@Then("^enter (.*?) number$")
    //public void enter_PIN_number(String pin){
    //    login
    //            .enterPinNumber(pin);
    //}

    //@Then("^enter PIN number$")
    //public void enter_PIN_number() {
      //  // цифры берём из testData.properties
        //login.enterPinNumber(prop.getProperty("6_DIGITS_PIN")); // 010617
    //}

    @Then("^enter PIN number$")
    public void enter_PIN_number() {
        login.enterPinNumber(prop.getProperty("6_DIGITS_PIN"));
    }


    @Then("^verify HOME page$")
    public void verify_HOME_page() {
        login
                .verifyHomePageLogo();
    }


}
