package com.selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class file_upload {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver= new ChromeDriver();
		driver.get("https://demo.automationtesting.in/FileUpload.html");
		WebElement upload = driver.findElement(By.id("input-4"));
		upload.sendKeys("C:\\Users\\gayathri.r\\Pictures\\Screenshots\\Screenshot (1).png");

	}

}
