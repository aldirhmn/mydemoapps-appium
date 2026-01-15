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

public class LoginSteps {

    LoginPage loginPage;
    ProductPage productPage;


    @Given("User is on the Login Page")
    public void navigateLoginPage(){
        loginPage = new LoginPage(DriverManager.getDriver());
        ScreenshotUtil.capture("Opening Apps");
        loginPage.navigateToLogin();
    }

    @When("User enters valid username {string} and valid password {string}")
    public void enterValidCredentials(String username, String password){
        ScreenshotUtil.capture("Login Page Loaded");
        loginPage.inputCredentials(username, password);
        ScreenshotUtil.capture("Entered Valid Credentials");
    }

    @And("User clicks on the Login button")
    public void clickLoginButton(){
        loginPage.clickLoginButton();
        ScreenshotUtil.capture("Clicked on Login Button");
    }

    @Then("User should be redirected to the Product Page")
    public void verifyRedirectionToProductPage(){
        productPage = new ProductPage(DriverManager.getDriver());
//        assert productPage.isProductTitleDisplayed();
        Assert.assertTrue(
                productPage.isProductTitleDisplayed(),
                "Product title is not displayed, login might have failed."
        );
        ScreenshotUtil.capture("Verified Redirection to Product Page");
    }
}
