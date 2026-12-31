package Base;

import Utils.Utils;
import org.apache.commons.lang3.StringUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.IOException;
import java.io.InputStream;
import java.time.Duration;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;

public class BasePage {
    protected WebDriver driver;
    public BasePage(WebDriver driver ){
        this.driver=driver;

    }
    public void clickOnElement(WebElement element) {
        element.click(); // selenium method
    }

    /**
     * This method to enter text in given element.
     * @param element input
     */
    public void setText(WebElement element, String input) {
        element.sendKeys(input);
    }

    /**
     * This method used to verify element is displayed or not.
     * @param element element
     * @return true if displayed else false
     */
    public boolean isElementDisplayed(WebElement element) {
        return element.isDisplayed();
    }

    /**
     * This method used to wait for given element to be visible.
     * @param by by
     * @param driver driver
     */
    public void waitForElementToVisible(By by, WebDriver driver) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
        wait.until(ExpectedConditions.visibilityOfElementLocated(by));
    }
    public void waitForHomePage(WebDriver driver,String url)
    {
        WebDriverWait wait = new WebDriverWait(driver,
                Duration.ofSeconds(10));

        wait.until(ExpectedConditions.urlToBe(url));
    }
    public void waitfor3secjavaScriptExecuter(WebDriver driver)
    {
        JavascriptExecutor js = (JavascriptExecutor) driver;

        js.executeAsyncScript(
                "var callback = arguments[arguments.length - 1];" +
                        "setTimeout(callback, 3000);"
        );

    }
    /**
     * This method used to move to given element.
     * @param element element
     * @param driver driver
     */
    public void moveToElement(WebElement element, WebDriver driver) {
        Actions actions = new Actions(driver);
        actions.moveToElement(element).perform();
    }

    /**
     * This method used to move to given element and click.
     * @param element element
     * @param driver driver
     */
    public void moveToElementAndClick(WebElement element, WebDriver driver) {
        Actions actions = new Actions(driver);
        actions.moveToElement(element).click().build().perform();
    }
    public WebElement getElementByXpath(WebDriver driver,String path)
    {
        return driver.findElement(By.xpath(path));
    }
    public WebElement getElementById(WebDriver driver,String id)
    {
        return driver.findElement(By.id(id));
    }





}
