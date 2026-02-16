package com.qa.opencart.tests;

import com.qa.opencart.base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.util.List;

import static com.qa.opencart.Constants.AppConstant.*;

public class AccountPageTests  extends BaseTest {

@BeforeClass
public void accPageSetUp()
{

accountpage= loginpage.doLogin(prop.getProperty("username"), prop.getProperty("password") );

}

@Test
public void accPageTitletest()
{
    Assert.assertEquals(accountpage.getAccPageTitle(), HOME_PAGE_TITLE);


}


public void accPageURLtest()
{
    Assert.assertEquals(accountpage.getAccPageURL(),LOGIN_PAGE_TITLE);

}


public void accPageHeadersTest()
{
    List<String> accHeaderList= accountpage.getAccPageHeaders();
    Assert.assertEquals(accHeaderList, EXPECTED_ACCOUNT_PAGE_HEADER);



}
















}