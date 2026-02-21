//package selenium;
//
//import Common.Utils;
//import org.openqa.selenium.By;
//import org.openqa.selenium.Keys;
//import org.openqa.selenium.WebElement;
//import org.openqa.selenium.support.ui.ExpectedConditions;
//import org.openqa.selenium.support.ui.WebDriverWait;
//
//import java.time.Duration;
//
//public class StartAmazonPage extends Utils {
//
//    public void searchProduct() {
//
//        launchBrowser();
//        launchUrl("https://www.flipkart.com/");
//        driver.manage().window().maximize();
//
//        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
//
//        // Close popup if present
//        try {
//            driver.findElement(By.xpath("//button[contains(text(),'✕')]")).click();
//        } catch (Exception e) {
//            System.out.println("Popup not shown");
//        }
//
//        // Search product
//        WebElement searchBox = wait.until(
//                ExpectedConditions.visibilityOfElementLocated(By.name("q"))
//        );
//        searchBox.sendKeys("Mac Laptop", Keys.ENTER);
//
//        // ✅ Wait for search results page to load completely
//        waitForPageLoad();
//
//        System.out.println("Search results page loaded successfully");
//    }
//
//    public static void main(String[] args) {
//        StartAmazonPage test = new StartAmazonPage();
//        test.searchProduct();
//    }
//}
