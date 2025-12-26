package pages;

import org.openqa.selenium.WebDriver;

import base.BasePage;

public class InventoryPage extends BasePage {
    
    public InventoryPage(WebDriver driver){
        super(driver);
    }

    public boolean isAt(){
        return driver.getCurrentUrl().contains("inventory");
    }
}
