package tests;

import Base.*;
import WrapperMethod.WrapperClass;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.time.Duration;

public class LoginTest extends BasePage {
    WebDriver driver;
    WrapperClass wrapperClass = new WrapperClass(driver);

    @BeforeMethod
    public void loader()
    {
           driver=initializer();
           homePage();
    }
      @Test
      public void test()
      {

      }



    //@Test
    public void homePage()
    {  String url="https://www.saucedemo.com/inventory.html";
        new LoginPage(driver).loginPage();
        wrapperClass.waitForHomePage(driver,url);
       Assert.assertTrue(driver.getCurrentUrl().equals(url));

    }
    @AfterMethod
      public void unloader()
    {
        wrapperClass.waitfor3secjavaScriptExecuter(driver);

        tearDown();
    }
}