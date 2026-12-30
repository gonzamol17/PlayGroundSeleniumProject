package Base;

import org.openqa.selenium.*;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public abstract class BasePage {
    protected WebDriver driver;
    protected WebDriverWait wait;

    // Constructor común para todas las páginas
    public BasePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        PageFactory.initElements(driver, this);
    }

    // 🔹 Esperar a que un elemento sea visible
    protected WebElement waitForVisibility(WebElement element) {
        return wait.until(ExpectedConditions.visibilityOf(element));
    }

    // 🔹 Esperar a que un elemento sea clickeable
    protected WebElement waitForClickable(WebElement element) {
        return wait.until(ExpectedConditions.elementToBeClickable(element));
    }

    // 🔹 Esperar por texto
    protected void waitForText(By locator, String text) {
        wait.until(ExpectedConditions.textToBePresentInElementLocated(locator, text));
    }

    protected void scrollToElement(WebElement element) {
        ((JavascriptExecutor) driver)
                .executeScript("arguments[0].scrollIntoView({behavior:'smooth', block:'center'});", element);
    }

    protected void scrollToElementSpecialCase(WebElement element) {
        ((JavascriptExecutor) driver)
                .executeScript("arguments[0].scrollIntoView({behavior:'instant', block:'center'});", element);
    }

    protected void scrollToElementOnTop(WebElement element) {
        ((JavascriptExecutor) driver)
                .executeScript("arguments[0].scrollIntoView({behavior:'smooth', block:'start'});",
                        element);
    }

    protected boolean isElementVisible(WebElement element) {
        try {
            waitForVisibility(element);
            return element.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    protected boolean isElementCovered(WebElement element) {
        JavascriptExecutor js = (JavascriptExecutor) driver;

        return (Boolean) js.executeScript(
                "var e = arguments[0];" +
                        "var r = e.getBoundingClientRect();" +
                        "return document.elementFromPoint(" +
                        "  r.left + r.width/2, r.top + r.height/2" +
                        ") !== e;",
                element
        );
    }

    // Esperar a que aparezca un texto dentro de un WebElement
    protected void waitForText(WebElement element, String text) {
        wait.until(ExpectedConditions.textToBePresentInElement(element, text));
    }

    protected void waitForOptionInDropdown(String optionText) {
        wait.until(driver -> {
            JavascriptExecutor js = (JavascriptExecutor) driver;
            return (Boolean) js.executeScript(
                    "return Array.from(document.querySelectorAll('#input-zone option'))" +
                            ".some(option => option.textContent.trim() === arguments[0]);",
                    optionText
            );
        });
    }



}
