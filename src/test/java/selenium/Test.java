package selenium;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Test {

    WebDriver driver = new ChromeDriver();
    public void getUrl() throws InterruptedException{
        driver.get("http://www.google.com");
        Thread.sleep(5000);
        driver.quit();
    }
    public static void main(String[] args) throws InterruptedException {
        Test run = new Test();
        run.getUrl();
    }
}
