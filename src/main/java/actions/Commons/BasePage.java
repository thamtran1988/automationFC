
package actions.Commons;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class BasePage {
    protected WebDriver driver;
    private final long DEFAULT_TIMEOUT = 30;

    // Constructor
    public BasePage(WebDriver driver) {
        this.driver = driver;
    }


    // Wait for an element to be visible
    protected WebElement waitForElementToBeVisible(WebElement element) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(DEFAULT_TIMEOUT));
        return wait.until(ExpectedConditions.visibilityOf(element));
    }

    // Click on an element
    protected void click(WebDriver driver, String locator) {
        WebElement element = driver.findElement(By.xpath(locator));
       element.click();
    }

    // Send keys to an element
    protected void sendKeys(String locator, String text) {
        WebElement element = driver.findElement(By.xpath(locator));
        WebElement visibleElement = waitForElementToBeVisible(element);
        visibleElement.clear();
        visibleElement.sendKeys(text);
    }
    // selected radio button
    protected void selectRadioButton(String locator, String value) {
        String dynamicLocator = String.format(locator,value);
        WebElement element = driver.findElement(By.xpath(dynamicLocator));
        if (!element.isSelected()) {
            element.click();
        }
    }
    //get Text()
    protected String getText(String locator) {
        WebElement element = driver.findElement(By.xpath(locator));
        WebElement visibleElement = waitForElementToBeVisible(element);
        return visibleElement.getText();
    }

    //wait elementvisable
    protected void waitElementVisible(String locator) {
        WebElement element = driver.findElement(By.xpath(locator));
        waitForElementToBeVisible(element);
    }

    //wait 3s
    protected void waitElementVisible() {
        try {
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}
