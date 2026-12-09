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

    // Step 1: Launch the Google Form.
    System.out.println("TEST STARTED: Google Form automation");

    driver.get("https://docs.google.com/forms/d/e/1FAIpQLSep9LTMntH5YqIXa5nkiPKSs283kdwitBBhXWyZdAS-e4CxBQ/viewform");

    // Step 2: Enter the candidate name and feedback.
    type(By.xpath("(//input[@type='text'])[1]"), "Crio Learner");

    long epoch = System.currentTimeMillis() / 1000;
    type(By.xpath("//textarea"),
            "I want to be the best QA Engineer! " + epoch);

    System.out.println("DETAILS ENTERED: Name and feedback");

    // Step 3: Select experience and technical skills.
    click(By.xpath("//div[@role='radio' and @data-value='3 - 5']"));

    for (String skill : new String[]{"Java", "Selenium", "TestNG"}) {
        click(By.xpath("//div[@role='checkbox' and @aria-label='" + skill + "']"));
    }

    System.out.println("SKILLS SELECTED: Java, Selenium and TestNG");

    // Step 4: Select the title from the dropdown.
    click(By.xpath("//div[@role='listbox']"));
    click(By.xpath("(//div[@role='option' and @data-value='Mrs'])[last()]"));

    

    // Step 5: Enter the date and time.
    String date = LocalDate.now().minusDays(7)
            .format(DateTimeFormatter.ofPattern("dd-MM-yyyy"));

    driver.findElement(By.xpath("//input[@type='date']")).sendKeys(date);

    type(By.xpath("//input[@aria-label='Hour']"), "07");
    type(By.xpath("//input[@aria-label='Minute']"), "30");

    System.out.println("DATE AND TIME ENTERED SUCCESSFULLY");

    // Step 6: Submit the form and verify the confirmation.
    click(By.xpath("//span[text()='Submit']/ancestor::div[@role='button']"));

    WebElement confirmation = wait.until(ExpectedConditions.visibilityOfElementLocated(
            By.xpath("//div[contains(text(),'Thanks for your response')]")));

    Assert.assertTrue(
            confirmation.getText().contains("Thanks for your response"),
            "Google Form submission confirmation was not displayed"
    );

    System.out.println("VALIDATION PASSED: " + confirmation.getText());
    System.out.println("TEST COMPLETED SUCCESSFULLY");
}


    @AfterTest
    public void endTest() {
        if (driver != null) {
            driver.quit();
        }
    }
}