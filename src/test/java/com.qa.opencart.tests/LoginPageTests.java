package com.qa.opencart.tests;

import com.qa.opencart.Constants.AppConstant;
import com.qa.opencart.base.BaseTest;
import com.qa.opencart.factory.DriverFactory;
import com.qa.opencart.pages.LoginPage;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import static com.qa.opencart.Constants.AppConstant.*;

public class LoginPageTests extends BaseTest {


    @Test
    public void loginPageTitleTest() {
        String acttitle = loginpage.getLoginPageTitle();
        Assert.assertEquals(acttitle, LOGIN_PAGE_TITLE);

    }


    @Test
    public void loginPageURLTest() {
        String actURL = loginpage.getLoginPageURL();
        Assert.assertTrue(actURL.contains(LOGIN_PAGE_FRACTION_URL));

    }


    @Test
    public void forgtPWDLinkExists() {
        boolean flag = loginpage.isForgotPwdLinkExist();
        Assert.assertTrue(flag, " forgot password link is not present ");
        System.out.println("forgot password link is present");

    }

    @Test(priority = Short.MAX_VALUE)
    public void logintest() {


        accountpage = loginpage.doLogin(prop.getProperty("username"), prop.getProperty("password"));

        Assert.assertEquals(accountpage.getAccPageTitle(),HOME_PAGE_TITLE);


    }




}