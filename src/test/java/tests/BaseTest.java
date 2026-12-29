package tests;

import Base.BasePage;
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
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;

import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

public class BaseTest {
public  WebDriver driver;

 @BeforeClass
    public void setup()
    {
        driver= initializer();
    }

    Utils utils = new Utils();

    public WebDriver initializer()
    {
        String browser;
        if (StringUtils.isBlank(System.getProperty("browser"))) {
            browser = utils.getvalue("browser");
        } else {
            browser = System.getProperty("browser");
            System.out.println(browser);
        }

        if (browser.equals("chrome")) {
            driver = new ChromeDriver(prepareBrowserOptionChrome());
        } else if (browser.equals("edge")){
            driver = new EdgeDriver(prepareBrowserOptionEdge());
            // execute on other browser
        }
        // To maximize window
        driver.manage().window().maximize();
        driver.get(geturl());
        return driver;
    }
    public ChromeOptions prepareBrowserOptionChrome()
    {
        ChromeOptions options = new ChromeOptions();

        Map<String, Object> prefs = new HashMap<>();

        prefs.put("credentials_enable_service", false);
        prefs.put("profile.password_manager_enabled", false);
        prefs.put("profile.password_manager_leak_detection", false);

        options.setExperimentalOption("prefs", prefs);
        return options;
    }


    public EdgeOptions prepareBrowserOptionEdge()
    {
        EdgeOptions options = new EdgeOptions();

        Map<String, Object> prefs = new HashMap<>();

        prefs.put("credentials_enable_service", false);
        prefs.put("profile.password_manager_enabled", false);

        options.setExperimentalOption("prefs", prefs);
        return options;
    }
    public String geturl()
    {

        return utils.getvalue("url");
    }

    // @AfterSuite(alwaysRun = true)
    @AfterClass
    public void tearDown() {

        if (driver != null) {
            driver.quit();
        }
    }



}
