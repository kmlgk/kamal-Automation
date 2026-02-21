package selenium;

import Common.Common_utils;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class LetsCode extends Common_utils {
    WebDriver driver = openBrowser();

    public void start(){
        maximizeWindow();
        launchUrl("https://www.letskodeit.com/practice");
    }
      public void clickRadiobtn(){
        WebElement raddiobtn = findElements(By.cssSelector("#benzradio"));
        raddiobtn.click();
      }
      public void clickCheckbox(){
        WebElement checkbox = findElements(By.xpath("//legend[text()='Checkbox Example']/parent::fieldset//input[@type='checkbox']"));
          checkbox.click();
      }
    public void clickSignin(){
        WebElement signing = findElements(By.xpath("//a[text()='Sign In']"));
        signing.click();
        WebElement email = findElements(By.cssSelector("#email"));
        email.sendKeys("test@mail.com");
        WebElement pass = findElements(By.cssSelector("#login-password"));
        pass.sendKeys("password");
        WebElement login = findElements(By.cssSelector("#login"));
        login.click();
    }

    public static void main(String[] args) {
        LetsCode code = new LetsCode();
        code.start();
        code.clickRadiobtn();
        code.clickCheckbox();
//        code.clickSignin();
    }

}
