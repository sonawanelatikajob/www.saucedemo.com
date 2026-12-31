package tests;

import Base.*;
import org.testng.annotations.Test;



public class LoginTest extends BaseTest {

      @Test (groups = "login")
      public void logintest()
      {
        new LoginPage(driver).loginPage();
      }



}