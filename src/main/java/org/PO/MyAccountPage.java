package org.PO;

import Base.BasePage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import java.util.ArrayList;
import java.util.List;

public class MyAccountPage extends BasePage {

    @FindBy(xpath="//h2[contains(text(),'My Account')]")
    WebElement myAccountTitle;
    @FindBy(css = "a.d-inline-flex")
    List<WebElement> allItemsFromMyAccount;
    @FindBy(xpath="//a[normalize-space()='Register for an affiliate account']")
    WebElement affiliateAccountLink;
    @FindBy(xpath="//a[normalize-space()='Edit your affiliate information']")
    WebElement editAffiliateAccountLink;
    @FindBy(xpath="//a[normalize-space()='Modify your address book entries']")
    WebElement modifyYourAddressBooksOption;








    public MyAccountPage(WebDriver driver){
        super(driver);
    }

    public String getMyAccountTitle(){
        return myAccountTitle.getText();
    }

    public List<String> getAllItemsFromMyAccount() {
        List<String> itemsFromMyAccount = new ArrayList<>();
        for (WebElement item : allItemsFromMyAccount) {
            String text = item.getText().trim();
            itemsFromMyAccount.add(text);
        }
        return itemsFromMyAccount;
    }

    public AffiliateAccountPage selectAffiliateAccountLink() {
        affiliateAccountLink.click();
        return new AffiliateAccountPage(driver);
    }

    public void selectEditAffiliateAccountLink() {
        editAffiliateAccountLink.click();

    }

    public AddressBookEntriesPage selectModifyYourAddressBooksOption() {
        waitForClickable(modifyYourAddressBooksOption).click();
        return new AddressBookEntriesPage(driver);

    }


}
