package com.works;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class Button_is_displayed {
WebDriver driver;
	
	@BeforeMethod
	public void setUp() {
		driver=new ChromeDriver();
		driver.manage().window().maximize();
	}
	@Test
	public void ButtonEnabled()  throws InterruptedException{
		driver.get("https://letcode.in/button");
		Thread.sleep(2000);
		boolean val= driver.findElement(By.id("home")).isDisplayed();
		System.out.println("go home:"+val);
		boolean val11 = driver.findElement(By.id("position")).isDisplayed();
	    System.out.println("Find the position button displayed: " + val11);
	}
	 @AfterMethod
	    public void tearDown() {
	        // Quit the browser
	        driver.quit();
	    }

}
