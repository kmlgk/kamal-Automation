package selenium;

import Common.Common_utils;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

public class AmazonActions extends Common_utils {
    WebDriver driver = openBrowser();

    public void checkActions(){

        driver = openBrowser();
        maximizeWindow();
        launchUrl("https://www.amazon.com/");

        WebElement hoversignin = findElements(By.id("nav-link-accountList"));

        Actions action = new Actions(driver);
        action.moveToElement(hoversignin).perform();

        WebElement recommendations =
                findElements(By.xpath("//span[contains(text(),'Recommendations')]"));
        recommendations.click();

        String currentUrl = driver.getCurrentUrl();

        if(currentUrl.contains("nav_AccountFlyout_recs")){
            System.out.println("URL redirected");
        } else {
            System.out.println("URL NOT redirected");
        }

        WebElement signinbtn =
                findElements(By.xpath("//a[contains(@class,'a-button-text')]//span[text()='Sign in']"));

        action.scrollToElement(signinbtn).perform();
        signinbtn.click();
    }


    public static void main(String[] args) {
        AmazonActions amazonActions = new AmazonActions();
        amazonActions.checkActions();
    }
}
