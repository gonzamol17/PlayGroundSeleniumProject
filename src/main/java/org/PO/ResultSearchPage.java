package org.PO;

import Base.BasePage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class ResultSearchPage extends BasePage {

    @FindBy(css="div[id='content'] p")
    WebElement msgResult;


    public ResultSearchPage(WebDriver driver){
        super(driver);
    }

    public String getResultSearch(){
        return msgResult.getText();
    }


}
