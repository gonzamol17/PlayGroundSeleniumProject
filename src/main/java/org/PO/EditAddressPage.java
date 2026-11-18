package org.PO;

import Base.BasePage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class EditAddressPage extends BasePage {

    @FindBy(id="input-city")
    WebElement txt_City;
    @FindBy(id="input-company")
    WebElement txt_Company;
    @FindBy(css="input.btn.btn-primary")
    WebElement btn_Continue;
    @FindBy(css="div.alert.alert-success.alert-dismissible")
    WebElement green_UpdateSuccessMsg;





    public EditAddressPage(WebDriver driver){
        super(driver);
    }

    public void modifyTheAddress(String city, String company){
        txt_City.clear();
        txt_City.sendKeys(city);
        txt_Company.clear();
        txt_Company.sendKeys(company);
        btn_Continue.click();
    }

    public String getGreenUpdateSuccessMsg(){
        return green_UpdateSuccessMsg.getText();
    }



}
