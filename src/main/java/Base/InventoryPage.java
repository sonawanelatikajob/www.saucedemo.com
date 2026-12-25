package Base;

import Utils.Utils;
import WrapperMethod.WrapperClass;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class InventoryPage extends WrapperClass {

    public InventoryPage(WebDriver driver) {
        super(driver);
    }

    public void addToCart() {
        WebElement addToCartBtn = getElementByXpath(driver, "//button[@id='add-to-cart-sauce-labs-backpack']");
        clickOnElement(addToCartBtn);

    }
}