package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
 
public class HomePage extends BasePage {
 
    @FindBy(linkText = "Register") public WebElement registerLink;
    @FindBy(linkText = "Log in") public WebElement loginLink;
    @FindBy(linkText = "Log out") public WebElement logoutLink;
    @FindBy(id = "small-searchterms") public WebElement searchBox;
    @FindBy(css = "input[value='Search']") public WebElement searchBtn;
    @FindBy(css = ".product-box-add-to-cart-button") public WebElement standardAddToCartBtn;
    @FindBy(css = ".content") public WebElement notificationBar;
    @FindBy(linkText = "Shopping cart") public WebElement shoppingCartLink;
 
    public HomePage(WebDriver driver) { super(driver); }
 
    public void searchProduct(String productName) {
        searchBox.clear();
        searchBox.sendKeys(productName);
        searchBtn.click();
    }
}