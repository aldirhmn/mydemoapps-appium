package pages.checkout;

import base.DriverManager;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import utils.ScreenshotUtil;
import utils.WaitUtil;

import java.util.Map;

public class CheckoutShippingPage {

    private AndroidDriver driver;

    public CheckoutShippingPage() {
        this.driver = DriverManager.getDriver();
    }

    private final By fullNameField = By.id("com.saucelabs.mydemoapp.android:id/fullNameET");
    private final By address1Field = By.id("com.saucelabs.mydemoapp.android:id/address1ET");
    private final By address2Field = By.id("com.saucelabs.mydemoapp.android:id/address2ET");
    private final By cityField = By.id("com.saucelabs.mydemoapp.android:id/cityET");
    private final By stateField = By.id("com.saucelabs.mydemoapp.android:id/stateET");
    private final By zipCodeField = By.id("com.saucelabs.mydemoapp.android:id/zipET");
    private final By countryField = By.id("com.saucelabs.mydemoapp.android:id/countryET");
    private final By paymentButton = By.id("com.saucelabs.mydemoapp.android:id/paymentBtn");

    private void type(By locator, String text) {
        WaitUtil.waitVisible(locator);
        driver.findElement(locator).clear();
        driver.findElement(locator).sendKeys(text);
    }

    private void click(By locator) {
        WaitUtil.waitClickableElement(locator);
        driver.findElement(locator).click();
    }

    public void fillShippingDetails(Map<String, String> data) {
        ScreenshotUtil.capture("Filling Shipping Details");

        type(fullNameField, data.get("Full Name"));
        type(address1Field, data.get("Address1"));
        type(address2Field, data.get("Address2"));
        type(cityField, data.get("City"));
        type(stateField, data.get("State"));
        type(zipCodeField, data.get("ZipCode"));
        type(countryField, data.get("Country"));

        ScreenshotUtil.capture("Filled Shipping Details");
    }

    public void proceedToPayment() {
        click(paymentButton);
    }

/**
 public CheckoutShippingPage() {
 this.driver = DriverManager.getDriver();
 PageFactory.initElements(driver, this);
 }

 @AndroidFindBy(xpath = "//android.widget.EditText[@resource-id=\"com.saucelabs.mydemoapp.android:id/fullNameET\"]")
 private WebElement fullNameField;

 @AndroidFindBy(id = "com.saucelabs.mydemoapp.android:id/address1ET")
 private WebElement address1Field;

 @AndroidFindBy(id = "com.saucelabs.mydemoapp.android:id/address2ET")
 private WebElement address2Field;

 @AndroidFindBy(id = "com.saucelabs.mydemoapp.android:id/cityET")
 private WebElement cityField;

 @AndroidFindBy(id = "com.saucelabs.mydemoapp.android:id/stateET")
 private WebElement stateField;

 @AndroidFindBy(id = "com.saucelabs.mydemoapp.android:id/zipET")
 private WebElement zipCodeField;

 @AndroidFindBy(id = "com.saucelabs.mydemoapp.android:id/countryET")
 private WebElement countryField;

 @AndroidFindBy(id = "com.saucelabs.mydemoapp.android:id/paymentBtn")
 private WebElement paymentButton;

 public void fillShippingDetails(Map<String, String> data) {
 ScreenshotUtil.capture("Filling Shipping Details");

 try {
 Thread.sleep(5000);
 } catch (InterruptedException e) {
 e.printStackTrace();
 }


 WaitUtil.waitClickable(fullNameField).click();
 fullNameField.sendKeys(data.get("Full Name"));
 address1Field.sendKeys(data.get("Address1"));
 address2Field.sendKeys(data.get("Address2"));
 cityField.sendKeys(data.get("City"));
 stateField.sendKeys(data.get("State"));
 zipCodeField.sendKeys(data.get("ZipCode"));
 countryField.sendKeys(data.get("Country"));
 ScreenshotUtil.capture("Filled Shipping Details");
 }

 public void proceedToPayment() {
 paymentButton.click();
 }
 **/
}
