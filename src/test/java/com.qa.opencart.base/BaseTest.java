package com.qa.opencart.base;

import com.aventstack.chaintest.plugins.ChainTestListener;
import com.qa.opencart.factory.DriverFactory;
import com.qa.opencart.pages.*;
import com.qa.opencart.tests.SearchPageTests;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Listeners;
import org.testng.annotations.Parameters;

import java.util.Properties;
@Listeners(ChainTestListener.class)
public class BaseTest {


    WebDriver driver;
    DriverFactory df;
 protected   Properties prop;
   protected LoginPage loginpage;
   protected AccountPage accountpage;
   protected SearchResultsPage searchpage;
protected ProductInfoPage productinfopage;



    protected RegisterPage registerpage;
    @Parameters({"browser"})
    @BeforeTest
    public void setup(String browserName) {
        df = new DriverFactory();
        prop=   df.initprop();

        //browserName is passed from.xml file
        if(browserName !=null)
        {

prop.setProperty("browser",browserName);

        }
        driver = df.initDriver(prop);

        loginpage = new LoginPage(driver);

    }

    @AfterTest
    public void teardown() {
      driver.quit();

    }


}