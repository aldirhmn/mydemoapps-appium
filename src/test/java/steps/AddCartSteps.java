package steps;

import base.DriverManager;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.qameta.allure.Step;
import org.testng.Assert;
import pages.dashboard.ProductPage;
import utils.ScreenshotUtil;

public class AddCartSteps {

    ProductPage productPage;

    @Given("the user is on the Products Page")
    @Step("the user is on the Products Page")
    public void userIsOnProductsPage() {
        productPage = new ProductPage(DriverManager.getDriver());
        assert productPage.isProductTitleDisplayed() : "User is not on the Products Page";
        ScreenshotUtil.capture("User is on the Products Page");
    }

    @When("the user selects the Product {string}")
    @Step("the user selects the Product")
    public void userSelectsProduct(String productName) {
        productPage.clickItem(productName);
        ScreenshotUtil.capture("User selected the Product: " + productName);
    }

    @And("the user land to Detail Product and sets the quantity to {string}")
    @Step("the user land to Detail Product and sets the quantity")
    public void userSetsProductQuantity(String quantity) {

        Assert.assertTrue(
                productPage.isButtonDisplayed(),
                "Add to Cart button is not displayed, user might not be on the Product Detail Page."
        );

        ScreenshotUtil.capture("User is on the Product Detail Page");
        int expectedQuantity = Integer.parseInt(quantity);
        productPage.setQuantity(expectedQuantity);
        ScreenshotUtil.capture("User set the Product quantity to " + quantity);
    }

    @And("the user adds the product to the cart")
    @Step("the user adds the product to the cart")
    public void userAddsProductToCart() {
        productPage.clickAddToCart();
        productPage.clickMyCartIcon();
    }

    @Then("the product should be displayed in the cart")
    @Step("the product should be displayed in the cart")
    public void verifyProductInCart() {

        Assert.assertTrue(
                productPage.isProductTitleDisplayed(),
                "Product is not displayed in the cart."
        );

        Assert.assertTrue(
                productPage.isButtonDisplayed(),
                "Add to Cart button is not displayed in the cart."
        );
        ScreenshotUtil.capture("Verified Product is displayed in the cart");
    }
}
