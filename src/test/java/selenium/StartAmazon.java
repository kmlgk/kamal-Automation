package selenium;

import Common.Common_utils;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class StartAmazon extends Common_utils {

    public void start() {

        openBrowser();
        launchUrl("https://www.amazon.in/");
        driver.manage().window().maximize();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

        WebElement searchBox = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.id("twotabsearchtextbox"))
        );
//            / - denotes relationship - absolute
        // - find direct -
           // mention siblings for below use
        // - preceding - above me
        // - following - below me
        //ancestor
        //descendent
        //singleslash   - denotes relationship - absolute xpath  - refer nearby tags
        //doubleslash - denotes
        searchBox.sendKeys("mobile", Keys.ENTER);
       // WebElement searchElememts = findElements(By.xpath("//span[text()='Popular Shopping Ideas']/parent::div/following-sibling::ul/descendant::li//span[text()='See more']"));
        WebElement searchElememts = findElements(By.xpath(
                "//span[text()='Display Resolution']/ancestor::div[@role='group']//span[text()='1080p']/ancestor::a"
        ));
        searchElememts.click();
    }

    public static void main(String[] args) {
        StartAmazon test = new StartAmazon();
        test.start();
    }
}
