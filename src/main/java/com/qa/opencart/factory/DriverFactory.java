package com.qa.opencart.factory;

import com.qa.opencart.Exceptions.BrowserException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.safari.SafariDriver;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;

public class DriverFactory {

    WebDriver driver;
    Properties prop;

    /**
     * this method is used to intialize the browser on basis of given browser name
     *
     * @param
     */
    public WebDriver initDriver(Properties prop) {
     String browserName=   prop.getProperty("browser");
        System.out.println("Browser name: "+  browserName);
        switch (browserName.toLowerCase().trim()) {
            case "chrome":
                ChromeOptions chromeOptions = new ChromeOptions();
            //    chromeOptions.addArguments("user-data-dir=C:/selenium/chrome-profile");
                chromeOptions.addArguments("--disable-notifications");
                chromeOptions.addArguments("--incognito");
                chromeOptions.addArguments("--disable-blink-features=AutomationControlled");
                driver = new ChromeDriver(chromeOptions);
                break;
           //     driver = new ChromeDriver();
                //break;
            case "edge":
                driver = new EdgeDriver();
                break;
            case "firefox":
                driver = new FirefoxDriver();
                break;

            case "safari":
                driver = new SafariDriver();
            default:
                System.out.println("Please pass the Right Browser" + browserName);
                throw new BrowserException("Invalid Browser");
        }


        driver.get(prop.getProperty("url"));


        driver.manage().window().maximize();
        driver.manage().deleteAllCookies();
        return driver;

    /*
    all driver related code
     */
    }

    /**
     * this is used to init config properties
     * @return
     */
    public Properties initprop() {
        prop = new Properties();
        try {
            FileInputStream ip = new FileInputStream("./src/test/resources/config/config.properties");
            prop.load(ip);


        } catch (FileNotFoundException e) {
            e.printStackTrace();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        return prop;
    }
}