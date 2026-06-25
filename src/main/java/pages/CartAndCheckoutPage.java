package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import java.util.List;
 
public class CartAndCheckoutPage extends BasePage {
 
    @FindBy(id = "termsofservice") public WebElement termsCheckbox;
    @FindBy(id = "checkout") public WebElement checkoutBtn;
    // --> BUG FIX: Added the Guest Checkout button locator
    @FindBy(css = "input.checkout-as-guest-button") public WebElement checkoutAsGuestBtn; 
    @FindBy(css = ".cart-item-row") public List<WebElement> cartItems;
    @FindBy(css = "input[onclick='Billing.save()']") public WebElement billingContinueBtn;
    @FindBy(css = ".field-validation-error") public WebElement billingError;
    @FindBy(name = "discountcouponcode") public WebElement couponInput;
    @FindBy(name = "applydiscountcouponcode") public WebElement applyCouponBtn;
    @FindBy(css = ".message") public WebElement couponMessage;
 
    public CartAndCheckoutPage(WebDriver driver) { super(driver); }
}