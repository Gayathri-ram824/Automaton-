package com.works;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class downloa_dfile {
	WebDriver driver;
	
	@BeforeMethod
	public void setUp() {
		driver=new ChromeDriver();
		driver.manage().window().maximize();
	}
	
	@Test
	public void downloadFileTest()  throws InterruptedException{
		driver.get("https://demoqa.com/upload-download");
		Thread.sleep(2000);
		driver.findElement(By.id("downloadButton")).click();
	}
	 @AfterMethod
	    public void tearDown() {
	        // Quit the browser
	        driver.quit();
	    }
	

}
