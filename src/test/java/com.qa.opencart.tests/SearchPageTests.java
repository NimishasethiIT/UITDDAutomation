package com.qa.opencart.tests;

import com.qa.opencart.base.BaseTest;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class SearchPageTests extends BaseTest {


    @BeforeClass
    public void SearchSetUp()
    {
accountpage=loginpage.doLogin(prop.getProperty("username"),prop.getProperty("password"));


    }
@Test
    public void searchTest()
{

    searchpage = accountpage.doSearch("airtel");
    int actResultsCount= searchpage.getResultsProductCount();
    Assert.assertEquals(actResultsCount,0);

}










}