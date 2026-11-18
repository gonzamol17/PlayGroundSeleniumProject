package org.PO;

import Base.BasePage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import java.util.List;

public class AffiliateAccountPage extends BasePage {

    @FindBy(css="input[value='Continue']")
    WebElement continueBtn;
    @FindBy(css=".alert.alert-danger.alert-dismissible")
    WebElement redWarningWithoutAboutUs;
    @FindBy(css="div.text-danger")
    WebElement redWarningChequePayee;
    @FindBy(css="input[type='checkbox']")
    WebElement aboutUsCheckbox;
    @FindBy(id="input-cheque")
    WebElement chequeBox;
    @FindBy(css=".alert-success")
    WebElement greenWarningUpdateSuccess;







    public AffiliateAccountPage(WebDriver driver){
        super(driver);
    }

    public void selectContinueBtn(){
        continueBtn.click();

    }

    public String getRedWarningWithoutAboutUs(){
        return redWarningWithoutAboutUs.getText();
    }

    public String getRedWarningChequePayee(){
        return redWarningChequePayee.getText();
    }

    public boolean isRedWarningWithoutAboutUsDisplayed(){
        try {
            return redWarningWithoutAboutUs.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public void selectTheAboutUsCheckbox(){
        aboutUsCheckbox.click();
    }

    public void typeChequeNumber(String chequeNumber){
        chequeBox.clear();
        chequeBox.sendKeys(chequeNumber);
    }

    public String getGreenWarningUpdateSuccess(){
        return greenWarningUpdateSuccess.getText();
    }

}
