package com.qa.opencart.pages;

import com.qa.opencart.utils.ElementUtil;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.ArrayList;
import java.util.List;

import static com.qa.opencart.Constants.AppConstant.*;

public class AccountPage {

    private WebDriver driver;
    private ElementUtil eleutil;
    private final By Headers = By.xpath("//div[@id='content']//h2");
    private final By SearchIcon = By.xpath("//div[@id='search']//button");
    private final By Search = By.name("search");

    public AccountPage(WebDriver driver) {

        this.driver = driver;
        eleutil = new ElementUtil(driver);

    }


    public String getAccPageTitle() {

        String Title = eleutil.waitforTitleContains(HOME_PAGE_TITLE, DEFAULT_TIMEOUT);
        System.out.println("Home Page Title:" + Title);
        return Title;


    }

    public String getAccPageURL() {

        String HomePageURL = eleutil.waitForURLContains(HOME_PAGE_FRACTION_URL, DEFAULT_TIMEOUT);
        //String PageURL = driver.getCurrentUrl();
        System.out.println("Home Page URL:" + HomePageURL);
        return HomePageURL;


    }

    public List<String> getAccPageHeaders() {

        List<WebElement> headerList = eleutil.getElements(Headers);
        List<String> headerValList = new ArrayList<String>();
        for (WebElement e : headerList) {
            String text = e.getText();
            headerValList.add(text);
            System.out.println("Account Page Headers" + headerValList);


        }

        return headerValList;

    }


    public SearchResultsPage doSearch(String searchkey) {
        eleutil.doActionssendkeys(Search, searchkey);
        eleutil.doclick(SearchIcon);
        return new SearchResultsPage(driver);


    }


}