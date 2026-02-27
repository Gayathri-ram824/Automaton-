package com.selenium;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class window_manage {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.google.com");
		String val= driver.getTitle();
		System.out.println(val);
		
		driver.manage().window().maximize(); // maximizing the screen
		Thread.sleep(2000); // give a delay time for the next action
		
		driver.manage().window().minimize();// after 2 sec the screen will be minimize
		Thread.sleep(2000);
		
		driver.manage().window().fullscreen();// after 2 sec the screen will be shows in full screen
		Thread.sleep(2000);
		//Way 1
		//org.openqa.selenium.Dimension diamention = new org.openqa.selenium.Dimension(400, 600); // we can open the screen in the given diamention
		//driver.manage().window().setSize(diamention);
		//way2
		driver.manage().window().setSize(new org.openqa.selenium.Dimension(200, 500));


	}

}
