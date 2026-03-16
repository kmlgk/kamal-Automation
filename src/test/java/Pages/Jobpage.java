package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class Jobpage extends BasePage {

    public Jobpage(WebDriver driver) {
        super(driver);
    }

    // Locators
    By postNewJob      = By.xpath("//button[contains(text(),'Post New Job')]");
    By jobTitle        = By.id("title");
    By location        = By.id("location");
    By company         = By.xpath("//button[contains(.,'Select company')]");
    By jobType         = By.id("type-trigger");
    By workType        = By.id("workType-trigger");
    By minExp          = By.id("experienceMin");
    By maxExp          = By.id("experienceMax");
    By openings        = By.id("numberOfOpenings");
    By hiringTimeline  = By.id("estimatedDuration-trigger");
    By desc            = By.id("description");
    By skills          = By.id("skills");
    By minSalary       = By.id("salary-min");
    By maxSalary       = By.id("salary-max");
    By currency        = By.id("currency-trigger");
    By benefits        = By.id("benefits");
    By deadline        = By.xpath("//button[contains(.,'Pick a date')]");
    By interviewRounds = By.id("interviewRounds-trigger");
    By createJobBtn    = By.xpath("//button[contains(text(),'Create Job')]");

    public void openJobsModule() {
        driver.get("https://demo-hire-accel.v-accel.ai/dashboard/jobs");
    }

    public void clickPostNewJob() {
        click(postNewJob);
    }

    public void enterJobTitle(String title) {
        type(jobTitle, title);
    }

    public void enterLocation(String loc) {
        type(location, loc);
        By suggestion = By.xpath("//*[contains(text(),'Chennai')]");
        jsClick(suggestion);
    }

    /**
     * FIX: Company dropdown uses shadcn <Command> (cmdk library).
     * Its search box carries the attribute [cmdk-input], NOT type='text' or role='combobox'.
     * Strategy:
     *   1. Click the trigger button to open the popover
     *   2. Wait for the cmdk search input to appear
     *   3. Type the company name to filter the list
     *   4. Wait for a [cmdk-item] that contains the text and click it
     *   5. Fall back to a plain text-match XPath if cmdk attributes are absent
     */
    public void selectCompany(String comp) {
        // 1. Open the dropdown
        jsClick(company);

        // 2. Locate the cmdk search input (shadcn Command palette pattern)
        //    Tries the cmdk-specific attribute first, then common fallbacks
        By[] searchInputLocators = {
                By.xpath("//input[@cmdk-input]"),
                By.xpath("//input[contains(@class,'command') or contains(@class,'search') or contains(@class,'filter')]"),
                By.xpath("//div[contains(@class,'popover') or contains(@class,'dropdown')]//input"),
                By.xpath("//input[@placeholder]")   // last resort: any visible input with a placeholder
        };

        WebElement searchInput = null;
        for (By locator : searchInputLocators) {
            try {
                searchInput = new WebDriverWait(driver, Duration.ofSeconds(5))
                        .until(ExpectedConditions.visibilityOfElementLocated(locator));
                System.out.println("Company search input found via: " + locator);
                break;
            } catch (Exception ignored) {}
        }

        if (searchInput != null) {
            searchInput.clear();
            searchInput.sendKeys(comp);
        } else {
            System.out.println("WARNING: No search input found in company dropdown. Trying direct option click.");
        }

        // 3. Wait for filtered option and click it
        //    Try cmdk-item first (shadcn), then generic text match
        By cmdkOption  = By.xpath("//div[@cmdk-item][.//*[contains(text(),'" + comp + "')]]");
        By genericOption = By.xpath("//*[contains(text(),'" + comp + "')]");

        try {
            new WebDriverWait(driver, Duration.ofSeconds(10))
                    .until(ExpectedConditions.elementToBeClickable(cmdkOption));
            jsClick(cmdkOption);
            System.out.println("Company selected via cmdk-item: " + comp);
        } catch (Exception e) {
            System.out.println("cmdk-item not found, falling back to generic text match for: " + comp);
            jsClick(genericOption);
        }
    }

    public void selectJobType(String type) {
        selectDropdown(jobType, type);
    }

    public void selectWorkType(String type) {
        selectDropdown(workType, type);
    }

    public void enterMinExp(String exp) {
        type(minExp, exp);
    }

    public void enterMaxExp(String exp) {
        type(maxExp, exp);
    }

    public void enterOpenings(String num) {
        clearAndType(openings, num);
    }

    public void selectHiringTimeline(String timeline) {
        selectDropdown(hiringTimeline, timeline);
    }

    public void enterDescription(String text) {
        type(desc, text);
    }

    public void enterSkills(String skill) {
        type(skills, skill);
    }

    public void enterMinSalary(String salary) {
        type(minSalary, salary);
    }

    public void enterMaxSalary(String salary) {
        type(maxSalary, salary);
    }

    public void selectCurrency(String curr) {
        selectDropdown(currency, curr);
    }

    public void enterBenefits(String perk) {
        driver.findElement(By.xpath("//body")).sendKeys(Keys.ESCAPE);
        scrollTo(benefits);
        type(benefits, perk);
    }

    public void selectApplicationDeadline() {
        jsClick(deadline);
        By day = By.xpath("//button[not(@disabled) and text()='22']");
        click(day);
    }

    public void selectInterviewRounds(String rounds) {
        scrollTo(interviewRounds);
        selectDropdown(interviewRounds, rounds);
    }

    public void clickCreateJob() {
        driver.findElement(By.xpath("//body")).sendKeys(Keys.ESCAPE);
        scrollTo(createJobBtn);
        jsClick(createJobBtn);
    }
}