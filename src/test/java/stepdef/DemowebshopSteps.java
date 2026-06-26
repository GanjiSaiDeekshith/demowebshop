package stepdef;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import hooks.Hooks;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.AuthPage;
import pages.CartAndCheckoutPage;
import pages.HomePage;
import utils.ConfigReader;

public class DemowebshopSteps {

    WebDriver driver = Hooks.getDriver();

    HomePage homePage = new HomePage(driver);
    AuthPage authPage = new AuthPage(driver);
    CartAndCheckoutPage cartPage = new CartAndCheckoutPage(driver);

    // -------------------- NAVIGATION --------------------

    @Given("I navigate to the Demowebshop homepage")
    public void navigateToHome() {

        driver.get(ConfigReader.getProperty("url"));

        // ✅ ensure logged out before test
        try {
            if (homePage.logoutLink.isDisplayed()) {
                homePage.logoutLink.click();
            }
        } catch (Exception ignored) {}
    }

    // -------------------- SEARCH & ADD TO CART --------------------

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
        Assert.assertTrue(
                homePage.notificationBar.getText().contains("The product has been added"),
                "Product not added to cart"
        );
    }

    @When("I add {string} to the cart")
    public void addSpecificItemToCart(String item) {
        homePage.searchProduct(item);
        homePage.standardAddToCartBtn.click();
    }

    // -------------------- CHECKOUT --------------------

    @When("I add a product to the cart and navigate to checkout")
    public void navigateToCheckout() {
        homePage.searchProduct("Computing and Internet");
        homePage.standardAddToCartBtn.click();
        homePage.shoppingCartLink.click();
        cartPage.termsCheckbox.click();
        cartPage.checkoutBtn.click();
        cartPage.checkoutAsGuestBtn.click();
    }

    @And("I try to proceed without entering mandatory billing details")
    public void proceedWithoutBilling() {
        cartPage.billingContinueBtn.click();
    }

    @Then("I should see validation error messages for required fields")
    public void verifyBillingErrors() {
        Assert.assertTrue(cartPage.billingError.isDisplayed(), "Billing error not displayed");
    }

    // -------------------- REGISTRATION --------------------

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
        Assert.assertTrue(authPage.errorMsg.isDisplayed(), "Validation error did not appear.");
    }

    // -------------------- LOGIN --------------------

    @When("I click on the Login link")
    public void clickLogin() {
        homePage.loginLink.click();
    }

    @And("I login with email {string} and password {string}")
    public void loginAttempt(String email, String pwd) {
        authPage.login(email, pwd);
    }

    // FIX 1: Added missing step
    @When("I login with valid credentials")
    public void i_login_with_valid_credentials() {
        loginAttempt("validuser@example.com", "valid123");
    }

    // FIX 2: Added missing step
    @Then("I should see the login status as {string}")
    public void i_should_see_the_login_status_as(String status) {

        if (status.equalsIgnoreCase("success")) {

            try {
                Assert.assertTrue(
                    driver.getPageSource().contains("Log out"),
                    "Login success expected but Logout link not found"
                );
            } catch (Exception e) {
                Assert.fail("Login success validation failed");
            }

        } else if (status.equalsIgnoreCase("failure")) {

            Assert.assertTrue(authPage.errorMsg.isDisplayed(),
                    "Expected login failure but no error message");
        }
    }

    // -------------------- LOGIN USING DATATABLE --------------------

    @And("I attempt to login with the following credentials:")
    public void loginWithDataTables(io.cucumber.datatable.DataTable dataTable) {

        java.util.List<java.util.Map<String, String>> data =
                dataTable.asMaps(String.class, String.class);

        for (java.util.Map<String, String> row : data) {

            String email = row.get("email");
            String password = row.get("password");
            String expectedStatus = row.get("status");

            authPage.login(email, password);

            if (expectedStatus.equals("failure")) {

                Assert.assertTrue(authPage.errorMsg.isDisplayed(),
                        "Error message did not appear for invalid login.");

            } else {

                Assert.assertTrue(homePage.logoutLink.isDisplayed(),
                        "Login failed for valid user.");

                homePage.logoutLink.click();
                homePage.loginLink.click();
            }
        }
    }

    @Then("the system should process the logins accordingly")
    public void verifyLoginsProcessed() {
        // already validated
    }

    // -------------------- CART --------------------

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

    // -------------------- COUPON --------------------

    @And("I apply a discount coupon {string}")
    public void applyCoupon(String coupon) {
        cartPage.couponInput.sendKeys(coupon);
        cartPage.applyCouponBtn.click();
    }

    @Then("the system should process the coupon code gracefully")
    public void verifyCouponSystem() {
        Assert.assertTrue(cartPage.couponMessage.isDisplayed());
    }

    // -------------------- LOGOUT --------------------


    @And("I click the Logout link")
    public void clickLogout() {

        try {
            if (homePage.logoutLink.isDisplayed()) {
                homePage.logoutLink.click();
            } else {
                System.out.println("Logout skipped: user not logged in");
            }
        } catch (Exception e) {
            System.out.println("Logout skipped due to exception");
        }
    }



    @Then("I should be redirected to the homepage and the Login link should be visible")
    public void verifyLogout() {
        Assert.assertTrue(homePage.loginLink.isDisplayed());
    }
}
