package TestStep;

import Common.utils;
import Pages.Dashboard;
import Pages.Login;
import configs.configs;
import drivers.DriverFactory;
import drivers.DriverManager;
import io.cucumber.java.en.*;
import org.junit.Assert;
import org.openqa.selenium.WebDriver;

public class LoginSteps extends utils {

    WebDriver driver;
    Login hrLogin;
    Dashboard hrDashboard;

    @Given("User opens Chrome browser")
    public void user_opens_chrome_browser() {

        driver = DriverFactory.initDriver();
        DriverManager.setDriver(driver);

        hrLogin = new Login(driver);
        hrDashboard = new Dashboard(driver);
    }

    @Given("User navigates to login home page")
    public void user_navigates_to_login_home_page() {

        DriverManager.getDriver().get(configs.getProperty("url"));
    }

    @When("User enters email id")
    public void user_enters_email_id() {

        hrLogin.enterEmail("testadmin@gmail.com");
    }

    @When("User enters password")
    public void user_enters_password() {

        hrLogin.enterPassword("Abcd@123");
    }

    @When("User clicks Login")
    public void user_clicks_login() {

        hrLogin.clickLogin();
    }

    @Then("User is redirected to HomePage")
    public void user_is_redirected_to_home_page() {

        String actualMsg = hrDashboard.get_welcome_msg();
        String expectedMsg = "Admin Dashboard";

        Assert.assertEquals(expectedMsg, actualMsg);

        DriverManager.quitDriver();
    }
}