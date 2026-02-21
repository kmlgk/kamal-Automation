package selenium;

import Common.Common_utils;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;

public class ClickOneProduct extends Common_utils {
    WebDriver driver = openBrowser();

      public void selectProduct(){
         launchUrl("https://www.flipkart.com/");
         maximizeWindow();
          WebElement search = findElements(By.xpath("//input[@title='Search for Products, Brands and More']"));
         search.sendKeys("washingmachine" , Keys.ENTER);

          List<WebElement> wahingmachineLists = findElementss(By.xpath("//div[@class='ZFwe0M row']"));

          WebElement fourth =  wahingmachineLists.get(4);

        fourth.click();
          System.out.println("fourth is clicked");
     }
     public void searchairpods(){
         launchUrl("https://www.flipkart.com/");
         maximizeWindow();
         WebElement search = findElements(By.xpath("//input[@title='Search for Products, Brands and More']"));
         search.sendKeys("airpods" , Keys.ENTER);

         List<WebElement> airpodsLists = findElementss(By.xpath("//div[@class='RGLWAk']"));

         WebElement fourth =  airpodsLists.get(4);

         fourth.click();
         System.out.println("fourth is clicked");
     }

    public static void main(String[] args) {
        ClickOneProduct click = new ClickOneProduct();
//        click.selectProduct();
        click.searchairpods();
    }
}
