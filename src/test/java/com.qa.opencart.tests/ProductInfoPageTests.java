package com.qa.opencart.tests;

import com.qa.opencart.base.BaseTest;
import com.qa.opencart.utils.CSVUtil;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import java.util.Map;

public class ProductInfoPageTests extends BaseTest {


    @BeforeClass
    public void productInfoSetup() {
        accountpage = loginpage.doLogin(prop.getProperty("username"), prop.getProperty("password"));


    }

    @Test(dataProvider="getProductTestData")
    public void productHeaderTest(String searchKey, String productName) {
        searchpage = accountpage.doSearch(searchKey);
        productinfopage = searchpage.selectProduct(productName);
        String actHeader = productinfopage.getProductHeader();
        Assert.assertEquals(actHeader, productName);


    }


    @DataProvider
    public Object[] [] getProductCSVData()
    {


        return CSVUtil.csvData("Product");
    }


    @DataProvider
    public Object[][] getProductImagesTestData() {

        return new Object[][]{
                {"macbook", "MacBook Pro",4},
                {"macbook", "MacBook Air",4},
                {"imac", "iMac",3}


        };


    }






    @Test(dataProvider="getProductCSVData")
    public void productImagesTest(String searchKey, String productName, String ExpectedNoOfImages)  {
        searchpage = accountpage.doSearch(searchKey);
        productinfopage = searchpage.selectProduct(productName);
        int imagecount = productinfopage.getProductImagesCount();
        Assert.assertEquals(String.valueOf(imagecount), ExpectedNoOfImages);


    }


    @DataProvider
    public Object[][] getProductTestData() {

        return new Object[][]{
                {"macbook", "MacBook Pro"},
                {"macbook", "MacBook Air"},
                {"imac", "iMac"}


        };


    }


    @Test
    public void productInfoTest() {
        searchpage = accountpage.doSearch("macbook");
        productinfopage = searchpage.selectProduct("MacBook Pro");
        Map<String, String> actualProductDetailsMap = productinfopage.getProductDetailsMap();
        Assert.assertEquals(actualProductDetailsMap.get("Brand"), "Apple");
        Assert.assertEquals(actualProductDetailsMap.get("Product Code"), "Product 18");

    }


}