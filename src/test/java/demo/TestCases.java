package demo;

import java.time.Duration;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.logging.Level;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeDriverService;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.logging.LogType;
import org.openqa.selenium.logging.LoggingPreferences;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class TestCases {

    ChromeDriver driver;
    WebDriverWait wait;

    @BeforeTest
    public void startBrowser() {
        System.setProperty("java.util.logging.config.file", "logging.properties");

        ChromeOptions options = new ChromeOptions();
        LoggingPreferences logs = new LoggingPreferences();
        logs.enable(LogType.BROWSER, Level.ALL);
        logs.enable(LogType.DRIVER, Level.ALL);
        options.setCapability("goog:loggingPrefs", logs);
        options.addArguments("--remote-allow-origins=*");

        System.setProperty(ChromeDriverService.CHROME_DRIVER_LOG_PROPERTY, "build/chromedriver.log");

        driver = new ChromeDriver(options);
        driver.manage().window().maximize();
        // Keep implicit wait short; explicit waits below do the real work.
        // Mixing a long implicit wait with explicit waits causes unpredictable delays.
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2));
        wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    /** Wait until clickable, scroll into view, then click. */
    private void click(By locator) {
        WebElement el = wait.until(ExpectedConditions.elementToBeClickable(locator));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", el);
        el.click();
    }

    private void type(By locator, String text) {
        WebElement el = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
        el.clear();
        el.sendKeys(text);
    }

    @Test
    public void testCase01() {
                // Step 1: Start test
        System.out.println("Start Test case: testCase01");
        // Step 2: Open the form
        System.out.println("Opening Google Form");
        // Step 3: Fill the form
        System.out.println("Filling the form");
        // Start of test case 01
        System.out.println("Start Test case: testCase01");
        // Open the Google Form
        System.out.println("Opening Google Form");
        driver.get("https://docs.google.com/forms/d/e/1FAIpQLSep9LTMntH5YqIXa5nkiPKSs283kdwitBBhXWyZdAS-e4CxBQ/viewform");

        // Q1 – Name. Your copied XPath ended at a <div>; sendKeys must target the <input> inside it.
        type(By.xpath("(//input[@type='text'])[1]"), "Crio Learner");

        // Q2 – Why practice automation
        long epoch = System.currentTimeMillis() / 1000;
        type(By.xpath("//textarea"), "I want to be the best QA Engineer! " + epoch);

        // Q3 – Experience radio
        click(By.xpath("//div[@role='radio' and @data-value='3 - 5']"));

        // Q4 – Skills checkboxes
        for (String skill : new String[]{"Java", "Selenium", "TestNG"}) {
            click(By.xpath("//div[@role='checkbox' and @aria-label='" + skill + "']"));
        }

        // Q5 – Dropdown. After opening, Google Forms renders a SECOND copy of every option
        // in a popup. The first match is the hidden one in the closed list (-> not interactable),
        // so pick the last match.
        click(By.xpath("//div[@role='listbox']"));
        click(By.xpath("(//div[@role='option' and @data-value='Mrs'])[last()]"));
        // Let the popup close before touching the next field
        wait.until(ExpectedConditions.invisibilityOfElementLocated(
                By.xpath("//div[@role='presentation']//div[@role='option' and @data-value='Mrs']")));

        // Q6 – Date (today minus 7 days). Chrome's date input follows the OS locale:
        // dd-MM-yyyy for India/UK; switch to MM-dd-yyyy if your machine is set to US English.
        String date = LocalDate.now().minusDays(7).format(DateTimeFormatter.ofPattern("dd-MM-yyyy"));
        driver.findElement(By.xpath("//input[@type='date']")).sendKeys(date);

        // Q7 – Time 07:30
        type(By.xpath("//input[@aria-label='Hour']"), "07");
        type(By.xpath("//input[@aria-label='Minute']"), "30");

        // Submit
        click(By.xpath("//span[text()='Submit']/ancestor::div[@role='button']"));

        // Confirmation page
        WebElement confirmation = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//div[contains(text(),'Thanks for your response')]")));

        // Print the confirmation message and verify it
        System.out.println("Form submitted: " + confirmation.getText());
        Assert.assertTrue(confirmation.getText().contains("Thanks for your response"),
                "Google Form submission confirmation was not displayed");
        System.out.println("End Test case: testCase01");
    }

    @AfterTest
    public void endTest() {
        if (driver != null) {
            driver.quit();
        }
    }
}
