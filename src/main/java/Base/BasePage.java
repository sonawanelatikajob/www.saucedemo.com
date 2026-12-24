package Base;

import Utils.Utils;
import org.apache.commons.lang3.StringUtils;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;

import java.io.IOException;
import java.io.InputStream;
import java.time.Duration;
import java.util.Properties;

public class BasePage {
    public static WebDriver driver;

    Utils utils = new Utils();
    public WebDriver initializer()
    {
       // WebDriver driver = new ChromeDriver();

        String browser;
        if (StringUtils.isBlank(System.getProperty("browser"))) {
            browser = utils.getvalue("browser");
        } else {
            browser = System.getProperty("browser");
            System.out.println(browser);
        }

        if (browser.equals("chrome")) {
            driver = new ChromeDriver();
        } else if (browser.equals("edge")){
            driver = new EdgeDriver();
            // execute on other browser
        }
        // To maximize window
        driver.manage().window().maximize();
        driver.get(geturl());
        return driver;
    }
    public String geturl()
    {

        return utils.getvalue("url");
    }

    // @AfterSuite(alwaysRun = true)
    public void tearDown() {

        if (driver != null) {
            driver.quit();
        }
    }



}
