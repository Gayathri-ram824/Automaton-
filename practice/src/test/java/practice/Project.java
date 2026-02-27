package practice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class Project {
	WebDriver driver;
	@BeforeClass
	public void setup() {
		driver=new ChromeDriver();
		driver.get("https://demo.automationtesting.in/Register.html");
	}
	@Test(priority =1)
    public void testRegistrationForm() throws InterruptedException {
        // Enter First Name
        driver.findElement(By.xpath("//input[@placeholder='First Name']")).sendKeys("John");

        // Enter Last Name
        driver.findElement(By.xpath("//input[@placeholder='Last Name']")).sendKeys("Doe");

        // Address
        driver.findElement(By.xpath("//textarea[@ng-model='Adress']")).sendKeys("Test Address");

        // Email
        driver.findElement(By.xpath("//input[@type='email']")).sendKeys("test@email.com");

        // Phone
        driver.findElement(By.xpath("//input[@type='tel']")).sendKeys("9876543210");

        // Gender - Male
        driver.findElement(By.xpath("//input[@value='Male']")).click();

        // Hobbies
        driver.findElement(By.id("checkbox1")).click(); // Cricket
        driver.findElement(By.id("checkbox2")).click(); // Movies

        // Languages (Click + Select)
        driver.findElement(By.id("msdd")).click();
        Thread.sleep(1000);
        driver.findElement(By.xpath("//a[text()='English']")).click();
        driver.findElement(By.xpath("//a[text()='Hindi']")).click();

        // Click outside to close dropdown
        driver.findElement(By.xpath("//label[text()='Skills']")).click();

        // Skills Dropdown
        driver.findElement(By.id("Skills")).sendKeys("Java");

        // Country
        driver.findElement(By.id("countries")).sendKeys("India");

        // Country select (Searchable dropdown)
        driver.findElement(By.xpath("//span[@role='combobox']")).click();
        driver.findElement(By.xpath("//li[text()='India']")).click();

        // DOB: Year, Month, Day
        driver.findElement(By.id("yearbox")).sendKeys("1995");
        driver.findElement(By.xpath("//select[@ng-model='monthbox']")).sendKeys("April");
        driver.findElement(By.id("daybox")).sendKeys("10");

        // Password
        driver.findElement(By.id("firstpassword")).sendKeys("Password123");
        driver.findElement(By.id("secondpassword")).sendKeys("Password123");

        // Submit
        driver.findElement(By.id("submitbtn")).click();

        // Assert page navigated
        Assert.assertTrue(driver.getCurrentUrl().contains("WebTable"), 
                          "Registration not successful.");
    }
	

    @AfterClass
    public void tearDown() {
       driver.quit();
    }

	}
	

