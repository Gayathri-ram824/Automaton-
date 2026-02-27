package com.selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.By.ByXPath;
import org.openqa.selenium.chrome.ChromeDriver;

public class web_elements {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver= new ChromeDriver();
		driver.get("https://www.facebook.com/");
		driver.manage().window().maximize();
		
		
		driver.findElement(By.id("email")).sendKeys("abc@gmail.com");//pass the id of user name here by inspect the web page
		driver.findElement(By.xpath("//*[@id=\"pass\"]")).sendKeys("jsjs");// pass the xpath of the password by copy the xpath from websiteby inspect
		Thread.sleep(2000);
		driver.findElement(By.name("login")).click();

	}

}
