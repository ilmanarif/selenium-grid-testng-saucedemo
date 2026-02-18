package org.example.test;

import org.example.pages.LoginPage;
import org.example.pages.ProductPage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.annotations.*;

import java.net.MalformedURLException;
import java.net.URL;

public class BestTest {
    WebDriver driver;


    @BeforeMethod
    @Parameters({"browser", "gridUrl"})
    public void setup(String browser, String gridUrl) throws MalformedURLException {
//        driver = new ChromeDriver();
//        driver.manage().window().maximize();
//        driver.get("https://www.saucedemo.com");
        DesiredCapabilities capabilities = new DesiredCapabilities();

        if(browser.equalsIgnoreCase("chrome")) {
            capabilities.setBrowserName("chrome");
        } else if(browser.equalsIgnoreCase("firefox")) {
            capabilities.setBrowserName("firefox");
        } else if(browser.equalsIgnoreCase("edge")) {
            capabilities.setBrowserName("MicrosoftEdge");
        }
        driver = new RemoteWebDriver(new URL(gridUrl), capabilities);
        driver.get("https://www.saucedemo.com/");
    }

    @AfterMethod
    public void teardown() {
        driver.quit();
    }


}
