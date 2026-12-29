package tests;

import Base.*;
import WrapperMethod.WrapperClass;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.Test;

import java.time.Duration;

public class LoginTest extends BaseTest {

      @Test
      public void logintest()
      {
        new LoginPage(driver).loginPage();
      }



}