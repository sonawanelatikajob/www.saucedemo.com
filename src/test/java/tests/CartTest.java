package tests;

import Base.CartPage;
import Base.InventoryPage;
import Base.LoginPage;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.sql.SQLOutput;

public class CartTest extends InventoryTest{

    @Test(groups = "carttest", dependsOnGroups = "inventory")
    public void cartTester()
    {
       /* new LoginPage(driver).loginPage();
        new InventoryPage(driver).addToCart();*/
        new CartPage(driver).cartChecker();
        Assert.assertEquals(InventoryPage.productName,CartPage.cartName);
        Assert.assertEquals(InventoryPage.productDescription,CartPage.cartDescription);
        Assert.assertEquals(InventoryPage.productAmount,CartPage.cartAmount);

    }

}
