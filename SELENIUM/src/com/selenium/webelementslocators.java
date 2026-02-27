package com.selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class webelementslocators {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver =new ChromeDriver();
		driver.get("https://www.google.com/");
	//way1	
	//	driver.findElement(By.className("gLFyf")).sendKeys("aaa"); //Using Class name by inspecting
		
		//way2
		
	//	WebElement send = driver.findElement(By.className("gLFyf"));// access the text box for search by entering class name by inspect
	//	send.sendKeys("kkkk");
		
		//way3
		driver.findElement(By.tagName("textarea")).sendKeys("abc");// access txt box by tag name
		
		Thread.sleep(2000);
		
		driver.findElement(By.linkText("About")).click(); //access the link about by entering the name of link text
		Thread.sleep(2000);
		driver.navigate().back();// Navigated to the previous window 
		Thread.sleep(2000);
		
		driver.findElement(By.partialLinkText("Sto")).click();// Access the link by its partial link text
		
		

		

		
		

	}

}
