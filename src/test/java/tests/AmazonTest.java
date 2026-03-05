package tests;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.testng.annotations.Test;

import java.net.URL;

public class AmazonTest {

    public WebDriver driver;

    public WebDriver createDriver(String browser) throws Exception {

        DesiredCapabilities cap = new DesiredCapabilities();

        if(browser.equalsIgnoreCase("chrome"))
            cap.setBrowserName("chrome");

        if(browser.equalsIgnoreCase("firefox"))
            cap.setBrowserName("firefox");

        if(browser.equalsIgnoreCase("edge"))
            cap.setBrowserName("MicrosoftEdge");

        driver = new RemoteWebDriver(
                new URL("http://localhost:4444/wd/hub"),
                cap);

        return driver;
    }

    @Test
    public void amazonChromeTest() throws Exception {

        driver = createDriver("chrome");

        driver.get("https://www.amazon.in");

        System.out.println("Chrome Title: " + driver.getTitle());

        driver.quit();
    }

    @Test
    public void amazonFirefoxTest() throws Exception {

        driver = createDriver("firefox");

        driver.get("https://www.amazon.in");

        System.out.println("Firefox Title: " + driver.getTitle());

        driver.quit();
    }

    @Test
    public void amazonEdgeTest() throws Exception {

        driver = createDriver("edge");

        driver.get("https://www.amazon.in");

        System.out.println("Edge Title: " + driver.getTitle());

        driver.quit();
    }
}