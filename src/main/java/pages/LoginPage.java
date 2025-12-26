package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import base.BasePage;

public class LoginPage extends BasePage {
    
    private final By username = By.id("user-name");
    private final By password = By.id("password");
    private final By loginBtn = By.id("login-button");
    private final By errorMsg = By.cssSelector("[data-test='error']");

    public LoginPage(WebDriver driver){
        super(driver);
    }

    public LoginPage inputUsername (String user){
        type(username, user);
        return this;
    }

    public LoginPage inputPassword (String pass){
        type(password, pass);
        return this;
    }

    public InventoryPage clickLoginSuccess(){
        click(loginBtn);
        waitUrlContains("inventory");
        return new InventoryPage(driver);
    }

    public String getErrorText(){
        return waitVisible(errorMsg).getText();
    }

    public LoginPage clickLoginExpectError(){
        click(loginBtn);
        waitVisible(errorMsg);
        return this;
    }

}
