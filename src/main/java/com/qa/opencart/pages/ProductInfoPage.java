package com.qa.opencart.pages;

import com.qa.opencart.utils.ElementUtil;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static com.qa.opencart.Constants.AppConstant.*;

public class ProductInfoPage {
    private WebDriver driver;
    private ElementUtil eleutil;
    private final By productMetaData =    By.xpath("(//div[@id='content']//ul[@class='list-unstyled'])[1]/li");
    private final By productPriceData =   By.xpath("(//div[@id='content']//ul[@class='list-unstyled'])[2]/li");
    private Map<String, String> productMap;


    private final By ProductHeader = By.tagName("h1");
    private final By Productimages = By.cssSelector("ul.thumbnails img");

    public ProductInfoPage(WebDriver driver) {

        this.driver = driver;
        eleutil = new ElementUtil(driver);

    }


    public String getProductHeader() {

        String Header = eleutil.waitForElementVisible(ProductHeader, DEFAULT_TIMEOUT).getText();
        System.out.println(Header);
        return Header;

    }

    public int getProductImagesCount() {
        int imagecount = eleutil.waitForAllElementsVisible(Productimages, DEFAULT_TIMEOUT).size();
        System.out.println("Total Number of images " + imagecount);

        return imagecount;
    }


    public Map<String, String> getProductDetailsMap()
    {
        productMap = new HashMap<String, String>();
productMap.put("productheader",getProductHeader());
productMap.put("productimages",String.valueOf(getProductImagesCount()));
        getProductMetaData();
        getProductPriceData();
        System.out.println("The full  product info value is "+productMap);
        return productMap;

    }




    private void getProductMetaData() {

        List<WebElement> MetaList = eleutil.waitForAllElementsVisible(productMetaData, DEFAULT_TIMEOUT);
        List<String> MetaData = new ArrayList<String>();
        for (WebElement e : MetaList) {
            String MetaDataText = e.getText();
            String meta[] = MetaDataText.split(":");
            String metaKey = meta[0].trim();
            String metaValue = meta[1].trim();
            productMap.put(metaKey, metaValue);


        }


    }



    private void getProductPriceData()
    {

List<WebElement> pricelist= eleutil.waitForAllElementsVisible(productPriceData,DEFAULT_TIMEOUT);
String ProductPrice= pricelist.get(0).getText();
String ExTaxPrice= pricelist.get(1).getText().split(":")[1].trim();
productMap.put("ProductPrice",ProductPrice);
        productMap.put("ExTaxPrice",ExTaxPrice);


    }



}