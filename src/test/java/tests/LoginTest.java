package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.InventoryPage;
import pages.LoginPage;

public class LoginTest extends BaseTest{

    @Test
    public void validLoginTest(){
        LoginPage login = new LoginPage(driver);

        InventoryPage inventory = login
            .inputUsername("standard_user")
            .inputPassword("secret_sauce")
            .clickLoginSuccess();

        Assert.assertTrue(inventory.isAt(), "Harusnya ke inventory");

    }

    @Test
    public void invalidLoginTest(){
        LoginPage login = new LoginPage(driver);

        login.inputUsername("standard_user")
            .inputPassword("wrong_password")
            .clickLoginExpectError();

        Assert.assertEquals(
            login.getErrorText().trim(),
            "Epic sadface: Username and password do not match any user in this service"
        );
    }
    
}
 