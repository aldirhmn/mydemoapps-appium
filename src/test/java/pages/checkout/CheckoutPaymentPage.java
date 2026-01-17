package pages.checkout;

import base.DriverManager;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import utils.ScreenshotUtil;
import utils.WaitUtil;

import java.util.Map;

public class CheckoutPaymentPage {

    private AndroidDriver driver;

    public CheckoutPaymentPage() {
        this.driver = DriverManager.getDriver();
    }

    private final By title1PaymentPage =
            By.id("com.saucelabs.mydemoapp.android:id/enterPaymentTitleTV");

    private final By title2PaymentPage =
            By.id("com.saucelabs.mydemoapp.android:id/enterPaymentMethodTV");

    private final By fullNameField =
            By.id("com.saucelabs.mydemoapp.android:id/nameET");

    private final By cardNumberField =
            By.id("com.saucelabs.mydemoapp.android:id/cardNumberET");

    private final By expirationDateField =
            By.id("com.saucelabs.mydemoapp.android:id/expirationDateET");

    private final By cvvField =
            By.id("com.saucelabs.mydemoapp.android:id/securityCodeET");

    private final By submitPaymentButton =
            By.id("com.saucelabs.mydemoapp.android:id/paymentBtn");


    public void verifyPaymentPageDisplayed() {
        WaitUtil.waitVisible(title1PaymentPage);
        WaitUtil.waitVisible(title2PaymentPage);
        ScreenshotUtil.capture("User is on the Payment Page");
    }

    public void fillPaymentInfo(Map<String, String> data) {
        ScreenshotUtil.capture("Filling Payment Information");

        type(fullNameField, data.get("Full Name"));
        type(cardNumberField, data.get("Card Number"));
        type(expirationDateField, data.get("Expiration Date"));
        type(cvvField, data.get("CVV"));

        ScreenshotUtil.capture("Filled Payment Information");
    }

    public void submitPayment() {
        click(submitPaymentButton);
    }

    private void type(By locator, String text) {
        WaitUtil.waitVisible(locator);
        driver.findElement(locator).clear();
        driver.findElement(locator).sendKeys(text);
    }

    private void click(By locator) {
        WaitUtil.waitClickableElement(locator);
        driver.findElement(locator).click();
    }
}