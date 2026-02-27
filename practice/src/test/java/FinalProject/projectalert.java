package FinalProject;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class projectalert {
	WebDriver driver;

    @BeforeClass
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://demo.automationtesting.in/Alerts.html");
    }

    // --------------------------------------------------
    // TEST 1: Simple Alert with OK
    // --------------------------------------------------
    @Test(priority = 1)
    public void testSimpleAlert() {

        // Click the correct TAB first
        driver.findElement(By.xpath("//a[text()='Alert with OK ']")).click();

        // Click the alert button
        driver.findElement(By.xpath("//button[contains(text(),'alert box')]")).click();

        // Wait for alert to appear
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        wait.until(ExpectedConditions.alertIsPresent());

        // Switch to alert
        Alert simpleAlert = driver.switchTo().alert();
        String alertMsg = simpleAlert.getText();

        // Validation
        Assert.assertEquals(alertMsg, "I am an alert box!");

        // Accept alert
        simpleAlert.accept();
    }


    // --------------------------------------------------
    // TEST 2: Alert with OK & Cancel
    // --------------------------------------------------
    @Test(priority = 2)
    public void testConfirmAlert() throws InterruptedException {
        driver.findElement(By.xpath("//a[text()='Alert with OK & Cancel ']")).click();
        driver.findElement(By.xpath("//button[contains(text(),'confirm box')]")).click();

        Alert confirmAlert = driver.switchTo().alert();
        confirmAlert.dismiss(); // Click Cancel

        String output = driver.findElement(By.id("demo")).getText();
        Assert.assertTrue(output.contains("Cancel"));
    }

    // --------------------------------------------------
    // TEST 3: Alert with Textbox (Prompt)
    // --------------------------------------------------
    @Test(priority = 3)
    public void testPromptAlert() {
        driver.findElement(By.xpath("//a[text()='Alert with Textbox ']")).click();
        driver.findElement(By.xpath("//button[contains(text(),'prompt box')]")).click();

        Alert prompt = driver.switchTo().alert();
        prompt.sendKeys("John");
        prompt.accept();

        String output = driver.findElement(By.id("demo1")).getText();
        Assert.assertTrue(output.contains("John"));
    }

    @AfterClass
    public void tearDown() {
        driver.quit();
    }

}
