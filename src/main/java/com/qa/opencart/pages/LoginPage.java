package com.qa.opencart.pages;

import com.qa.opencart.Constants.AppConstant;
import com.qa.opencart.utils.ElementUtil;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import static com.qa.opencart.Constants.AppConstant.*;

public class LoginPage {

    private WebDriver driver;
    private ElementUtil eleutil;


    //private by locators
    private final By email = By.id("input-email");
    private final By password = By.id("input-password");
    private final By loginbtn = By.xpath("//input[@type='submit']");
    private final By ForgotPwdLink = By.linkText("Forgotten Password");
    private final By Register = By.linkText("Register");

    public LoginPage(WebDriver driver) {

        this.driver = driver;
        eleutil= new ElementUtil(driver);
    }

    public String getLoginPageTitle() {
      String Title=  eleutil.waitforTitleContains(LOGIN_PAGE_TITLE,DEFAULT_TIMEOUT);
        System.out.println("Login Page Title:" + Title);
        return Title;


    }

    public String getLoginPageURL() {
       String PageURL= eleutil.waitForURLContains(LOGIN_PAGE_FRACTION_URL,DEFAULT_TIMEOUT);
        //String PageURL = driver.getCurrentUrl();
        System.out.println("Login Page URL:" + PageURL);
        return PageURL;



    }

    public boolean isForgotPwdLinkExist() {
        //return driver.findElement(ForgotPwdLink).isDisplayed();
      return  eleutil.isElementDisplayed(ForgotPwdLink);

    }



    public AccountPage doLogin(String Username, String Password)
    {
        System.out.println("username credentials:"+ Username + " : " + Password);
        eleutil.waitforElementPresence(email, DEFAULT_TIMEOUT).sendKeys(Username);

        eleutil.doActionssendkeys(password,Password);

       eleutil.doclick(loginbtn);
     // String Title= eleutil.waitforTitle(HOME_PAGE_TITLE,DEFAULT_TIMEOUT);
     //   System.out.println("The Title of the Page is: " +Title);
        return new AccountPage(driver);



    }


    public RegisterPage navigateToRegisterPage()

    {
eleutil.clickwithWait(Register,DEFAULT_TIMEOUT);
return new RegisterPage(driver);


    }




}