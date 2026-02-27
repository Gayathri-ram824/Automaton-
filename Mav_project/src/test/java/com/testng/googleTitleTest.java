package com.testng;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class googleTitleTest {
	public class google {
		 WebDriver driver;

		    @BeforeSuite
		    public void setup() {
		        // Set up the ChromeDriver path (make sure the path to chromedriver is correct)
		        WebDriverManager.chromedriver().setup(); // Replace with your chromedriver path
		    }
		    @BeforeTest
		    public void launchBrowser() {
		        // Initialize ChromeDriver and launch the browser
		        driver = new ChromeDriver();
		    }

		    @BeforeClass
		    public void login() {
		        // Login action (if required in other scenarios, not needed for Google)
		    }

		    @BeforeMethod
		    public void enterUrl() {
		        // Navigate to Google homepage before each test
		        driver.get("https://www.google.com");
		    }
		    @Test
		    public void titleTest() {
		        // Get the actual title of the Google homepage and compare it with the expected title
		        String expectedTitle = "Gooogle";
		        String actualTitle = driver.getTitle();

		        // Assert that the actual title is equal to the expected title
		        Assert.assertEquals(actualTitle, expectedTitle);
		    }

		    @AfterMethod
		    public void logout() {
		        // Logout action (if required in other scenarios, not needed for Google)
		    }

		    @AfterClass
		    public void deleteAllCookies() {
		        // Delete all cookies from the browser
		        driver.manage().deleteAllCookies();
		    }

		    @AfterTest
		    public void closeChrome() {
		        // Close the browser after all tests have completed
		        driver.quit();
		    }

		    @AfterSuite
		    public void generateReport() {
		        // Report generation (handled by TestNG automatically)
		    }
		    

	}
}
