package Common;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class Utils {

    protected WebDriver driver;

    public void launchBrowser() {
        driver = new ChromeDriver();
    }

    public void launchUrl(String url) {
        driver.get(url);
    }

    //  Wait until entire page is loaded
    public void waitForPageLoad() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        wait.until(webDriver ->
                ((JavascriptExecutor) webDriver)
                        .executeScript("return document.readyState")
                        .equals("complete")
        );
    }

    public void quitBrowser() {
        if (driver != null) {
            driver.quit();
        }
    }
}
