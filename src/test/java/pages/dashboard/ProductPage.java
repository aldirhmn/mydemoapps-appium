package pages.dashboard;

import base.BasePage;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class ProductPage extends BasePage {

    public ProductPage(AppiumDriver driver){
        super(driver);
    }

    private static final String ITEM_TITLE_XPATH =
            "//android.widget.ImageView[@content-desc='%s']";

    @AndroidFindBy(id = "com.saucelabs.mydemoapp.android:id/productTV")
    private WebElement productTitle;

    @AndroidFindBy(id = "com.saucelabs.mydemoapp.android:id/cartBt")
    private WebElement addToCartButton;

    @AndroidFindBy(id = "com.saucelabs.mydemoapp.android:id/cartIV")
    private WebElement myCartIcon;

    @AndroidFindBy(id = "com.saucelabs.mydemoapp.android:id/noTV")
    private WebElement quantityText;

    @AndroidFindBy(id = "com.saucelabs.mydemoapp.android:id/plusIV")
    private WebElement plusButton;

    @AndroidFindBy(id = "com.saucelabs.mydemoapp.android:id/minusIV")
    private WebElement minusButton;

    public boolean isProductTitleDisplayed(){
        return productTitle.isDisplayed();
    }

    public WebElement getItemByName(String itemName) {
        String xpath = String.format(ITEM_TITLE_XPATH, itemName);
        return driver.findElement(By.xpath(xpath));
    }

    public void clickItem(String itemName) {
        getItemByName(itemName).click();
    }

    public boolean isButtonDisplayed(){
        return addToCartButton.isDisplayed();
    }

    public int getCurrentQuantity() {
        return Integer.parseInt(quantityText.getText());
    }

    public void setQuantity(int expectedQuantity) {

        int maxAttempts = 20;
        int attempts = 0;

        int currentQuantity = getCurrentQuantity();

        while (currentQuantity != expectedQuantity && attempts < maxAttempts) {

            if (currentQuantity < expectedQuantity) {
                plusButton.click();
            } else {
                minusButton.click();
            }

            attempts++;
            currentQuantity = getCurrentQuantity();
        }

        if (attempts == maxAttempts) {
            throw new RuntimeException("Failed to set quantity to " + expectedQuantity);
        }
    }

    public void clickAddToCart(){
        addToCartButton.click();
    }

    public void clickMyCartIcon(){
        myCartIcon.click();
    }
}
