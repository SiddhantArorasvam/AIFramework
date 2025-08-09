package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.LoginPage;
import base.DriverManager;

public class LoginTest extends BaseTest {
    
    @Test
    public void validLoginTest() {
        
        //creating object for login page class
        LoginPage loginPage = new LoginPage(DriverManager.getDriver());
        loginPage.login("tutorial", "tutorial");
        
        String actualTitle = DriverManager.getDriver().getTitle();
        Assert.assertTrue(actualTitle.contains("Login"), "Login failed or incorrect page title");
    }
}