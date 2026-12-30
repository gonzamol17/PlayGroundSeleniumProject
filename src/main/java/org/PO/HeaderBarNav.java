package org.PO;

import Base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;

import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;

public class HeaderBarNav extends BasePage {

    @FindBy(css="summary.wp-block-coblocks-accordion-item__title")
    WebElement iconAccordion;
    @FindBy(xpath="//p[normalize-space()='This is an accordion item.']")
    WebElement textFromAccordion;
    @FindBy(css = "div[class='pg-nav-account pg-dd'] a[class='pg-nav-link']")
    WebElement btn_MyAccount;
    @FindBy(xpath = "//span[contains(text(),'Login')]")
    WebElement loginOption;
    @FindBy(xpath = "//span[contains(text(),'Register')]")
    WebElement registerOption;
    @FindBy(css = ".pg-nav-link")
    List<WebElement> allItemsFromHeader;
    @FindBy(xpath="(//button[@type='button'][normalize-space()='All Categories'])[1]")
    WebElement allCategoriesDropdown;
    @FindBy(css = "div[class='pg-nav-shop-panel']>a")
    List<WebElement> allItemsFromCategoriesDropdown;
    @FindBy(css=".pg-nav-shop-btn")
    WebElement shopByCategoryOption;

    @FindBy(css="input[placeholder='Search For Products']")
    WebElement searchBox;
    @FindBy(css="div[id='product-list']>div")
    List<WebElement>  listedProductsSearched;
    @FindBy(xpath="//button[@type='submit']")
    WebElement searchBtn;
    @FindBy(css="a.text-ellipsis-2")
    List<WebElement>  resultsItemsSearched;
    @FindBy(css="img[alt='LambdaTest Playground']")
    WebElement iconLambdaTest;





    public HeaderBarNav(WebDriver driver){
        super(driver);
    }

    public LoginPage selectOptionFromMyAccount(String nameOption){
        WebElement myAccount = waitForVisibility(btn_MyAccount);
        Actions actions = new Actions(driver);
        actions.moveToElement(btn_MyAccount).perform();
        By option = By.xpath("//a[contains(text(),'" + nameOption + "')]");
        waitForClickable(driver.findElement(option)).click();
        return new LoginPage(driver);
    }

    public String getTextFromAccordionComponent(){
        return waitForVisibility(textFromAccordion).getText();
    }

    public List<String> getAllItemsFromHeader() {
        List<String> titlesFromHeader = new ArrayList<>();
        for (WebElement item : allItemsFromHeader) {
            String text = item.getText().trim().replace("\n", " ");
            titlesFromHeader.add(text);
        }
        return titlesFromHeader;
    }

    public boolean isIconLambdaTestVisible() {
        return isElementVisible(iconLambdaTest);
    }

    public void selectAllCategoriesDropdown() {
        allCategoriesDropdown.click();
    }

    public List<String> getAllItemsFromShopByCategoriesDropdown() {
        List<String> itemsFromAllCategories = new ArrayList<>();
        for (WebElement item : allItemsFromCategoriesDropdown) {
            String text = item.getText().trim();
            itemsFromAllCategories.add(text);
        }
        return itemsFromAllCategories;
    }

    public void selectShopByCategoryOption() {
        //waitForClickable(shopByCategoryOption).click();
        Actions actions = new Actions(driver);
        actions.moveToElement(shopByCategoryOption).perform();
    }

    public List<String> getAllItemsFromShopByCategory() {
        // Espera explícita sobre la lista ya definida con @FindBy
        wait.until(ExpectedConditions.visibilityOfAllElements(allItemsFromCategoriesDropdown));
        List<String> copyOfItemsFromShopByCategory = new ArrayList<>();
        for (WebElement item : allItemsFromCategoriesDropdown) {
            String text = item.getText();
            if (!text.isEmpty()) {
                copyOfItemsFromShopByCategory.add(text);
            }
        }
        return copyOfItemsFromShopByCategory;
    }

    public boolean checkAndReturnTwoProductosFromShopByCategory(String firstItem, String secondItem) {
        boolean foundFirst = false;
        boolean foundSecond = false;
        wait.until(ExpectedConditions.visibilityOfAllElements(allItemsFromCategoriesDropdown));
        for (WebElement item : allItemsFromCategoriesDropdown) {
            String text = item.getText();
            if (text.equalsIgnoreCase(firstItem)) {
                foundFirst = true;
            }

            if (text.equalsIgnoreCase(secondItem)) {
                foundSecond = true;
            }

            // corto antes si ya encontré ambos
            if (foundFirst && foundSecond) {
                return true;
            }
        }
        return false;
    }



    public void searchAParticularProduct(String searchText) {
        searchBox.sendKeys(searchText);

    }

    public void searchANonExistProduct(String searchText) {
        searchBox.sendKeys(searchText);

    }

    public int getAllItemsListedFromSearchBox() {
       return listedProductsSearched.size();

    }

    public void selectTheSearchBtn(){
        searchBtn.click();
    }


    public boolean allResultsContainSearchWord(String searchWord) {
        wait.until(ExpectedConditions.visibilityOfAllElements(resultsItemsSearched));
        for (WebElement item : resultsItemsSearched) {
            if (!item.getText().toLowerCase().contains(searchWord.toLowerCase())) {
                return false;
            }
        }
        return true;
    }

    public void selectTheLambdaTestIcon(){
        waitForClickable(iconLambdaTest).click();
    }

    public boolean verifyIfOneCategoryIsPresentFromShopByCategory(String category) {
        // Espera explícita sobre la lista ya definida con @FindBy
        wait.until(ExpectedConditions.visibilityOf(shopByCategoryOption));
        for (WebElement item : allItemsFromCategoriesDropdown) {
            String text = item.getText().trim();
            if (item.isDisplayed() && text.equalsIgnoreCase(category.trim())) {
                waitForClickable(item).click();
                return true;
            }
        }
        return false;
    }



}
