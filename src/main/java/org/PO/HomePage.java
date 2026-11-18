package org.PO;

import Base.BasePage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import java.util.List;

public class HomePage extends BasePage {

    @FindBy(css = "#cookie_action_close_header")
    WebElement modalCookies;
    @FindBy(xpath = "//a[contains(text(),'Sliders')]")
    WebElement btn_Sliders;
    @FindBy(xpath = "//p[normalize-space()='© LambdaTest - Powered by OpenCart']")
    WebElement footerElement;
    @FindBy(css = "i.fas.fa-chevron-up")
    WebElement chevronUpToTop;
    @FindBy(css = "#mz-carousel-218380 > a.carousel-control-next")
    WebElement nextSliderButton;
    @FindBy(css = "[data-target='#mz-carousel-218380']")
    List<WebElement> allSlidersItems;





    public HomePage(WebDriver driver){
        super(driver);
    }


    public void selectHover(){
        //btn_Hover.click();
    }

    public void selectAds(){
       // waitForClickable(btn_Ads).click();

    }

    public void selectGestures(){
       //waitForClickable(btn_Gestures).click();

    }

    public void scrollToFooter() {
        scrollToElement(footerElement);
    }

    public boolean isFooterVisible() {
        return isElementVisible(footerElement);
    }

    public void clickOverChevronUpToTop(){
        chevronUpToTop.click();
    }

    public void moveToTheNextSlider(){
        nextSliderButton.click();
    }

    public boolean isSliderActive(int index) {
        return allSlidersItems.get(index).getAttribute("class").contains("active");
    }

    public int getSliderCount() {
        return allSlidersItems.size();
    }

}


