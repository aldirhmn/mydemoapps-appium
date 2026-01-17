package steps;

import base.DriverManager;
import io.cucumber.java.Scenario;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;
import pages.dashboard.ProductPage;
import pages.login.LoginPage;
import utils.ScreenshotUtil;
import io.qameta.allure.Step;

public class LoginSteps {

    LoginPage loginPage;
    ProductPage productPage;


    @Given("User is on the Login Page")
    @Step("User is on the Login Page")
    public void navigateLoginPage(){
        loginPage = new LoginPage(DriverManager.getDriver());
        ScreenshotUtil.capture("Opening Apps");
        loginPage.navigateToLogin();
    }

    @When("User enters username {string} and password {string}")
    @Step("User enters username and password")
    public void enterValidCredentials(String username, String password){
        loginPage.inputCredentials(username, password);
    }

    @And("User clicks on the Login button")
    @Step("User clicks on the Login button")
    public void clickLoginButton(){
        loginPage.clickLoginButton();
        ScreenshotUtil.capture("Clicked on Login Button");
    }

    @Then("User should be redirected to the Product Page")
    @Step("User should be redirected to the Product Page")
    public void verifyRedirectionToProductPage(){
        productPage = new ProductPage(DriverManager.getDriver());
        Assert.assertTrue(
                productPage.isProductTitleDisplayed(),
                "Product title is not displayed, login might have failed."
        );
        ScreenshotUtil.capture("Verified Redirection to Product Page");
    }

    @Then("User should see an error message {string}")
    @Step("User should see an error message")
    public void verifyLoginErrorMessage(String errorMessage){
        Assert.assertTrue(
                loginPage.isLoginErrorDisplayed(),
                "Login error message is not displayed."
        );
        ScreenshotUtil.capture("Verified Login Error Message");

        Assert.assertTrue(
                loginPage.isLoginErrorMessageCorrect(errorMessage), errorMessage
        );
    }

    @Then("User should see an error message {string} on username field")
    @Step("User should see an error message on username field")
    public void verifyUsernameErrorMessage(String errorMessage) {
        Assert.assertTrue(
                loginPage.isLoginErrorDisplayed(),
                "Username error message is not displayed."
        );
        ScreenshotUtil.capture("Verified Username Error Message");
        Assert.assertTrue(
                loginPage.isUsernameErrorMessageCorrect(errorMessage), errorMessage
        );
    }
}
