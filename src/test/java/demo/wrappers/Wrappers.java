
package demo.wrappers;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Wrappers {

    private WebDriver driver;
    private WebDriverWait wait;

    public Wrappers(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    // Open a webpage
    public void navigateTo(String url) {
        driver.get(url);
    }

    // Click an element
    public void click(By locator) {
        wait.until(ExpectedConditions.elementToBeClickable(locator)).click();
    }

    // Enter text
    public void enterText(By locator, String text) {
        WebElement element = wait.until(
            ExpectedConditions.visibilityOfElementLocated(locator)
        );
        element.clear();
        element.sendKeys(text);
    }

    // Get text from an element
    public String getText(By locator) {
        return wait.until(
            ExpectedConditions.visibilityOfElementLocated(locator)
        ).getText();
    }

    // Find one element
    public WebElement waitForElement(By locator) {
        return wait.until(
            ExpectedConditions.visibilityOfElementLocated(locator)
        );
    }

    // Find multiple elements
    public List<WebElement> getElements(By locator) {
        return driver.findElements(locator);
    }

    // Get text from a WebElement
    public String getElementText(WebElement element) {
        return element.getText();
    }

    // Get child elements
    public List<WebElement> getChildElements(WebElement parent, By locator) {
        return parent.findElements(locator);
    }

    // Get element attribute
    public String getElementAttribute(WebElement element, String attribute) {
        return element.getAttribute(attribute);
    }

    // Scroll down the page
    public void scrollDownBy(int pixels) {
        ((JavascriptExecutor) driver).executeScript(
            "window.scrollBy(0, arguments[0]);", pixels
        );
    }

    // Press keyboard key
    public void pressKey(By locator, Keys key) {
        waitForElement(locator).sendKeys(key);
    }

    // Check whether element exists
    public boolean isElementPresent(By locator) {
        return !driver.findElements(locator).isEmpty();
    }

    // Get current URL
    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }
}
