package pages.checkout;

import base.DriverManager;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import utils.ScreenshotUtil;
import utils.WaitUtil;

public class CheckoutCompletePage {

    private AndroidDriver driver;

    public CheckoutCompletePage() {
        this.driver = DriverManager.getDriver();
    }

    private final By title1CheckoutPage =
            By.id("com.saucelabs.mydemoapp.android:id/enterShippingAddressTV");

    private final By title2CheckoutPage =
            By.id("com.saucelabs.mydemoapp.android:id/titleTV");

    private final By title3CheckoutPage =
            By.id("com.saucelabs.mydemoapp.android:id/checkoutTitleTV");

    private final By paymentButton =
            By.id("com.saucelabs.mydemoapp.android:id/paymentBtn");

    private final By checkoutCompleteTitle =
            By.id("com.saucelabs.mydemoapp.android:id/completeTV");

    public boolean isCheckoutCompletePageDisplayed() {
        ScreenshotUtil.capture("User is on the Checkout Complete Page");

        return isDisplayed(title1CheckoutPage)
                && isDisplayed(title2CheckoutPage)
                && isDisplayed(title3CheckoutPage);
    }

    public void clickPayment() {
        click(paymentButton);
    }

    public boolean verifyCheckoutCompleteTitle() {
        ScreenshotUtil.capture("Checkout Complete Title is Displayed");
        return isDisplayed(checkoutCompleteTitle);
    }

    private boolean isDisplayed(By locator) {
        try {
            WaitUtil.waitVisible(locator);
            return driver.findElement(locator).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    private void click(By locator) {
        WaitUtil.waitClickableElement(locator);
        driver.findElement(locator).click();
    }
}
