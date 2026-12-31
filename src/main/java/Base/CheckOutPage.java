package Base;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class CheckOutPage extends BasePage{

    public CheckOutPage(WebDriver driver)
    {
        super(driver);
    }
    public void userCheckOutDetail()
    {
        WebElement form = getElementByXpath(driver,"//form[@aria-label='Checkout information']");

        WebElement firstName = form.findElement(By.id("first-name"));

       WebElement lastName = getElementById(driver,"last-name");
        WebElement postalCode =getElementById(driver,"postal-code");
        setText(firstName,"john");
        setText(lastName,"doe");
        setText(postalCode,"234234");
        WebElement continueCheckOut = getElementById(driver,"continue");
        clickOnElement(continueCheckOut);
    }
}
