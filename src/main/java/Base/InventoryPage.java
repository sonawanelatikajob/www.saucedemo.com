package Base;

import Utils.Utils;
import WrapperMethod.WrapperClass;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class InventoryPage extends BasePage {

     public  static String productName,productDescription,productAmount;
    public InventoryPage(WebDriver driver) {
        super(driver);
    }


    public void addToCart() {
        WebElement addToCartBtn = getElementByXpath(driver, "//button[@id='add-to-cart-sauce-labs-backpack']");
        clickOnElement(addToCartBtn);
        productName = getElementByXpath(driver,"//a[@id='item_4_title_link']//div").getText();
        productDescription = getElementByXpath(driver,"//a[@id='item_4_title_link']/following-sibling::div").getText();
        productAmount = getElementByXpath(driver, "//div[text()='" + productName + "']/parent::a/parent::div/following-sibling::div/div").getText();
        System.out.println("productName="+productName);
        System.out.println("productDescription="+productDescription);
        System.out.println("productAmount="+productAmount);
        WebElement inventoryCart=getElementByXpath(driver,"//a[@class='shopping_cart_link']");
        clickOnElement(inventoryCart);

    }

    {

    }
}