package testSetup;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.service.local.AppiumDriverLocalService;
import io.cucumber.java.Scenario;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.*;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.remote.RemoteWebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;
import testSetup.appiumSetup.DataSource;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.datatransfer.DataFlavor;
import java.awt.datatransfer.UnsupportedFlavorException;
import java.awt.image.BufferedImage;
import java.awt.image.DataBufferByte;
import java.awt.image.WritableRaster;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.net.ServerSocket;
import java.nio.file.Files;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.*;
import static org.assertj.core.api.Assertions.assertThat;
import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

public class Base {

//THIS BASE CLASS, IT IS USED FOR DECLARING DRIVER, LOCATIONS, OBJECTS, AND GLOBAL METHODS

//DRIVER VARIABLES
    public static AppiumDriver d;
    public static AppiumDriverLocalService service;

//EXTENT REPORT VARIABLES
    Scenario scn;
    //public static ExtentCucumberAdapter extent;
    public static String testName;
    public static String featureName;
    public static String appVersion;
    public static String activationCode;
    public static String scenarioName;
    public static String reportLocation = System.getProperty("user.dir") + "/test-output/";
    public static String screenshotLocation = reportLocation + getcurrentdate()+ ".png";
    public static String screenshotFile = getcurrentdate() + ".png";

    //PROPERTY FILES
    protected static Properties prop = new Properties();
    protected static Properties mobProp = new Properties();
    protected static Properties config = new Properties();
    public static String testData = "src//test//resources//properties//testData.properties";
    public String mobData = "src//test//resources//properties//mobData.properties";
    public static String configData = System.getProperty("user.dir").replace("mobileTesting","")+"config.properties";


    //GENERAL METHODS
    public void captureScreenshot(AppiumDriver d) throws IOException {

        //Take screenshot of failed step
        File src = ((TakesScreenshot) d).getScreenshotAs(OutputType.FILE);
        screenshotLocation = reportLocation+"//screenshots//" + getcurrentdate()+".png";
        File target = new File(screenshotLocation);
        FileUtils.copyFile(src,target);
    }

    public static boolean checkIfServerIsRunning(int port) {
        boolean isServerRunning = false;

        ServerSocket serverSocket;
        try {
            serverSocket = new ServerSocket(port);
            serverSocket.close();
        } catch (IOException e) {
            isServerRunning = true;
        } finally {
            serverSocket = null;
        }
        return isServerRunning;
    }

    public void sleep()  {
        String str = DataSource.getSleep();
        try {
            Thread.sleep(Long.parseLong(str));
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    public void sleep(long time)
    {
        try
        {
            Thread.sleep(time);
        }
        catch (InterruptedException e)
        {
            e.printStackTrace();
        }}

    public void wait(WebElement element){
        String errorMessage = element.toString() + " element is not found";

        Wait<AppiumDriver> wait = new FluentWait<>(d)
                .withTimeout(Duration.ofSeconds(Long.parseLong(DataSource.getWait())))
                .pollingEvery(Duration.ofMillis(500))
                .ignoring(NoSuchElementException.class)
                .ignoring(TimeoutException.class);
        try {
            wait.until(ExpectedConditions.visibilityOf(element));
        }
        catch(TimeoutException e){
            if(!isElementPresent(element)){
                throw new Error(errorMessage);
            }
        }
    }

    public void clickOnElement(WebElement element){
        String errorMessage = element.toString() + " element is not found";

        Wait<AppiumDriver> wait = new FluentWait<>(d)
                .withTimeout(Duration.ofSeconds(1))
                .pollingEvery(Duration.ofMillis(500));
        try {
            wait.until(ExpectedConditions.elementToBeClickable(element));
            element.click();
        }
        catch(TimeoutException e){
            if(!isElementPresent(element)){
                throw new Error(errorMessage);
            }
        }
    }


    public boolean isElementPresent(By locator) {
        try {
            d.findElement(locator);
            return true;
        } catch (NoSuchElementException e) {
            return false;
        }
    }

    public void waitForVisibility(By locator) {
        Wait<AppiumDriver> wait = new FluentWait<>(d)
                .withTimeout(Duration.ofSeconds(Long.parseLong(DataSource.getWait())))
                .pollingEvery(Duration.ofMillis(500))
                .ignoring(NoSuchElementException.class)
                .ignoring(TimeoutException.class);

        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
        } catch (TimeoutException e) {
            throw new Error(locator.toString() + " element is not visible");
        }
    }

    public void clickOnElement(By locator) {
        Wait<AppiumDriver> wait = new FluentWait<>(d)
                .withTimeout(Duration.ofSeconds(5))
                .pollingEvery(Duration.ofMillis(500))
                .ignoring(NoSuchElementException.class)
                .ignoring(TimeoutException.class);

        try {
            wait.until(ExpectedConditions.elementToBeClickable(locator));
            d.findElement(locator).click();
        } catch (TimeoutException e) {
            throw new Error(locator.toString() + " element is not clickable");
        }
    }



    public void waitLoop(WebElement element){
        int attempt = 0;
        while(!isElementPresent(element)){

            wait(element);
            attempt++;

            if(isElementPresent(element)){
                break;
            }
            else if(!isElementPresent(element) && attempt == 5) {
                String error = "COULD NOT FIND: " + element;
                throw new Error(error);
            }
        }
    }

    public void waitTimeout(WebElement element){
        String errorMessage = element.toString() + " element is not found";

        Wait<AppiumDriver> wait = new FluentWait<>(d)
                .withTimeout(Duration.ofSeconds(185))
                .pollingEvery(Duration.ofMillis(250))
                .ignoring(NoSuchElementException.class)
                .ignoring(TimeoutException.class);
        try {
            wait.until(ExpectedConditions.visibilityOf(element));
        }
        catch(TimeoutException e){
            if(!isElementPresent(element)){
                throw new Error(errorMessage);
            }
        }
    }

    //SWITCHERS AND SELECTORS
    public void switcher(WebElement element,String turn){
        switch(turn.toUpperCase()) {
            case "ON" :
                if(DataSource.getPlatform().equals("Android")){
                    if (element.getAttribute("checked").equals("false")){
                        element.click();
                        sleep();
                        wait(element);
                        assertEquals(element.getAttribute("checked"), "true");
                    }
                }else if(DataSource.getPlatform().equals("iOS")){
                    if (element.getAttribute("value").equals("0")){
                        element.click();
                        sleep();
                        wait(element);
                        assertEquals(element.getAttribute("value"), "1");
                    }
                }
                break;

            case "OFF" :
                if(DataSource.getPlatform().equals("Android")){
                    if (element.getAttribute("checked").equals("true")) {
                        element.click();
                        sleep();
                        wait(element);
                        assertEquals(element.getAttribute("checked"), "false");
                    }
                }else if(DataSource.getPlatform().equals("iOS")){
                    if (element.getAttribute("value").equals("1")) {
                        element.click();
                        sleep();
                        wait(element);
                        assertEquals(element.getAttribute("value"), "0");
                    }
                }
                break;

            default:
                break;
        }
    }

    public void agreementSwitcher(WebElement element,String turn){
        switch(turn.toUpperCase()) {
            case "ON" :
                if(DataSource.getPlatform().equals("Android")) {
                    if (element.getAttribute("checked").equals("false")) {
                        element.click();
                    }
                }else if(DataSource.getPlatform().equals("iOS")){
                    if(element.getAttribute("value").equals("0")) {
                        element.click();
                    }
                }
                break;

            case "OFF" :
                if(DataSource.getPlatform().equals("Android")) {
                    if (element.getAttribute("checked").equals("true")) {
                        element.click();
                    }
                }else if(DataSource.getPlatform().equals("iOS")){
                    if(element.getAttribute("value").equals("1")) {
                        element.click();
                    }
                }
                break;

            default:
                break;
        }
    }

    public void selector(String select) {
        try {
            if(DataSource.getPlatform().equals("iOS")){
                stringToElementByDescription(select).click();
            }
            else  {
            stringToElementByText(select).click();}
        }
        catch(NoSuchElementException e) {
            scrollToElementByText("down",select);
            if(DataSource.getPlatform().equals("iOS")){
                stringToElementByDescription(select).click();
            }
            else  {
            stringToElementByText(select).click();  }
        }
    }

    public void descriptionSelector(String select) {
        try {
            stringToElementByDescription(select).click();
            if(DataSource.getPlatform().equals("iOS")){
                stringToElementByDescription(select).click();
            }
        }
        catch(NoSuchElementException e) {
            scrollToElementByDescription("down",select);
            stringToElementByDescription(select).click();
            if(DataSource.getPlatform().equals("iOS")){
                stringToElementByDescription(select).click();
            }
        }
    }

    public void searchSelector(String template) {
        try {
            WebElement selectElement;
            if (DataSource.getPlatform().equals("Android")) {
                selectElement = d.findElement(By.xpath("//android.widget.TextView[contains(@text,'" + template + "')]"));
            } else {
                selectElement = d.findElement(By.xpath("//*[contains(@id," + template + ")]"));
            }
            selectElement.click();
        }
        catch(NoSuchElementException e) {
            scrollToElementByText("down",template);
            WebElement selectElement;
            if (DataSource.getPlatform().equals("Android")) {
                selectElement = d.findElement(By.xpath("//android.widget.TextView[contains(@text,'" + template + "')]"));
            } else {
                selectElement = d.findElement(By.xpath("//XCUIElementTypeStaticText[contains(@value,'" + template + "')]"));
            }
            selectElement.click();
        }

    }

    public void messageSelector(String message) {
        try {
            WebElement selectElement;
            if (DataSource.getPlatform().equals("Android")) {
                selectElement = d.findElement(By.xpath("//android.widget.TextView[@text='" + message + "']"));
            } else {
                selectElement = d.findElement(By.xpath("//*[@id," + message + "]"));
            }
            selectElement.click();
        }
        catch(NoSuchElementException e) {
            scrollToElementByText("down",message);
            WebElement selectElement;
            if (DataSource.getPlatform().equals("Android")) {
                selectElement = d.findElement(By.xpath("//android.widget.TextView[@text='" + message + "')]"));
            } else {
                selectElement = d.findElement(By.xpath("//*[@id," + message + "]"));
            }
            selectElement.click();
        }

    }

    //ELEMENT METHODS
    public WebElement stringToButton(String select){

        WebElement selectElement;
        if (DataSource.getPlatform().equals("Android")) {
            selectElement = d.findElement(AppiumBy.xpath("//android.widget.Button[contains(@text,'" + select + "')]"));
        } else {
            selectElement = d.findElement(AppiumBy.xpath("//XCUIElementTypeButton[contains(@name,'" + select + "')]"));
        }
        return selectElement;
    }

    public WebElement stringToElementByText(String select){
        WebElement selectElement;
        if (DataSource.getPlatform().equals("Android")) {
            selectElement = d.findElement(AppiumBy.xpath("//*[contains(@text,'" + select + "')]"));
        } else {
            selectElement = d.findElement(AppiumBy.xpath("//XCUIElementTypeStaticText[contains(@name,'" + select + "')]"));
        }
        return selectElement;
    }

    public WebElement stringToElementByDescription(String description){
        WebElement selectElement;
        if (DataSource.getPlatform().equals("Android")) {
            selectElement = d.findElement(AppiumBy.xpath("//*[contains(@content-desc,'" + description + "')]"));
        } else {
            selectElement = d.findElement(AppiumBy.xpath("//*[contains(@name,'" + description + "')]"));
        }
        return selectElement;
    }

    public WebElement stringToElementById(String id){
        WebElement selectElement;
        if (DataSource.getPlatform().equals("Android")) {
            selectElement = d.findElement(By.xpath("//*[@resource-id='" + id + "']"));
        } else {
            selectElement = d.findElement(By.xpath("//*[@id='" + id + "']"));
        }
        return selectElement;
    }

    public WebElement transactionElement(String property){
        WebElement selectElement;
        String text = prop.getProperty(property);

        if (DataSource.getPlatform().equals("Android")) {
            selectElement = d.findElement(AppiumBy.xpath("//android.widget.TextView[@text='" + text + "']"));
        } else {
            selectElement = d.findElement(AppiumBy.xpath("//XCUIElementTypeStaticText[@name='" + text + "']"));

        }
        return selectElement;
    }

    //VERIFY METHODS
    public void verifyPage(WebElement el, String page) {
        String pageTitle = page.toUpperCase();
        String errorMessage = pageTitle + " page did not open";
        if(!isElementPresent(el)){
            throw new Error(errorMessage);
        }
    }

    public void verifyMessage(WebElement el, String message) {
        String pageTitle = message.toUpperCase();
        String errorMessage = pageTitle + " message did not show";
        if(!isElementPresent(el)){
            throw new Error(errorMessage);
        }
    }

    public void verifyAccountDetail(String accountDetail){
        String detail = prop.getProperty(accountDetail);
        String errorMessage = detail + " is not visible";
        if(!isElementPresent(stringToElementByText(detail))){
            throw new Error(errorMessage);
        }

    }

    public void verifyWrongPINText(String attempt, String text) {
        String pageTitle = text.toUpperCase();
        String errorMessage = pageTitle + " text did not show";
        if(!isElementPresent(stringToElementByText(attempt))){
            throw new Error(errorMessage);
        }
    }

    public void verifyElementText(WebElement el, String text) {
        String elementText = el.getText();
        String errorMessage = text + " text did not match with "+elementText;
        if(!elementText.contains(text)){
            throw new Error(errorMessage);
        }
    }

    protected boolean isElementPresent(WebElement el){
        try{
            WebDriverWait wait = new WebDriverWait(d, Duration.ofSeconds(1));
            wait.until(ExpectedConditions.visibilityOf(el));
            return true;
        }
        catch(NoSuchElementException | StaleElementReferenceException | TimeoutException e){
            return false;
        }
    }

    protected boolean isTextPresent(String text){
        try{
            WebDriverWait wait = new WebDriverWait(d, Duration.ofSeconds(2));
            wait.until(ExpectedConditions.visibilityOf(stringToElementByText(text)));
            return true;
        }
        catch(NoSuchElementException | StaleElementReferenceException | TimeoutException e){
            return false;
        }
    }

    protected boolean isDescriptionPresent(String text){
        try{
            WebDriverWait wait = new WebDriverWait(d, Duration.ofSeconds(2));
            wait.until(ExpectedConditions.visibilityOf(stringToElementByDescription(text)));
            return true;
        }
        catch(NoSuchElementException | StaleElementReferenceException | TimeoutException e){
            return false;
        }
    }

    protected boolean isElementSelected(WebElement el) {
        try {

            return el.isSelected();
        } catch (NoSuchElementException e) {
            return false;
        }
    }

    protected boolean isTextSelected(String text) {
        try {
            return stringToElementByText(text).isSelected();

        } catch (NoSuchElementException e) {
            return false;
        }
    }

    protected boolean isDescriptionSelected(String text){
        try{
            return stringToElementByDescription(text).isSelected();
        }
        catch(NoSuchElementException e){
            return false;
        }
    }

    public void verifyEnabled(WebElement el, String enabled){
        if(DataSource.getPlatform().equals("Android")){
            switch(enabled.toUpperCase()) {
                case "ON":
                    assertEquals(el.getAttribute("enabled"), "true");
                    break;

                case "OFF":
                    assertEquals(el.getAttribute("enabled"), "false");

                default:
                    break;
            }
        }

    }

    public void verifySelected(WebElement el, String enabled){
        switch(enabled.toUpperCase()) {
            case "ON":
                assertThat(el.getAttribute("selected").equals("true"));
                break;

            case "OFF":
                assertThat(el.getAttribute("selected").equals("false"));

            default:
                break;
        }
    }

    public void verifier(WebElement el1, String property ) {

        try {
            prop.load(new FileInputStream(testData));
        } catch (IOException e) {
            e.printStackTrace();
        }

        String element = el1.getText();
        String propertyString = prop.getProperty(property);
        String errorMessage = "Found :" + element + " but expected " + propertyString;
        assertTrue(element.contains(propertyString), errorMessage);
    }

    //TYPE METHODS
    public void typeInProperty(WebElement field, String property) {

        try {
            prop.load(new FileInputStream(testData));
        } catch (IOException e) {
            e.printStackTrace();
        }

        field.click();
        field.clear();
        field.sendKeys(prop.getProperty(property));

        if (DataSource.getPlatform().equals("iOS")) {

            int pressX = d.manage().window().getSize().width / 2;
            int pressY = d.manage().window().getSize().height / 20;

            Map<String, Object> args = new HashMap<>();
            args.put("x", pressX);
            args.put("y", pressY);
            d.executeScript("mobile: tap", args);
        }

    }

    public void verifyTypedInProperty(WebElement field, String property) {

        String element = field.getText();
        String propertyString = prop.getProperty(property);
        String errorMessage = "Found :" + element + " but expected " + propertyString;
        assertTrue(element.contains(propertyString), errorMessage);
    }

    public void typeIn(WebElement field, String string) {

        field.click();
        field.clear();
        field.sendKeys(string);

        if (DataSource.getPlatform().equals("iOS")) {

            int pressX = d.manage().window().getSize().width / 2;
            int pressY = d.manage().window().getSize().height / 10;

            Map<String, Object> args = new HashMap<>();
            args.put("x", pressX);
            args.put("y", pressY);
            d.executeScript("mobile: tap", args);
        }
    }

    public void verifyTypedIn(WebElement field, String string) {

        String element = field.getText();
        String propertyString = prop.getProperty(string);
        String errorMessage = "Found :" + element + " but expected " + propertyString;
        assertTrue(element.contains(propertyString), errorMessage);
    }

    public void typeKeyboard(String number) {
        String PIN = prop.getProperty(number);

        for (int i = 0; i < PIN.length(); i++) {
            stringToButton(String.valueOf(PIN.charAt(i))).click();
        }
    }

    //SCROLL METHODS
    public void scroll(String direction, int speed, double percent) {
        switch (DataSource.getPlatform()) {
            case "Android":
                JavascriptExecutor j = d;
                Map<String, Object> param = new HashMap<>();
                param.put("left", 100);
                param.put("top", 800);
                param.put("width", 200);
                param.put("height", 600);
                param.put("direction", direction);
                param.put("percent", percent);
                param.put("speed", speed);
                j.executeScript("mobile: scrollGesture", param);
                break;
            case "iOS":

                break;

            default:
                break;
        }
    }

    public void scrollToElementByDescription(String direction, String objectDescription,int swipes) {
        int attempt = 0;
        switch(DataSource.getPlatform()) {
            case "Android":
                while (!isDescriptionPresent(objectDescription)) {

                    scroll(direction, 2000, 1);
                    attempt++;

                    if (isDescriptionPresent(objectDescription)) {
                        break;
                    } else if (!isDescriptionPresent(objectDescription) && attempt == swipes) {
                        String error = "COULD NOT FIND: " + objectDescription;
                        throw new Error(error);
                    }
                }
                break;
            case "iOS":
                break;

            default:
                break;
        }
    }

    public void scrollToElementByDescription(String direction, String objectDescription) {
        int swipes = 10;
        int attempt = 0;
        switch(DataSource.getPlatform()) {
            case "Android":
                while (!isDescriptionPresent(objectDescription)) {

                    scroll(direction, 2000, 1);
                    attempt++;

                    if (isDescriptionPresent(objectDescription)) {
                        break;
                    } else if (!isDescriptionPresent(objectDescription) && attempt == swipes) {
                        String error = "COULD NOT FIND: " + objectDescription;
                        throw new Error(error);
                    }
                }
                break;
            case "iOS":
                break;

            default:
                break;
        }
    }

    public void scrollToElementByText(String direction, String objectDescription, int swipes) {
        int attempt = 0;

        switch(DataSource.getPlatform()) {
            case "Android":
                while (!isTextPresent(objectDescription)) {

                    scroll(direction, 1000, 1.0);
                    attempt++;

                    if (isTextPresent(objectDescription)) {
                        break;
                    } else if (!isTextPresent(objectDescription) && attempt == swipes) {
                        String error = "COULD NOT FIND: " + objectDescription;
                        throw new Error(error);
                    }
                }
                break;

            case "iOS":
                break;

            default:
                break;
        }
    }

    public void scrollToElementByText(String direction, String objectDescription) {
        int swipes = 5;
        int attempt = 0;

        switch(DataSource.getPlatform()) {
            case "Android":
                while (!isTextPresent(objectDescription)) {

                    scroll(direction, 1000, 1.0);
                    attempt++;

                    if (isTextPresent(objectDescription)) {
                        break;
                    } else if (!isTextPresent(objectDescription) && attempt == swipes) {
                        String error = "COULD NOT FIND: " + objectDescription;
                        throw new Error(error);
                    }
                }
                break;

            case "iOS":
                break;

            default:
                break;
        }
    }

    public void scrollToElement(String direction, WebElement object, int swipes) {
        int attempt = 0;

        switch(DataSource.getPlatform()) {
            case "Android":
                while (!isElementPresent(object)) {

                    scroll(direction, 1000, 1.0);
                    attempt++;

                    if (isElementPresent(object)) {
                        break;
                    } else if (!isElementPresent(object) && attempt == swipes) {
                        String error = "COULD NOT FIND: " + object;
                        throw new Error(error);
                    }
                }
                break;

            case "iOS":
                while (!isElementPresent(object)) {

                    JavascriptExecutor js = d;
                    Map<String, Object> params = new HashMap<>();
                    params.put("direction", direction);
                    params.put("element", ((RemoteWebElement) object).getId());
                    js.executeScript("mobile:scroll", params);

                    if (isElementPresent(object)) {
                        break;
                    } else if (!isElementPresent(object)) {
                        String error = "COULD NOT FIND: " + object;
                        throw new Error(error);
                    }
                }
                break;

            default:
                break;
        }
    }

    public void scrollToElement(String direction, WebElement object) {
        int swipes = 10;
        int attempt = 0;

        switch(DataSource.getPlatform()) {
            case "Android":
                while (!isElementPresent(object)) {

                    scroll(direction, 1000, 1.0);
                    attempt++;

                    if (isElementPresent(object)) {
                        break;
                    } else if (!isElementPresent(object) && attempt == swipes) {
                        String error = "COULD NOT FIND: " + object;
                        throw new Error(error);
                    }
                }
                break;

            case "iOS":
                break;

            default:
                break;
        }
    }

    //SWIPE METHODS
    public void swipe(String direction, int speed, double percent){
        sleep();
        int left = d.manage().window().getSize().width / 2;
        int top = d.manage().window().getSize().height / 3;

        switch(DataSource.getPlatform()){
            case "Android":
                JavascriptExecutor j = d;
                Map<String, Object> param = new HashMap<>();
                param.put("left",left);
                param.put("top",top);
                param.put("width",500);
                param.put("height",200);
                param.put("direction", direction);
                param.put("percent",percent);
                param.put("speed", speed);
                j.executeScript("mobile: swipeGesture", param);
                break;

            case "iOS":
                JavascriptExecutor js = d;
                Map<String, Object> params = new HashMap<>();
                params.put("duration", 1.0);
                params.put("fromX", left);
                params.put("fromY", top);
                params.put("toY", top);
                if(direction.equalsIgnoreCase("LEFT")){
                    params.put("toX", 0);
                }else if(direction.equalsIgnoreCase("RIGHT")){
                    params.put("toX", left+left);
                }
                js.executeScript("mobile: dragFromToForDuration", params);
                break;

            default:
                throw new IllegalStateException("Unexpected value: " + DataSource.getPlatform());

        }
    }

    public void swipeToElementByDescription(String direction, String objectDescription, int swipes) {
        int attempt = 0;
        while(!isDescriptionSelected(objectDescription)){

            swipe(direction,5000,1.0);
            attempt++;

            if(isDescriptionSelected(objectDescription)){
                break;
            }
            else if(!isDescriptionSelected(objectDescription) && attempt == swipes) {
                String error = "COULD NOT FIND: " + objectDescription;
                throw new Error(error);
            }
        }
    }

    public void swipeToElementByDescription(String direction, String objectDescription) {
        int swipes= 5;
        int attempt = 0;
        while(!isDescriptionSelected(objectDescription)){

            swipe(direction,2000,0.9);
            attempt++;

            if(isDescriptionSelected(objectDescription)){
                break;
            }
            else if(!isDescriptionSelected(objectDescription) && attempt == swipes) {
                String error = "COULD NOT FIND: " + objectDescription;
                throw new Error(error);
            }
        }
    }

    public void swipeToElementByText(String direction, String objectDescription, int swipes) {
        int attempt = 0;
        while(!isTextPresent(objectDescription)){

            swipe(direction,5000,1.0);
            attempt++;

            if(isTextPresent(objectDescription)){
                break;
            }
            else if(!isTextPresent(objectDescription) && attempt == swipes) {
                String error = "COULD NOT FIND: " + objectDescription;
                throw new Error(error);
            }
        }
    }

    public void swipeToElementByText(String direction, String objectDescription) {
        int swipes = 5;
        int attempt = 0;
        while(!isTextPresent(objectDescription)){

            swipe(direction,5000,1.0);
            attempt++;

            if(isTextPresent(objectDescription)){
                break;
            }
            else if(!isTextPresent(objectDescription) && attempt == swipes) {
                String error = "COULD NOT FIND: " + objectDescription;
                throw new Error(error);
            }
        }

    }

    public void swipeNotificationBar(){

        int startX = d.manage().window().getSize().width / 2;
        int startY = 0;
        int endY = startY + 1000;
        //swipe(startX, startY, startX, endY);
        sleep();
    }

    public void closeNotificationBar(){

        int pressX = d.manage().window().getSize().width / 2;
        int pressY = d.manage().window().getSize().height - 2;

        Map<String, Object> args = new HashMap<>();
        args.put("x", pressX);
        args.put("y", pressY);
        d.executeScript("mobile: tap", args);
        sleep();
    }

    public void clickHold(WebElement element){

        Map<String, Object> args = new HashMap<>();
        args.put("element", ((WebElement) element));
        args.put("duration", 1.5);
        d.executeScript("mobile: touchAndHold", args);

    }

    public void drag(WebElement element, int speed, String direction){

        int startX = element.getLocation().getX();
        int startY = element.getLocation().getY();

        JavascriptExecutor j = d;
        Map<String, Object> param = new HashMap<>();

        switch(DataSource.getPlatform()) {
            case "Android":
                if (direction.equals("up")) {
                    param.put("startX", startX);
                    param.put("startY", startY);
                    param.put("endX", startX);
                    param.put("endY", startY-500);
                    param.put("speed", speed);
                    j.executeScript("mobile: dragGesture", param);
                }else if(direction.equals("down")){
                    param.put("startX", startX);
                    param.put("startY", startY);
                    param.put("endX", startX);
                    param.put("endY", startY+500);
                    param.put("speed", speed);
                    j.executeScript("mobile: dragGesture", param);
                }
                break;

            case "iOS":
                if (direction.equals("up")) {
                    param.put("duration", 1.0);
                    param.put("fromX", startX);
                    param.put("fromY", startY);
                    param.put("toX", startX);
                    param.put("toY", startY-500);
                    j.executeScript("mobile: dragFromToForDuration", param);
                }else if(direction.equals("down")){
                    param.put("duration", 1.0);
                    param.put("fromX", startX);
                    param.put("fromY", startY);
                    param.put("toX", startX);
                    param.put("toY", startY+500);
                    j.executeScript("mobile: dragFromToForDuration", param);
                }
                break;
        }
    }

    //TODO:
    public byte[] extraBytes (String imageName)throws IOException{
        File imgPath = new File (imageName);
        BufferedImage buffImage = ImageIO.read(imgPath);
        return Files.readAllBytes(new File(imageName).toPath());
    }

    public byte[] extractBytes (String imageName)throws IOException{
        File imgPath = new File (imageName);
        BufferedImage buffImage = ImageIO.read(imgPath);

        WritableRaster raster = buffImage.getRaster();
        DataBufferByte data = (DataBufferByte) raster.getDataBuffer();

        return (data.getData());
    }

    public String day() {
        Date dt = new Date();
        SimpleDateFormat DateFor = new SimpleDateFormat("dd/MM/yyyy");
        Calendar c = Calendar.getInstance();
        c.setTime(dt);
        c.add(Calendar.DATE, 1);
        dt = c.getTime();
        String stringDate= DateFor.format(dt);

        return stringDate.substring(0, 8);
    }

    public String month(){
        Calendar cal = Calendar.getInstance();
        String period = new SimpleDateFormat("MMMM", Locale.ENGLISH).format(cal.getTime());
        String periodUpper = period.substring(0, 1).toUpperCase() + period.substring(1);
        return periodUpper;
    }

    public String year(){
        Calendar cal = Calendar.getInstance();
        String period = new SimpleDateFormat("yyyy").format(cal.getTime());
        String periodUpper = period.toUpperCase();

        return periodUpper;
    }

    public String tomorrowDate(){
        String tomorrowDate = day()+" "+month()+" "+year();

        return tomorrowDate;
    }

    public void verifyCopyToClip(String detail) throws IOException, UnsupportedFlavorException {
        String myText = (String) Toolkit.getDefaultToolkit().getSystemClipboard().getData(DataFlavor.stringFlavor);
        String errorMessage = "Copied data is wrong";
        assertTrue(myText.contains(prop.getProperty(detail)),errorMessage);
    }

    public void datePicker(String date){

        if(DataSource.getPlatform().equals("Android")){

            d.findElement(By.xpath("//android.view.View[@content-desc='" + date + "']")).click();

        }else{
            d.findElement(By.xpath("//XCUIElementTypeStaticText[@id='"+ date + "']")).click();
        }

    }

    public static String getcurrentdate(){

        //Current date in integer format for screenshot and html unique name

        String str = null;
        try {
            DateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss:SSS");
            Date date = new Date();
            str = dateFormat.format(date);
            str = str.replace(" ", "").replaceAll("/", "").replaceAll(":", "");
        }catch(Exception e){

        }
        return str;
    }

}