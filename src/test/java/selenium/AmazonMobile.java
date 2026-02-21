package selenium;

import Common.Common_utils;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class AmazonMobile extends Common_utils {
    WebDriver driver = openBrowser();

    public void start(){
        launchUrl("https://www.amazon.com/");
        maximizeWindow();
        WebElement search = findElements(By.cssSelector("#twotabsearchtextbox"));
        search.sendKeys("laptop" , Keys.ENTER);
        WebElement resolutionCheck = findElements(By.xpath("//span[text()='Display Resolution']/parent::div/parent::div/descendant::ul/span[text()='1080i']"));
        resolutionCheck.click();
//  WebElement search = wait.until(ExpectedConditions.visibilityOfElementLocated())
    }

    public static void main(String[] args) {
        AmazonMobile amazonMobile = new AmazonMobile();
        amazonMobile.start();
    }

}
