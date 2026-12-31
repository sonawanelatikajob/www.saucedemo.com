/*package tests;

import Base.CheckOutPage;
import org.testng.annotations.Test;

public class CheckOutTest extends InventoryTest{
    @Test(dependsOnMethods = {"addToCartTest"})
    public void userDetailCheckOut()
    {
        CheckOutPage checkoutpage= new CheckOutPage(driver);
        System.out.println("into user detail check out method");
    }

}*/
package tests;

import Base.CheckOutPage;
import org.testng.annotations.Test;

public class CheckOutTest extends CartTest {

    @Test(groups = "checkout", dependsOnGroups = "carttest")//(dependsOnMethods = {"addToCartTest","logintest"})
    public void userDetailCheckOut() {


        new CheckOutPage(driver).userCheckOutDetail();



    }
}
