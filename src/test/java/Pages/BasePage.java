package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * BasePage - Parent class for all Page Object classes.
 *
 * Contains reusable Selenium helper methods shared across all pages.
 * Every page class (Jobpage, Companypage, etc.) extends this class
 * so they inherit these methods without duplicating code.
 */
public class BasePage {

    // driver  - shared WebDriver instance used by all child page classes
    // wait    - explicit wait (30s timeout) used by all helper methods below
    protected WebDriver driver;
    WebDriverWait wait;

    /**
     * Constructor - receives the WebDriver instance from the step class
     * and initialises the explicit wait with a 30-second timeout.
     *
     * @param driver  active WebDriver session passed in from the step file
     */
    public BasePage(WebDriver driver){
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(30));
    }

    /**
     * Waits until the element is clickable, then performs a standard click.
     * Use this for buttons, links, and checkboxes that are in the normal DOM flow.
     *
     * @param element  By locator of the target element
     */
    public void click(By element){
        wait.until(ExpectedConditions.elementToBeClickable(element)).click();
    }

    /**
     * Waits until the element is visible, then types the given text into it.
     * Use this for plain text input fields (does NOT clear existing text first).
     *
     * @param element  By locator of the input field
     * @param text     text to type into the field
     */
    public void type(By element, String text){
        wait.until(ExpectedConditions.visibilityOfElementLocated(element)).sendKeys(text);
    }

    /**
     * Waits until the element is visible, clears any existing text,
     * then types the new value. Use this when a field may already contain
     * a default value (e.g. numberOfOpenings starts with "1").
     *
     * @param element  By locator of the input field
     * @param text     replacement text to type after clearing
     */
    public void clearAndType(By element, String text){
        WebElement el = wait.until(ExpectedConditions.visibilityOfElementLocated(element));
        el.clear();
        el.sendKeys(text);
    }

    /**
     * Waits until the element is clickable, then clicks it via JavaScript.
     * Use this instead of click() when:
     *   - The element is covered by an overlay or sticky header
     *   - A normal Selenium click throws ElementClickInterceptedException
     *   - The element is a custom UI component (e.g. shadcn buttons, triggers)
     *
     * @param element  By locator of the target element
     */
    public void jsClick(By element){
        WebElement el = wait.until(ExpectedConditions.elementToBeClickable(element));
        ((JavascriptExecutor)driver).executeScript("arguments[0].click();", el);
    }

    /**
     * Selects an option from a standard custom dropdown.
     * Steps:
     *   1. Click the dropdown trigger to open the option list
     *   2. Find the option whose visible text contains the given value
     *   3. Click it via JavaScript (safer for overlapping elements)
     *
     * Use this for simple dropdowns that show all options immediately on open
     * (e.g. Job Type, Work Type, Currency, Interview Rounds).
     *
     * @param dropdown  By locator of the dropdown trigger button
     * @param value     visible text of the option to select
     */
    public void selectDropdown(By dropdown, String value){
        jsClick(dropdown);
        By option = By.xpath("//*[contains(text(),'"+value+"')]");
        jsClick(option);
    }

    /**
     * Selects an option from a searchable dropdown (e.g. shadcn Command/cmdk).
     * Steps:
     *   1. Click the dropdown trigger to open the popover
     *   2. Try to locate a search/filter input inside the dropdown
     *   3. If found, type the value to filter the option list
     *   4. Click the matching option from the filtered results
     *
     * Use this for dropdowns with a built-in search box where the full list
     * may be too long to scroll (e.g. Company selector).
     * If no search input is detected, it falls through and attempts a direct
     * option click anyway, so it degrades gracefully.
     *
     * @param dropdown  By locator of the dropdown trigger button
     * @param value     text to search for AND the visible text of the option
     */
    public void selectDropdownWithSearch(By dropdown, String value){
        // Step 1: Open the dropdown
        jsClick(dropdown);

        // Step 2: Try to find a search input inside the dropdown
        // Matches inputs with type='text', role='combobox', or role='searchbox'
        By searchInput = By.xpath("//input[@type='text' or @role='combobox' or @role='searchbox']");
        try {
            WebElement input = new WebDriverWait(driver, Duration.ofSeconds(5))
                    .until(ExpectedConditions.visibilityOfElementLocated(searchInput));
            // Step 3: Type to filter the list
            input.sendKeys(value);
        } catch (Exception e) {
            // Search input not present in this dropdown — skip filtering and try direct click
            System.out.println("No search input found in dropdown, proceeding without search...");
        }

        // Step 4: Click the (now filtered) matching option
        By option = By.xpath("//*[contains(text(),'" + value + "')]");
        jsClick(option);
    }

    /**
     * Scrolls the page until the target element is in the viewport.
     * Use this before interacting with elements that are off-screen,
     * particularly near the bottom of long forms (e.g. Interview Rounds,
     * Create Job button).
     *
     * @param element  By locator of the element to scroll into view
     */
    public void scrollTo(By element){
        WebElement el = wait.until(ExpectedConditions.visibilityOfElementLocated(element));
        ((JavascriptExecutor)driver).executeScript("arguments[0].scrollIntoView(true);", el);
    }
}