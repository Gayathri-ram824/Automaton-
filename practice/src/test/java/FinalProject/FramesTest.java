package FinalProject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class FramesTest {
	 WebDriver driver;

	    @BeforeClass
	    public void setup() {
	        driver = new ChromeDriver();
	        driver.manage().window().maximize();
	        driver.get("https://demo.automationtesting.in/Frames.html");
	    }

	    @Test
	    public void testSingleFrame() {

	        // Click Single Iframe tab
	        driver.findElement(By.xpath("//a[text()='Single Iframe ']")).click();

	        // Switch to frame
	        driver.switchTo().frame("singleframe");

	        // Enter text inside frame
	        driver.findElement(By.xpath("//input[@type='text']")).sendKeys("Hello Frame");

	        // Back to main page
	        driver.switchTo().defaultContent();

	        // Verify we are back
	        Assert.assertTrue(driver.findElement(By.xpath("//a[text()='Single Iframe ']")).isDisplayed());
	    }

	    @Test
	    public void testNestedFrame() {

	        // Click Iframe with in an Iframe tab
	        driver.findElement(By.xpath("//a[text()='Iframe with in an Iframe']")).click();

	        // Switch to outer frame
	        WebElement outerFrame = driver.findElement(By.xpath("//iframe[@src='MultipleFrames.html']"));
	        driver.switchTo().frame(outerFrame);

	        // Switch to inner frame
	        WebElement innerFrame = driver.findElement(By.xpath("//iframe"));
	        driver.switchTo().frame(innerFrame);

	        // Enter text inside inner frame
	        driver.findElement(By.xpath("//input[@type='text']")).sendKeys("Nested Frame Test");

	        // Return to main page
	        driver.switchTo().defaultContent();

	        // Validation
	        Assert.assertTrue(driver.findElement(By.xpath("//a[text()='Iframe with in an Iframe']")).isDisplayed());
	    }

	    @AfterClass
	    public void tearDown() {
	        driver.quit();
	    }
	}

