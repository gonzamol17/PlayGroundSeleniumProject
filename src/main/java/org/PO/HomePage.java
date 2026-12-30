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
    @FindBy(xpath = "//h3[normalize-space()='Stay in the loop']")
    WebElement footerElement;
    @FindBy(css = "#mz-carousel-218380 > a.carousel-control-next")
    WebElement nextSliderButton;
    @FindBy(css = "[data-target='#mz-carousel-218380']")
    List<WebElement> allSlidersItems;
    @FindBy(xpath = "//div[@class='pg-announce']")
    WebElement titleFromHomePage;





    public HomePage(WebDriver driver){
        super(driver);
    }


    public void scrollToFooter() {
        scrollToElement(footerElement);
    }

    public boolean isFooterVisible() {
        return isElementVisible(footerElement);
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

    public void scrollToHeaderTitle() {
        scrollToElementOnTop(titleFromHomePage);
    }

}


