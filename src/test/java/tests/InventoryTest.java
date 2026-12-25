package tests;

import Base.BasePage;
import Base.InventoryPage;

import WrapperMethod.WrapperClass;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;




public class InventoryTest extends BasePage {

    InventoryPage  inventoryPage = new InventoryPage(driver);
    WrapperClass wrapperClass = new WrapperClass(driver);

    @Test
    public  void addToCartTest(){
        inventoryPage.addToCart();
        wrapperClass.waitfor3secjavaScriptExecuter(driver);
        Assert.assertTrue(wrapperClass.getElementByXpath(driver, "//button[@id='remove-sauce-labs-backpack']").getText().equals("Remove"));
    }



    }

