package com.qa.opencart.tests;

import com.qa.opencart.base.BaseTest;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class RegisterPageTests extends BaseTest {


    private static final Logger log = LoggerFactory.getLogger(RegisterPageTests.class);

    @BeforeClass
    public void registerpageSetup() {

        registerpage = loginpage.navigateToRegisterPage();

    }

    @DataProvider
    public Object[][] getUserRegTestData() {
return new Object[][]
        {
            { "Yuvaan", "Sethi", "784", "Nimisha", "yes"},
            {"Yuvaan12", "Sethis", "78344", "Nimisha", "yes"},


    };


}

    @Test(dataProvider = "getUserRegTestData")
    public void clickonregisterLink(String firstName, String lastName, String Telephone,String Pasword, String Subscribe)

    {

        registerpage.userRegisteration("Yuvaan","Sethi","784","Nimisha","yes");


    }












}