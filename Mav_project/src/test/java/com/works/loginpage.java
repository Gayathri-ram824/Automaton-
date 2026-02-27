package com.works;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class loginpage {
		WebDriver driver;
		@Test
		public void url()throws InterruptedException{
			driver=new ChromeDriver();
			driver.get("https://practicetestautomation.com/practice-test-login/");
			Thread.sleep(2000);
			driver.manage().window().maximize();
			driver.findElement(By.id("username")).sendKeys("abc@gmail.com");
			Thread.sleep(2000);
			driver.findElement(By.id("password")).sendKeys("abc@123");
			Thread.sleep(2000);	
			driver.findElement(By.id("submit")).click();
			driver.close();
			
		}
		@Test
		public void url2()throws InterruptedException{
			driver=new ChromeDriver();
			driver.get("https://practicetestautomation.com/practice-test-login/");
			Thread.sleep(2000);
			driver.manage().window().maximize();
			driver.findElement(By.id("username")).sendKeys("student");
			Thread.sleep(2000);
			driver.findElement(By.id("password")).sendKeys("Password123");
			Thread.sleep(2000);	
			driver.findElement(By.id("submit")).click();
			
		}
		

}
