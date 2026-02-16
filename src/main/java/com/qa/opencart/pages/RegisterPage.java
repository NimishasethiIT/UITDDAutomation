package com.qa.opencart.pages;

import com.qa.opencart.utils.ElementUtil;
import com.qa.opencart.utils.StringUtil;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import static com.qa.opencart.Constants.AppConstant.*;

public class RegisterPage {

    private WebDriver driver;
    private ElementUtil eleUtil;


    private By FirstName = By.id("input-firstname");
    private By LastName = By.id("input-lastname");
    private By Email = By.id("input-email");
    private By Telephone = By.id("input-telephone");
    private By Password = By.id("input-password");
    private By ConfirmPassword = By.id("input-confirm");
    private By SubscribeYes = By.xpath("(//label[@class='radio-inline'])[1]//input[@type='radio']");
    private By SubscribeNo = By.xpath("(//label[@class='radio-inline'])[2]//input[@type='radio']");
private By AgreeCheckBox= By.xpath("//input[@type='checkbox']");
private By Continue= By.xpath("//input[@value='Continue']");
private By Successmessage= By.cssSelector("div#content h1");
private By LogoutLink = By.linkText("Logout");
    private By RegisterLink = By.linkText("Register");
private By alertmsg= By.xpath("//div[@class='alert alert-danger alert-dismissible']");
    public RegisterPage(WebDriver driver) {
        this.driver = driver;
        eleUtil = new ElementUtil(driver);


    }

    public boolean userRegisteration(String firstName, String lastname,  String Telephone, String Password,String Subscribe)
    {

        eleUtil.waitForAllElementsVisible(FirstName,DEFAULT_TIMEOUT);
        eleUtil.doSendKeys(FirstName,firstName);
        eleUtil.doSendKeys(LastName,lastname);
        eleUtil.doSendKeys(this.Telephone,Telephone);
        eleUtil.doSendKeys(Email, StringUtil.getRandomEmailID());
        eleUtil.doSendKeys(this.Password,Password);
        eleUtil.doSendKeys(ConfirmPassword,Password);


        if(Subscribe.equalsIgnoreCase("yes")) {


            eleUtil.doclick(SubscribeYes);
        }
        else {

            eleUtil.doclick(SubscribeNo);

        }

eleUtil.doclick(AgreeCheckBox);
        eleUtil.doclick(Continue);
   if( eleUtil.doElementGetText(Successmessage).contains(REGISTERATION_SUCCESS_MESSAGE))
   {
       eleUtil.doclick(LogoutLink);
       eleUtil.doclick(RegisterLink);
return true;

   } else {
      String msg=  eleUtil.doElementGetText(alertmsg);
       System.out.println(msg);
       return false;


   }


    }




}