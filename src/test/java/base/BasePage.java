package base;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.*;

import java.time.Duration;

public class BasePage {

    protected AppiumDriver driver;
    protected WebDriverWait wait;

    public BasePage(AppiumDriver driver) {
        this.driver = driver;
        PageFactory.initElements(
                new AppiumFieldDecorator(driver, Duration.ofSeconds(10)),
                this
        );
    }

    public boolean verifyElementExist(WebElement element, int timeoutInSeconds) {
        int elapsedTime = 0;

        while (elapsedTime < timeoutInSeconds) {
            try {
                if (element.isDisplayed()) {
                    return true;
                }
            } catch (NoSuchElementException | StaleElementReferenceException e) {
                // ignore, retry
            }

            try {
                Thread.sleep(1000);
            } catch (InterruptedException ignored) {}

            elapsedTime++;
        }
        return false;
    }

    public boolean verifyElementVisible(By locator, int timeoutInSeconds) {
        try {
            WebDriverWait customWait =
                    new WebDriverWait(driver, Duration.ofSeconds(timeoutInSeconds));
            customWait.until(ExpectedConditions.visibilityOfElementLocated(locator));
            return true;
        } catch (TimeoutException e) {
            return false;
        }
    }

    protected WebElement waitForElement(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    protected String getText(By locator) {
        return waitForElement(locator).getText();
    }

    public boolean verifyElementTextContains(WebElement element, String expectedText, int timeoutInSeconds) {
        if (!verifyElementExist(element, timeoutInSeconds)) {
            return false;
        }
        return element.getText().trim().contains(expectedText);
    }
}
