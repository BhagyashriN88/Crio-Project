// Source code is decompiled from a .class file using FernFlower decompiler (from Intellij IDEA).
package demo;

import java.time.Duration;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.logging.Level;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.logging.LoggingPreferences;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class TestCases {
   ChromeDriver driver;

   public TestCases() {
   }

   @Test
   public void testCase01() throws InterruptedException {
      WebDriverWait wait = new WebDriverWait(this.driver, Duration.ofSeconds(15L));
      this.driver.get("https://docs.google.com/forms/d/e/1FAIpQLSep9LTMntH5YqIXa5nkiPKSs283kdwitBBhXWyZdAS-e4CxBQ/viewform");
      WebElement name = (WebElement)wait.until(ExpectedConditions.elementToBeClickable(By.xpath("(//input[@type='text' and @aria-labelledby])[1]")));
      name.click();
      name.sendKeys(new CharSequence[]{"Crio Learner"});
      long epoch = System.currentTimeMillis() / 1000L;
      WebElement msg = (WebElement)wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//textarea")));
      msg.sendKeys(new CharSequence[]{"I want to be the best QA Engineer! " + epoch});
      ((WebElement)wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[@role='radio' and @data-value='3 - 5']")))).click();

      String[] var9;
      for(String skill : var9 = new String[]{"Java", "Selenium", "TestNG"}) {
         ((WebElement)wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[@role='checkbox' and @aria-label='" + skill + "']")))).click();
      }

      this.driver.findElement(By.xpath("//div[@role='listbox']")).click();
      ((WebElement)wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[@role='option' and @data-value='Mrs']")))).click();
      String date = LocalDate.now().minusDays(7L).format(DateTimeFormatter.ofPattern("dd-MM-yyyy"));
      this.driver.findElement(By.xpath("//input[@type='date']")).sendKeys(new CharSequence[]{date});
      this.driver.findElement(By.xpath("//input[@aria-label='Hour']")).sendKeys(new CharSequence[]{"07"});
      this.driver.findElement(By.xpath("//input[@aria-label='Minute']")).sendKeys(new CharSequence[]{"30"});
      this.driver.findElement(By.xpath("//span[text()='Submit']")).click();
      WebElement success = (WebElement)wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[contains(text(),'Thanks for your response')]")));
      System.out.println("Form submitted: " + success.getText());
   }

   @BeforeTest
   public void startBrowser() {
      System.setProperty("java.util.logging.config.file", "logging.properties");
      ChromeOptions options = new ChromeOptions();
      LoggingPreferences logs = new LoggingPreferences();
      logs.enable("browser", Level.ALL);
      logs.enable("driver", Level.ALL);
      options.setCapability("goog:loggingPrefs", logs);
      options.addArguments(new String[]{"--remote-allow-origins=*"});
      System.setProperty("webdriver.chrome.logfile", "build/chromedriver.log");
      this.driver = new ChromeDriver(options);
      this.driver.manage().window().maximize();
   }

   @AfterTest
   public void endTest() {
      this.driver.quit();
   }
}
