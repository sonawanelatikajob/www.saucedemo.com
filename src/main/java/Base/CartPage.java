package Base;

import org.openqa.selenium.WebDriver;

public class CartPage extends BasePage {
    public  static String cartName,cartDescription,cartAmount;
    public CartPage(WebDriver driver)
    {
        super(driver);
    }
    public void cartChecker(){

        cartName = getElementByXpath(driver,"//a[@id='item_4_title_link']//div").getText();
        cartDescription = getElementByXpath(driver,"//a[@id='item_4_title_link']/following-sibling::div[@class='inventory_item_desc']").getText();
        cartAmount = getElementByXpath(driver, "//a[@id='item_4_title_link']/following-sibling::div/div").getText();
    }
}
