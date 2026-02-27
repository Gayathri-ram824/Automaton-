package com.selenium;

import java.awt.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class finding_links_findelements {

	public static <WebElemnt> void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver= new ChromeDriver();
		driver.get("https://www.pavantestingtools.com/");
		
		java.util.List<WebElement> Links=driver.findElements(By.tagName("a"));
		int length=Links.size();
		System.out.println("size is"+length);
		for(WebElement link:Links)
		{
			System.out.println(link.getText());
		}
		
		driver.quit();
		

	}

}
