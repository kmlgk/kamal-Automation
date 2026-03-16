package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class Dashboard {

    WebDriver driver;

    By welcomeMsg = By.xpath("//h1[contains(text(),'Admin Dashboard')]");

    public Dashboard(WebDriver driver) {
        this.driver = driver;
    }

    public String get_welcome_msg() {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        wait.until(ExpectedConditions.visibilityOfElementLocated(welcomeMsg));

        return driver.findElement(welcomeMsg).getText();
    }
}