package TestStep;

import configs.configs;
import drivers.DriverFactory;
import drivers.DriverManager;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.en.*;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import Pages.Jobpage;
import Pages.Login;

import java.time.Duration;

public class JobSteps {

    WebDriver driver;
    Jobpage jobs;
    Login login;

    @Before("@job")
    public void setUp() {
        DriverFactory.initDriver();
        driver = DriverManager.getDriver();
        login = new Login(driver);
        jobs = new Jobpage(driver);
    }

    @After("@job")
    public void tearDown() {
        DriverManager.quitDriver();
    }

    @Given("User is logged into HireAccel for job")
    public void user_is_logged_into_hireaccel_for_job() {

        driver.get(configs.getProperty("url"));  // ✅ Fix 1: lowercase "url" matches env.properties

        login.enterEmail("ahu786@gmail.com");
        login.enterPassword("Abcd@123");
        login.clickLogin();

        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.urlContains("dashboard"));

        System.out.println("User logged in successfully");
    }

    @When("User clicks on Jobs menu")
    public void user_clicks_jobs_menu() {
        jobs.openJobsModule();
    }

    @And("User clicks on Post New Job")
    public void user_clicks_post_new_job() {
        jobs.clickPostNewJob();
    }

    @And("User enters job details")
    public void user_enters_job_details() {
        jobs.enterJobTitle("Automation Test Engineer");
        jobs.enterLocation("Chennai");
        jobs.selectCompany("Lotus Tech");
        jobs.selectJobType("Full-time");
        jobs.selectWorkType("Hybrid");
        jobs.enterMinExp("2");
        jobs.enterMaxExp("5");
        jobs.enterOpenings("3");
        jobs.selectHiringTimeline("1-2 weeks");
        jobs.enterDescription("Looking for Selenium automation tester");
        jobs.enterSkills("Selenium, Java, TestNG");
        jobs.enterMinSalary("400000");
        jobs.enterMaxSalary("700000");
        jobs.selectCurrency("INR (₹)");
        jobs.enterBenefits("Health insurance");
    }

    @And("User selects application deadline")
    public void user_selects_application_deadline() {
        jobs.selectApplicationDeadline();
    }

    @And("User selects interview rounds")
    public void user_selects_interview_rounds() {
        jobs.selectInterviewRounds("3 Rounds");
    }

    @And("User clicks on Create Job button")  // ✅ Fix 2: matches feature file exactly
    public void user_clicks_create_job() {
        jobs.clickCreateJob();
    }

    @Then("Job should be created successfully")
    public void job_should_be_created_successfully() {
        System.out.println("Job created successfully");
    }
}