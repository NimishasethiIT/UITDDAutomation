package com.qa.opencart.pages;

import com.qa.opencart.utils.ElementUtil;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import static com.qa.opencart.Constants.AppConstant.*;

public class SearchResultsPage {
    private WebDriver driver;
    private ElementUtil eleutil;

    private final By resultsProduct =By.xpath("//div[@class='product-thumb']");


    public SearchResultsPage(WebDriver driver) {

        this.driver = driver;
        eleutil = new ElementUtil(driver);

    }


public int getResultsProductCount()
{

 int searchCount =   eleutil.waitForAllElementsVisible(resultsProduct,DEFAULT_TIMEOUT).size();
    System.out.println("total number of search results "   +searchCount);
    return searchCount;

}
public ProductInfoPage selectProduct(String productName)
{

    System.out.println("Product name: "+productName);
    eleutil.doclick(By.linkText(productName));
    return new ProductInfoPage(driver);

}




}