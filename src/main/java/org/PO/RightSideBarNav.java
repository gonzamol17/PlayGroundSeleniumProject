package org.PO;

import Base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.util.ArrayList;
import java.util.List;

public class RightSideBarNav extends BasePage {
    @FindBy(xpath="//a[contains(text(),'Logout')]")
    WebElement logoutItem;
    @FindBy(css = "div.list-group.mb-3>a")
    List<WebElement> allItemsFromRightSideBar;



    public RightSideBarNav(WebDriver driver){
        super(driver);
    }

    public void doLogout(){
        logoutItem.click();
    }

    public List<String> getAllItemsFromRightSideBar() {
        List<String> itemsFromRightSideBar = new ArrayList<>();
        for (WebElement item : allItemsFromRightSideBar) {
            String text = item.getText().trim();
            itemsFromRightSideBar.add(text);
        }
        return itemsFromRightSideBar;
    }

    public void selectAndGetItemMarked(String itemName){
        By itemLocator = By.xpath("//div[contains(@class,'list-group')]//a[normalize-space()='" + itemName + "']");
        driver.findElement(itemLocator).click();
        wait.until(ExpectedConditions.attributeContains(itemLocator, "class", "active"));
    }

    public String getBackgroundColorOfItem(String itemName) {
        By itemLocator = By.xpath("//div[contains(@class,'list-group')]//a[normalize-space()='" + itemName + "']");
        return driver.findElement(itemLocator)
                .getCssValue("background-color");
    }




}
