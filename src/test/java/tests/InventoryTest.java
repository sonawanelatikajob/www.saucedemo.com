package tests;

import Base.BasePage;
import Base.InventoryPage;

import Base.LoginPage;
import WrapperMethod.WrapperClass;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;




public class InventoryTest extends BaseTest {



   @Test
    public  void addToCartTest(){
       new LoginPage(driver).loginPage();
       InventoryPage  inventoryPage = new InventoryPage(driver);
        inventoryPage.addToCart();
        BasePage basepage = new BasePage(driver);
        basepage.waitfor3secjavaScriptExecuter(driver);
        Assert.assertTrue(basepage.getElementByXpath(driver, "//button[@id='remove-sauce-labs-backpack']").getText().equals("Remove"));
    }
   @Test//(dependsOnMethods = {"tests.LoginTest.logintest"})
    public void homePage()
    {
      //  logintest();
       new LoginPage(driver).loginPage();
        String url="https://www.saucedemo.com/inventory.html";
        BasePage basepage = new BasePage(driver);
        basepage.waitfor3secjavaScriptExecuter(driver);
        basepage.waitForHomePage(driver,url);

       Assert.assertTrue(driver.getCurrentUrl().equals(url));

    }


    }

