package org.PO;

import Base.BasePage;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.Select;

import java.util.List;

public class AddNewAddressPage extends BasePage {

    @FindBy(id="input-firstname")
    WebElement fname_Text;
    @FindBy(id="input-lastname")
    WebElement lname_Text;
    @FindBy(id="input-company")
    WebElement company_Text;
    @FindBy(id="input-address-1")
    WebElement address1_Text;
    @FindBy(id="input-address-2")
    WebElement address2_Text;
    @FindBy(id="input-city")
    WebElement city_Text;
    @FindBy(id="input-postcode")
    WebElement pCode_Text;
    @FindBy(id="input-country")
    WebElement country_Dropdown;
    @FindBy(id="input-zone")
    WebElement state_Dropdown;
    @FindBy(xpath="//button[normalize-space()='Continue']")
    WebElement btnContinue;






    public AddNewAddressPage(WebDriver driver){
        super(driver);
    }

    public void addNewAddress(String fname, String lname, String company, String address1, String address2, String city, String codePost, String country, String state){
        waitForVisibility(fname_Text).sendKeys(fname);
        waitForVisibility(lname_Text).sendKeys(lname);
        waitForVisibility(company_Text).sendKeys(company);
        waitForVisibility(address1_Text).sendKeys(address1);
        waitForVisibility(address2_Text).sendKeys(address2);
        waitForVisibility(city_Text).sendKeys(city);
        waitForVisibility(pCode_Text).sendKeys(codePost);

        // Seleccionar país
        Select selectCountry = new Select(country_Dropdown);
        selectCountry.selectByVisibleText(country);

        // Esperar a que se carguen los estados del país seleccionado
        waitForOptionInDropdown(state);
        Select selectState = new Select(state_Dropdown);
        selectState.selectByVisibleText(state);

    }

    public void selectContinueBtn(){
        btnContinue.click();
    }


}
