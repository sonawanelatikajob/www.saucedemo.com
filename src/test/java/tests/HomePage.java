package tests;

import Base.BasePage;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class HomePage
{
    @BeforeMethod
     public void test()
    {
      BasePage page= new BasePage();
      page.initializer();
    }
    @Test
    public  void print()
    {

    }

}
