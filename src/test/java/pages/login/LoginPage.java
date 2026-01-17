package pages.login;

import base.BasePage;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import org.openqa.selenium.WebElement;
import utils.ScreenshotUtil;

public class LoginPage extends BasePage {

    public LoginPage(AppiumDriver driver) {
        super(driver);
    }

    @AndroidFindBy(id = "com.saucelabs.mydemoapp.android:id/menuIV")
    private WebElement burgerMenu;

    @AndroidFindBy(xpath = "//android.widget.TextView[@resource-id=\"com.saucelabs.mydemoapp.android:id/itemTV\" and @text=\"Log In\"]")
    private WebElement loginMenu;

    @AndroidFindBy(id = "com.saucelabs.mydemoapp.android:id/nameET")
    private WebElement usernameField;

    @AndroidFindBy(id = "com.saucelabs.mydemoapp.android:id/passwordET")
    private WebElement passwordField;

    @AndroidFindBy(id = "com.saucelabs.mydemoapp.android:id/loginBtn")
    private WebElement loginButton;

    @AndroidFindBy(id = "com.saucelabs.mydemoapp.android:id/passwordErrorTV")
    private WebElement loginErrorMessage;

    @AndroidFindBy(id = "com.saucelabs.mydemoapp.android:id/nameErrorTV")
    private WebElement usernameErrorMessage;

    public void navigateToLogin() {
        burgerMenu.click();
        ScreenshotUtil.capture("Opened Burger Menu");
        loginMenu.click();
    }

    public void inputCredentials(String username, String password) {
        ScreenshotUtil.capture("Entering Credentials");
        usernameField.sendKeys(username);
        ScreenshotUtil.capture("Inputed Username");
        passwordField.sendKeys(password);
        ScreenshotUtil.capture("Inputed Password");
    }

    public void clickLoginButton() {
        loginButton.click();
    }

    public boolean isLoginErrorDisplayed() {
        return verifyElementExist(loginErrorMessage, 5);
    }

    public boolean isLoginErrorMessageCorrect(String expectedMessage) {
        return verifyElementTextContains(loginErrorMessage, expectedMessage, 5);
    }

    public boolean isUsernameErrorDisplayed() {
        return verifyElementExist(usernameErrorMessage, 5);
    }

    public boolean isUsernameErrorMessageCorrect(String expectedMessage) {
        return verifyElementTextContains(usernameErrorMessage, expectedMessage, 5);
    }
}
