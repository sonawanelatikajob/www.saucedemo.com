package Base;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class CartPage extends BasePage {
    public  static String cartName,cartDescription,cartAmount;
    public CartPage(WebDriver driver)
    {
        super(driver);
    }
    public void cartChecker(){

        cartName = getElementByXpath(driver,"//a[@id='item_4_title_link']//div").getText();
        System.out.println(cartName);

        cartDescription = getElementByXpath(driver,"//a[@id='item_4_title_link']/following-sibling::div[@class='inventory_item_desc']").getText();
        cartAmount = getElementByXpath(driver, "//a[@id='item_4_title_link']/following-sibling::div/div").getText();
       // waitForElementToVisible(By.id("checkout"),driver);
        WebElement cartCheck = getElementByXpath(driver,"//button[@id='checkout']");//getElementById(driver,"checkout");
        //System.out.println(cartCheck.getText());
        //waitForElementToVisible(By.id("checkout"),driver);
                  clickOnElement(cartCheck);
    }
}
