package Common;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class Common_utils {
    public WebDriver driver;
    WebDriverWait wait; //Selenium class for explicit waits
    public WebDriver openBrowser(){
        driver = new ChromeDriver();
        return driver;
    }
    public void launchUrl(String url){
        driver.get(url);
    }
    public void maximizeWindow(){
        driver.manage().window().maximize();
        wait = new WebDriverWait(driver , Duration.ofSeconds(10));
    }
    public void setimplictwait(){
        wait = new WebDriverWait(driver , Duration.ofSeconds(15));
    }

    //locator
    public WebElement findElements(By locator){
         wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        WebElement elements = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
        return elements;
    }

//    public List<WebElement> findElementss(By locator){
//        wait = new WebDriverWait(driver, Duration.ofSeconds(20));
//        List<WebElement> elementss = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
//        return elementss;
//    }
    public List<WebElement> findElementss(By locator){
        wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        List<WebElement> elements = wait.until(
                ExpectedConditions.visibilityOfAllElementsLocatedBy(locator)
        );
        return elements;
    }



    //  public void tofindurl(){
//        //contains :
//  }
    public void quitBrowser(){
        driver.quit();
    }
}
