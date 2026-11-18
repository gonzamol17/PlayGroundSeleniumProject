package org.PO;

import Base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.util.List;
import java.util.Objects;

public class AddressBookEntriesPage extends BasePage {

    @FindBy(xpath="a[aria-label='Edit']")
    WebElement btn_Edit;
    @FindBy(xpath="//a[normalize-space()='New Address']")
    WebElement btn_NewAddress;
    @FindBy(xpath="//tbody/tr[2]/td[3]/a[@aria-label='Delete']")
    WebElement btn_RemoveSecondItem;
    @FindBy(css = "tbody tr")
    List<WebElement> addressRows;
    @FindBy(css=".alert.alert-success.alert-dismissible")
    WebElement bannerRedAndGreenInformed;



    public AddressBookEntriesPage(WebDriver driver){
        super(driver);
    }

    public EditAddressPage selectEditButton(){
        btn_Edit.click();
        return new EditAddressPage(driver);
    }

    public AddNewAddressPage selectNewAddressButton(){
        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView({block: 'center', inline: 'nearest', behavior: 'instant'});",
                btn_NewAddress
        );
        waitForClickable(btn_NewAddress).click();
        return new AddNewAddressPage(driver);
    }

    public void deleteSecondAddress() {
        waitForClickable(btn_RemoveSecondItem).click();
    }

    public boolean verifyTwoAddresses() {
        return addressRows.size() == 2;
    }

    public String getBannerTitle(String expectedMessage) {
        wait.until(ExpectedConditions.textToBePresentInElement(
                bannerRedAndGreenInformed, expectedMessage));
        return bannerRedAndGreenInformed.getText();
    }

    public void deleteAllAddressesExceptFirst() {
        By deleteButtonsLocator = By.cssSelector("tbody a.btn.btn-danger");
        while (driver.findElements(deleteButtonsLocator).size() > 1) {
            List<WebElement> deleteButtons =
                    driver.findElements(deleteButtonsLocator);
            int previousCount = deleteButtons.size();

            // Seleccionamos siempre el segundo botón Eliminar
            WebElement secondDeleteButton = deleteButtons.get(1);

            scrollToElement(secondDeleteButton);
            waitForClickable(secondDeleteButton).click();

            // Esperamos a que se elimine el registro
            wait.until(driver ->
                    driver.findElements(deleteButtonsLocator).size() < previousCount
            );
        }
    }


    public boolean verifyAtLeastOneAddress() {
        return !addressRows.isEmpty();
    }

    public int getAddressCount() {
        return addressRows.size();
    }

    public void deleteAllAddresses() {
        By deleteButtonsLocator = By.cssSelector("tbody a.btn.btn-danger");
        while (driver.findElements(deleteButtonsLocator).size() > 1) {
            List<WebElement> deleteButtons =
                    driver.findElements(deleteButtonsLocator);
            int previousCount = deleteButtons.size();
            WebElement firstDeleteButton = deleteButtons.get(0);
            scrollToElement(firstDeleteButton);
            waitForClickable(firstDeleteButton).click();
            wait.until(driver ->
                    driver.findElements(deleteButtonsLocator).size() < previousCount
            );
        }

        // Intentamos eliminar la última dirección
        WebElement lastDeleteButton =
                driver.findElement(deleteButtonsLocator);

        scrollToElement(lastDeleteButton);
        waitForClickable(lastDeleteButton).click();
    }



}
