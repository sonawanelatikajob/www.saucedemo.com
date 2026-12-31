package Base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class FinishPage extends BasePage {
    public FinishPage(WebDriver driver) {
        super(driver);
    }
    public void finish()
    {
        WebElement finishbtn = getElementById(driver, "finish");
        clickOnElement(finishbtn);

        WebElement generatepdffile =getElementById(driver,"generate-pdf-order");
        clickOnElement(generatepdffile);
    }
}
