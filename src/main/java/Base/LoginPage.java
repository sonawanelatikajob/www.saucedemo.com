package Base;

import Utils.Utils;
import WrapperMethod.WrapperClass;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class LoginPage extends WrapperClass {
    WebDriver driver;
    Utils utils = new Utils();
    public LoginPage(WebDriver driver)
    { this.driver=driver;
       }
       public void loginPage()
       {
           WebElement username= getElementByXpath(driver,"//input[@id='user-name']");
           setText(username,utils.getvalue("username"));
           WebElement password= getElementByXpath(driver,"//input[@id='password']");
           setText(password,utils.getvalue("password"));
           WebElement loginbtn= getElementByXpath(driver,"//input[@id='login-button']") ;
           clickOnElement(loginbtn);
       }

}
