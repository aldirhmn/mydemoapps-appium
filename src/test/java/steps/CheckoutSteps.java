package steps;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.qameta.allure.Step;
import org.testng.Assert;
import pages.cart.CartPage;
import pages.checkout.CheckoutCompletePage;
import pages.checkout.CheckoutPaymentPage;
import pages.checkout.CheckoutShippingPage;
import pages.dashboard.ProductPage;
import utils.ScreenshotUtil;

import javax.xml.crypto.Data;
import java.util.Map;

public class CheckoutSteps {

    CartPage cartPage = new CartPage();
    CheckoutShippingPage shippingPage = new CheckoutShippingPage();
    CheckoutPaymentPage paymentPage = new CheckoutPaymentPage();
    CheckoutCompletePage completePage = new CheckoutCompletePage();
    AddCartSteps addCartSteps = new AddCartSteps();

    @Given("the user has items in the cart")
    @Step("the user has items in the cart")
    public void userHasItemsInCart() {
        addCartSteps.verifyProductInCart();
    }

    @When("the user proceeds to checkout and login with valid credentials")
    @Step("the user proceeds to checkout and login with valid credentials")
    public void userProceedsToCheckoutAndLogin() {
        cartPage.proceedToCheckout();
        ScreenshotUtil.capture("User proceeded to Checkout");

        cartPage.loginToCheckout("bod@example.com", "10203040");
        ScreenshotUtil.capture("User logged in with valid credentials");
    }

    @And("the user enters shipping information")
    @Step("the user enters shipping information")
    public void enterShippingInformation(DataTable table) {
        Map<String, String> data = table.asMap(String.class, String.class);
        shippingPage.fillShippingDetails(data);
        shippingPage.proceedToPayment();
    }

    @And("the user enters payment information")
    @Step("the user enters payment information")
    public void enterPaymentInformation(DataTable table) {
        Map<String, String> data = table.asMap(String.class, String.class);
        paymentPage.verifyPaymentPageDisplayed();
        paymentPage.fillPaymentInfo(data);
        paymentPage.submitPayment();
    }

    @Then("the order should be successfully placed and a confirmation message displayed")
    @Step("the order should be successfully placed and a confirmation message displayed")
    public void verifyOrderSuccess() {
        Assert.assertTrue(completePage.isCheckoutCompletePageDisplayed(),
                "Order confirmation message is not displayed");

        completePage.clickPayment();

        Assert.assertTrue(completePage.verifyCheckoutCompleteTitle(),
                "Payment Page not displayed");
    }
}
