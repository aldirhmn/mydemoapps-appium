package pages.dashboard;

import base.BasePage;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import org.openqa.selenium.WebElement;

public class ProductPage extends BasePage {

    public ProductPage(AppiumDriver driver){
        super(driver);
    }

    @AndroidFindBy(id = "com.saucelabs.mydemoapp.android:id/productTV")
    private WebElement productTitle;

    public boolean isProductTitleDisplayed(){
        return productTitle.isDisplayed();
    }
}
