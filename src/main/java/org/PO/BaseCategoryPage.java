package org.PO;

import Base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.Select;

import java.util.ArrayList;
import java.util.List;

public class BaseCategoryPage extends BasePage {

    @FindBy(css="div[id='content'] h1")
    WebElement categoryTitle;
    @FindBy(id="input-sort")
    WebElement sortDropdown;
    @FindBy(css = "a.text-ellipsis-2")
    List<WebElement> allProductsName;
    @FindBy(xpath="//a[normalize-space()='>']")
    WebElement nextPageButton;




    public BaseCategoryPage(WebDriver driver){
        super(driver);
    }

    public String getCategoryTitle(){
        return waitForVisibility(categoryTitle).getText();
    }

    public void sortBy(String value) {
        Select select = new Select(sortDropdown);
        select.selectByVisibleText(value);
    }

   /* public List<String>  getAllProductsName() {
        List<String> titlesFromEachProducts = new ArrayList<>();
        for (WebElement item : allProductsName) {

            String productName = item.getText().trim();

            titlesFromEachProducts.add(productName);
        }
        return titlesFromEachProducts;
    }*/

    public boolean hasNextPage() {

        return !driver.findElements(By.xpath("//a[normalize-space()='>']")).isEmpty();
    }

    public void goToNextPage() {

        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView({behavior: 'instant', block: 'center'});",
                nextPageButton
        );

        waitForClickable(nextPageButton).click();
    }

    public List<String> getAllProductsName() {
        List<String> titlesFromEachProducts = new ArrayList<>();
        boolean hasNextPage = true;
        while (hasNextPage) {
            for (WebElement item : allProductsName) {
                titlesFromEachProducts.add(item.getText().trim());
            }
            if (hasNextPage()) {
                goToNextPage();
                //waitForPageToLoad(); // importante para evitar stale
            } else {
                hasNextPage = false;
            }
        }

        return titlesFromEachProducts;
    }


}
