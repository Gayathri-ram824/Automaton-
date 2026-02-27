package com.testng;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class MultiTest {
	public class singleTest {
		WebDriver driver;
		@Test
		public void url()throws InterruptedException{
			driver=new ChromeDriver();
			driver.get("https://www.facebook.com/");
			Thread.sleep(2000);
			driver.manage().window().maximize();
			driver.findElement(By.id("email")).sendKeys("abc@gmail.com");
			Thread.sleep(2000);
			driver.findElement(By.id("pass")).sendKeys("abc@123");
			Thread.sleep(2000);	
		}
		@Test
		public void url2()throws InterruptedException{
			driver=new ChromeDriver();
			driver.get("https://www.facebook.com/");
			Thread.sleep(2000);
			driver.manage().window().maximize();
			driver.findElement(By.id("email")).sendKeys("mmmmm@gmail.com");
			Thread.sleep(2000);
			driver.findElement(By.id("pass")).sendKeys("kjhrtue@123");
			Thread.sleep(2000);	
		}


	}

}
