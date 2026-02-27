package com.selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Nested_frame {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.get("https://leafground.com/frame.xhtml");
		driver.manage().window().maximize();
		driver.switchTo().frame(2);
		driver.switchTo().frame("frame2");
		Thread.sleep(2000);
		driver.findElement(By.xpath("//*[@id=\"Click\"]")).click();
		driver.switchTo().defaultContent();
		driver.switchTo().defaultContent();

	}

}
