package pages.cart;

import base.DriverManager;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import pages.login.LoginPage;
import utils.ScreenshotUtil;
import utils.WaitUtil;

import java.time.Duration;

public class CartPage {
    private AndroidDriver driver;
    private LoginPage loginPage;

    public CartPage() {
        this.driver = DriverManager.getDriver();
        this.loginPage = new LoginPage(driver);
    }

    private final By checkOutButton = By.xpath("//android.widget.Button[@content-desc=\"Confirms products for checkout\"]");
    private final By removeItemButton = By.id("com.saucelabs.mydemoapp.android:id/removeBt");
    private final By noItemText = By.id("com.saucelabs.mydemoapp.android:id/noItemTitleTV");
    private final By backShippingButton = By.id("com.saucelabs.mydemoapp.android:id/shoppingBt");

    private void click(By locator) {
        WaitUtil.waitClickableElement(locator);
        driver.findElement(locator).click();
    }

    public void proceedToCheckout() {

        click(checkOutButton);
    }

    public void loginToCheckout(String username, String password) {
        loginPage.inputCredentials(username, password);
        loginPage.clickLoginButton();
    }

    private boolean isDisplayed(By locator) {
        try {
            WaitUtil.waitVisible(locator);
            return driver.findElement(locator).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public void removeItemFromCart() {
        click(removeItemButton);
    }

    public boolean isItemRemoved() {
        WaitUtil.waitVisible(noItemText);
        ScreenshotUtil.capture("Item is removed from the cart");
        return isDisplayed(noItemText) &&
                isDisplayed(backShippingButton);
    }
}
