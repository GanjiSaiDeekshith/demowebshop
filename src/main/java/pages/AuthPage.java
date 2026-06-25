package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
 
public class AuthPage extends BasePage {
 
    @FindBy(id = "Email") public WebElement emailInput;
    @FindBy(id = "Password") public WebElement passwordInput;
    @FindBy(css = "input[value='Log in']") public WebElement loginBtn;
    @FindBy(id = "register-button") public WebElement registerBtn;
    @FindBy(css = ".validation-summary-errors, .field-validation-error") public WebElement errorMsg;
 
    public AuthPage(WebDriver driver) { super(driver); }
 
    public void login(String email, String pwd) {
        emailInput.sendKeys(email);
        passwordInput.sendKeys(pwd);
        loginBtn.click();
    }
}