package org.PO;

import Base.BasePage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class FooterPage extends BasePage {

    @FindBy(css="form[class='pg-newsletter-form'] button[type='submit']")
    WebElement btnSubscribe;
    @FindBy(css="input[type='email']")
    WebElement emailBox;






    public FooterPage(WebDriver driver){
        super(driver);
    }

    public void scrollToSubscribe() {
        scrollToElementSpecialCase(btnSubscribe);
    }

    public void completeEmailToSubscript(String email) {
       emailBox.sendKeys(email);

    }

    public void selectSubscribeBtn() {
        waitForClickable(btnSubscribe);
        btnSubscribe.click();
    }

    public String getNameFromTheButton(){
        return btnSubscribe.getText().trim();
    }


}
