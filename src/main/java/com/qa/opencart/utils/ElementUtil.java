package com.qa.opencart.utils;

import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;


public class ElementUtil {


    private WebDriver driver;
    private Actions act;

    //we should create constructor  as non static methods we have to create object and constructor will called
    public ElementUtil(WebDriver driver) {

        this.driver = driver;
        act = new Actions(driver);

    }

    public By getBy(String locatorType, String locatorValue) {

        By locator = null;

        switch (locatorType.toUpperCase()) {
            case "ID":
                locator = By.id(locatorValue);
                break;
            case "NAME":
                locator = By.name(locatorValue);
                break;
            case "CLASS":
                locator = By.className(locatorValue);
                break;
            case "XPATH":
                locator = By.xpath(locatorValue);
                break;
            case "CSS":
                locator = By.cssSelector(locatorValue);
                break;
            case "LINKTEXT":
                locator = By.linkText(locatorValue);
                break;
            case "PARTIALLINKTEXT":
                locator = By.partialLinkText(locatorValue);
                break;
            case "TAGNAME":
                locator = By.tagName(locatorValue);
                break;

            default:
                System.out.println("plz pass the right locator type: " + locatorType);
                break;
        }

        return locator;

    }

    public WebElement getElement(By locator) {

        return driver.findElement(locator);
    }


    public WebElement getElement(String locatorType, String locatorValue) {
        return driver.findElement(getBy(locatorType, locatorValue));
    }




    public void DoSendKeys(By locator, String value) {
        nullcheck(value);
        getElement(locator).clear();
        getElement(locator).sendKeys(value);
    }

    public String waitForURLContains(String fractionURL, int timeOut) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeOut));
        try {
            wait.until(ExpectedConditions.urlContains(fractionURL));
            return driver.getCurrentUrl();

        } catch (TimeoutException e) {
            return null;
        }

    }




    private void nullcheck(CharSequence... value) {
        if (value == null) {

            throw new RuntimeException("value can not be null");
        }


    }



    public void doSendKeys(By locator, String value) {
        nullcheck(value);
        getElement(locator).clear();
        getElement(locator).sendKeys(value);
    }

    public void doSendKeys(String locatorType, String locatorValue, String value) {
        nullcheck(value);
        getElement(locatorType, locatorValue).sendKeys(value);
    }

    public void doSendKeys(By locator, CharSequence... value) {
        nullcheck(value);
        getElement(locator).sendKeys(value);
    }

    public void doSendKeys(String locatorType, String locatorValue, CharSequence... value) {
        nullcheck(value);
        getElement(locatorType, locatorValue).sendKeys(value);
    }

    public void doclick(By locator) {

        getElement(locator).click();

    }


    public String doElementGetText(By locator) {

        String GetElementText = getElement(locator).getText();
        System.out.println("elementtext" + GetElementText);
        return GetElementText;

    }


    public String GetElementDomAttributeValue(By locator, String attributevalue) {
        nullcheck(attributevalue);
        return getElement(locator).getDomAttribute(attributevalue);
    }


    public String GetElementDomproperttValue(By locator, String propName) {
        nullcheck(propName);
        return getElement(locator).getDomAttribute(propName);
    }

    public boolean isElementDisplayed(By locator) {

        try {

            return getElement(locator).isDisplayed();
        } catch (NoSuchElementException e) {
            System.out.println("element not present on the page using" + locator);
            return false;
        }
    }


//********************findelementutil*******************************

    public List<WebElement> getElements(By locator) {

        return driver.findElements(locator);
    }


    public int getElementsCount(By locator) {

        int elecount = getElements(locator).size();
        System.out.println("Element count" + elecount);
        return elecount;


    }


    public List<String> getElementTextList(By locator) {
        List<WebElement> eleList = getElements(locator);
        List<String> eleListText = new ArrayList<String>();
        for (WebElement e : eleList) {
            String text = e.getText();
            System.out.println(text);
            if (text.length() != 0) {
                System.out.println(text);
                eleListText.add(text);
            }
        }

        return eleListText;
    }
    //********************drop down*******************************


    public boolean doselectdropdownByindex(int index, By locator) {

        Select select = new Select(getElement(locator));
        try {

            select.selectByIndex(index);
            return true;

        } catch (NoSuchElementException e) {
            System.out.println(index + "is not present");
            return false;
        }

    }

    public boolean doselectdropdownByvalue(String value, By locator) {
        Select select = new Select(getElement(locator));
        try {
            select.selectByValue(value);
            return true;

        } catch (NoSuchElementException e) {

            System.out.println(value + "is not present");
            return false;
        }


    }


    public boolean selectdropdowbvalue(By locator, String value) {
        // WebElement countryele = driver.findElement(locator);
        Select select = new Select(getElement(locator));
        List<WebElement> optionslist = select.getOptions();
        System.out.println(optionslist.size());
        boolean flag = false;
        for (WebElement e : optionslist) {

            String text = e.getText();
            System.out.println(text);
            if (text.equals(value)) {

                e.click();
                flag = true;
                break;


            }


        }
        if (flag) {

            System.out.println("value has been selected");
            return true;
        } else {

            System.out.println("drop down value not selected");
            return false;
        }


    }


    public List<String> getdropdownvalueList(By locator) {

        Select select = new Select(getElement(locator));
        List<WebElement> optionlist = select.getOptions();
        System.out.println(optionlist);
        List<String> Monthlist = new ArrayList<>();

        for (WebElement e : optionlist) {
            String text = e.getText();
            Monthlist.add(text.trim());

        }

        return Monthlist;
    }


    public boolean getdropdownvalueList(By locator, List<String> expectedMonthlist) {

        Select select = new Select(getElement(locator));
        List<WebElement> optionlist = select.getOptions();
        System.out.println(optionlist.size());
        List<String> Monthlist = new ArrayList<>();

        for (WebElement e : optionlist) {
            String text = e.getText();
            Monthlist.add(text.trim());

        }
        if (optionlist.containsAll(expectedMonthlist)) {

            System.out.println("PASSED");
            return true;
        } else {

            return false;
        }


    }


    public void SelectChoices(By choice, By choiceslist, String... choicevalue) throws InterruptedException {

        doclick(choice);
        Thread.sleep(2000);
        List<WebElement> Choices = getElements(choiceslist);
        System.out.println(Choices.size());
        if (choicevalue[0].equalsIgnoreCase("all")) {

            for (WebElement e : Choices) {

                e.click();
            }


        }
        for (WebElement e : Choices) {

            String text = e.getText();
            System.out.println(text);


            for (String value : choicevalue) {
                if (text.trim().equalsIgnoreCase(value)) {
                    e.click();
                    break;

                }


            }


        }


    }
//**********************Action util ******************************

    public void handleParentsubmenu(By parentmenu, By submenu) throws InterruptedException {

        doMoveToElement(parentmenu);
        doclick(submenu);

    }

    public void doMoveToElement(By locator) throws InterruptedException {
        Actions act = new Actions(driver);
        act.moveToElement(getElement(locator)).build().perform();
        Thread.sleep(3000);

    }

    public void handle4levelsubmenu(By level1, By level2, By level3, By level4) throws InterruptedException {


        doclick(level1);
        Thread.sleep(3000);
        doMoveToElement(level2);
        Thread.sleep(3000);
        doMoveToElement(level3);
        doclick(level4);

    }


    public void doActionsclick(By locator) {

        Actions ac = new Actions(driver);
        ac.click(getElement(locator)).perform();


    }

    public void doActionssendkeys(By locator, String value) {
getElement(locator).clear();
        Actions ac = new Actions(driver);
        ac.sendKeys(getElement(locator), value).build().perform();


    }

    /// ///***********wait****************

    public WebElement waitforElementPresence(By locator, int timeout) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(3));

        return wait.until(ExpectedConditions.presenceOfElementLocated(locator));

    }
    public WebElement waitForElementVisible(By locator, int timeOut) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeOut));
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    public void clickwithWait(By locator, int timeout) {
        waitforElementPresence(locator, timeout).click();

    }

    public List<WebElement> waitForAllElementsPresence(By locator, int timeOut) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeOut));
        try {
            return wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(locator));
        } catch (TimeoutException e) {

            return Collections.EMPTY_LIST;
        }
    }

    public List<WebElement> waitForAllElementsVisible(By locator, int timeOut) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeOut));
        try {
            return wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(locator));
        } catch(TimeoutException e){

            return Collections.EMPTY_LIST;
        }
    }



    public void SendkeyswithWait(By locator, int timeout, CharSequence... value) {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(3));
        waitforElementPresence(locator, timeout).sendKeys(value);

    }

    public WebElement PresenceofElement(By locator, int timeout) {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeout));
        return wait.until(ExpectedConditions.presenceOfElementLocated(locator));


    }

    public WebElement visibilityOfElement(By locator, int timeout) {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeout));
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));

    }
//**************wait for alertts************************************************************************

    public Alert waitForAlert(int timeout) {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeout));
        return wait.until(ExpectedConditions.alertIsPresent());


    }


    public void acceptAlert(int timeout) {

        waitForAlert(timeout).accept();
    }


    public void dismissAlert(int timeout) {

        waitForAlert(timeout).dismiss();


    }


    public String waitforTitleContains(String Title, int timeout) {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeout));
        try {
            wait.until(ExpectedConditions.titleContains(Title));
            return driver.getTitle();
        } catch (TimeoutException e) {

            return null;

        }

    }

    public String waitforTitle(String Title, int timeout) {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeout));
        try {
            wait.until(ExpectedConditions.titleIs(Title));
            return driver.getTitle();
        } catch (TimeoutException e) {

            return null;

        }

    }


    public String waitforURLcontains(String fractionURL, int timeout) {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeout));
        try {
            wait.until(ExpectedConditions.urlContains(fractionURL));
            return driver.getTitle();
        } catch (TimeoutException e) {

            return null;

        }

    }


    public String waitforURL(String URL, int timeout) {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeout));
        try {
            wait.until(ExpectedConditions.urlToBe(URL));
            return driver.getTitle();
        } catch (TimeoutException e) {

            return null;

        }

    }

    public boolean waitforWindow(int expectednumberofwindows, int timeout) {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeout));
        try {
            return wait.until(ExpectedConditions.numberOfWindowsToBe(expectednumberofwindows));

        } catch (TimeoutException e) {
            System.out.println("expected number ofwindows are not correc");
            return false;

        }

    }


}