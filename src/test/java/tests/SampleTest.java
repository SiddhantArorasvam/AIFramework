
package tests;

import base.DriverManager;
import org.testng.Assert;
import org.testng.annotations.Test;

public class SampleTest extends BaseTest {
    
    @Test
    public void verifyTitle() {
        String actualTitle = DriverManager.getDriver().getTitle();
        Assert.assertTrue(actualTitle.contains("Welcome"));
    }
}