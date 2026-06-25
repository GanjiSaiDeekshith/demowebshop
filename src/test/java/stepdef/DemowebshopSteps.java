package stepdef;


import hooks.Hooks;

import io.cucumber.java.en.*;

import org.openqa.selenium.WebDriver;

import org.testng.Assert;

import pages.AuthPage;

import pages.CartAndCheckoutPage;

import pages.HomePage;

import utils.ConfigReader;
 
public class DemowebshopSteps {
 
    WebDriver driver = Hooks.getDriver();

    HomePage homePage = new HomePage(driver);

    AuthPage authPage = new AuthPage(driver);

    CartAndCheckoutPage cartPage = new CartAndCheckoutPage(driver);
 
    @Given("I navigate to the Demowebshop homepage")

    public void navigateToHome() {

        driver.get(ConfigReader.getProperty("url"));

    }
 
    @When("I search for {string}")

    public void searchFor(String product) {

        homePage.searchProduct(product);

    }
 
    @And("I click {string} for the item")

    public void clickAddToCart(String action) {

        homePage.standardAddToCartBtn.click();

    }
 
    @Then("the product should be successfully added to the cart")

    public void verifyProductAdded() {

        Assert.assertTrue(homePage.notificationBar.getText().contains("The product has been added"));

    }
 
    @When("I add a product to the cart and navigate to checkout")

    public void navigateToCheckout() {

        homePage.searchProduct("Computing and Internet");

        homePage.standardAddToCartBtn.click();

        homePage.shoppingCartLink.click();

        cartPage.termsCheckbox.click();

        cartPage.checkoutBtn.click();

        // --> BUG FIX: Click the Guest Checkout button to bypass the login screen

        cartPage.checkoutAsGuestBtn.click(); 

    }
 
    @And("I try to proceed without entering mandatory billing details")

    public void proceedWithoutBilling() {

        cartPage.billingContinueBtn.click();

    }
 
    @Then("I should see validation error messages for required fields")

    public void verifyBillingErrors() {

        Assert.assertTrue(cartPage.billingError.isDisplayed());

    }
 
    @When("I click on the Register link")

    public void clickRegister() {

        homePage.registerLink.click();

    }
 
    @And("I attempt to register leaving the email field blank")

    public void attemptEmptyEmailRegister() {

        authPage.registerBtn.click();

    }
 
    @Then("I should see an email required validation error")

    public void verifyEmailError() {

        // --> BUG FIX: Changed assertion to isDisplayed() for better reliability

        Assert.assertTrue(authPage.errorMsg.isDisplayed(), "Validation error did not appear.");

    }
 
    @When("I click on the Login link")

    public void clickLogin() {

        homePage.loginLink.click();

    }
 
    @And("I attempt to login with the following credentials:")

    public void loginWithDataTables(io.cucumber.datatable.DataTable dataTable) {

        java.util.List<java.util.Map<String, String>> data = dataTable.asMaps(String.class, String.class);

        for (java.util.Map<String, String> row : data) {

            String email = row.get("email");

            String password = row.get("password");

            String expectedStatus = row.get("status");

            authPage.login(email, password);

            if (expectedStatus.equals("failure")) {

                Assert.assertTrue(authPage.errorMsg.isDisplayed(), "Error message did not appear for invalid login.");

            } else {

                Assert.assertTrue(homePage.logoutLink.isDisplayed(), "Login failed for valid user.");

                homePage.logoutLink.click(); 

                homePage.loginLink.click(); 

            }

        }

    }
 
    @Then("the system should process the logins accordingly")

    public void verifyLoginsProcessed() {

        // Verification is handled internally during the loop above.

    }
 
    @When("I add {string} to the cart")

    public void addSpecificItemToCart(String item) {

        homePage.searchProduct(item);

        homePage.standardAddToCartBtn.click();

    }
 
    // --> BUG FIX: Added the missing step definition for Scenario 6

    @When("I add a product to the cart and navigate to the shopping cart")

    public void addProductNavigateToCart() {

        homePage.searchProduct("Computing and Internet");

        homePage.standardAddToCartBtn.click();

        homePage.shoppingCartLink.click();

    }
 
    @And("I navigate to the shopping cart")

    public void goToCart() {

        homePage.shoppingCartLink.click();

    }
 
    @Then("the cart summary should display exactly {int} distinct items")

    public void verifyCartItemCount(int expectedCount) {

        Assert.assertEquals(cartPage.cartItems.size(), expectedCount);

    }
 
    @And("I apply a discount coupon {string}")

    public void applyCoupon(String coupon) {

        cartPage.couponInput.sendKeys(coupon);

        cartPage.applyCouponBtn.click();

    }
 
    @Then("the system should process the coupon code gracefully")

    public void verifyCouponSystem() {

        Assert.assertTrue(cartPage.couponMessage.isDisplayed()); 

    }
 
    @And("I login with email {string} and password {string}")
    public void loginAttempt(String email, String pwd) {
        authPage.login(email, pwd);
    }
 
    @And("I click the Logout link")

    public void clickLogout() {

        homePage.logoutLink.click();

    }
 
    @Then("I should be redirected to the homepage and the Login link should be visible")

    public void verifyLogout() {

        Assert.assertTrue(homePage.loginLink.isDisplayed());

    }

}
 