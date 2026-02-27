package com.selenium;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Navigate_function {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver= new ChromeDriver();
		driver.get("https://www.google.com");
		driver.manage().window().maximize();
		Thread.sleep(2000);
		//navigate to another url
		driver.navigate().to("https://geekybooks.qa.controlqore.com/dashboard");
		Thread.sleep(2000);
		//go back to the previous page
		driver.navigate().back();
		Thread.sleep(2000);
		//move forward in browser history
		driver.navigate().forward();
		Thread.sleep(2000);
		//Refresh the current page
		driver.navigate().refresh();


	}

}
