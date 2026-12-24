package tests;

import Base.*;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class LoginTest extends BasePage {
    WebDriver driver;

    @BeforeMethod
    public void loader()
    {
        driver=initializer();


    }
    @Test
    public void homePage()
    {
        new LoginPage(driver).loginPage();
        
    }
    @AfterMethod
      public void unloader()
    {
        tearDown();
    }
}
