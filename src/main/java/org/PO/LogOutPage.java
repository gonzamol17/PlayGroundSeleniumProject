package org.PO;

import Base.BasePage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LogOutPage extends BasePage {

    @FindBy(css="h1.page-title.my-3")
    WebElement titleLogOut;


    public LogOutPage(WebDriver driver){
        super(driver);
    }

    public String getTitleLogOut(){
        return titleLogOut.getText();
    }
}
