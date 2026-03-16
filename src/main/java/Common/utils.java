package Common;

import drivers.DriverManager;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class utils {

    // Wait for element visible and return element
    public static WebElement wait_for_element_visible(By locator) {

        WebDriverWait wait = new WebDriverWait(
                DriverManager.getDriver(),
                Duration.ofSeconds(10)
        );

        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(locator)
        );
    }

    // Wait for element clickable
    public static WebElement wait_for_element_clickable(By locator) {

        WebDriverWait wait = new WebDriverWait(
                DriverManager.getDriver(),
                Duration.ofSeconds(10)
        );

        return wait.until(
                ExpectedConditions.elementToBeClickable(locator)
        );
    }

    // Type value in input field
    public static void type_values(String value, By locator) {

        WebElement element = wait_for_element_visible(locator);

        element.clear();
        element.sendKeys(value);
    }

    // Click element
    public static void click_element(By locator) {

        WebElement element = wait_for_element_clickable(locator);

        element.click();
    }

    // Get element text
    public static String get_text(By locator) {

        WebElement element = wait_for_element_visible(locator);

        return element.getText();
    }

    // Clear field
    public static void clear_field(By locator) {

        WebElement element = wait_for_element_visible(locator);

        element.clear();
    }

    // Get page title
    public static String get_page_title() {

        return DriverManager.getDriver().getTitle();
    }

    // Get current URL
    public static String get_current_url() {

        return DriverManager.getDriver().getCurrentUrl();
    }

    // Scroll to element
    public static void scroll_to_element(By locator) {

        WebElement element = DriverManager.getDriver().findElement(locator);

        JavascriptExecutor js =
                (JavascriptExecutor) DriverManager.getDriver();

        js.executeScript("arguments[0].scrollIntoView(true);", element);
    }

    // Take screenshot
    public static byte[] take_screenshot() {

        TakesScreenshot ts =
                (TakesScreenshot) DriverManager.getDriver();

        return ts.getScreenshotAs(OutputType.BYTES);
    }
}