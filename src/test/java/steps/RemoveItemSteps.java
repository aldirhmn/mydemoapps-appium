package steps;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.qameta.allure.Step;
import pages.cart.CartPage;

public class RemoveItemSteps {

    CartPage cartPage = new CartPage();

    @When("the user removes the product from the cart")
    @Step("the user removes the product from the cart")
    public void userRemovesProductFromCart() {
        cartPage.removeItemFromCart();
    }

    @Then("the cart should be empty")
    @Step("the cart should be empty")
    public void verifyCartIsEmpty() {
        boolean isEmpty = cartPage.isItemRemoved();
        assert isEmpty : "The cart is not empty after removing the item.";
    }
}
