package tests;

import org.testng.annotations.Test;
import pages.LoginPage;
import base.DriverManager;
import utils.FakerUtils;

public class LoginTestWithAI extends BaseTest {
    
    @Test
    public void loginTestWithFakerAndAI() {
        // Faker se random username/password
        String username = FakerUtils.getRandomUsername();
        String password = FakerUtils.getRandomPassword();
        
        // Login attempt
        LoginPage loginPage = new LoginPage(DriverManager.getDriver());
        loginPage.login(username, password);
        
       
        
        
    }
}
