package com.selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class simple_frame {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.get("https://leafground.com/frame.xhtml");
		driver.manage().window().maximize();
		driver.switchTo().frame(0);// index no.(n-1)
		Thread.sleep(2000);
		driver.findElement(By.xpath("//*[@id=\"Click\"]")).click();
		driver.switchTo().defaultContent();//get back from the parent
		//or we can use
		//driver.switchTo().parentFrame();
		
		
	}

}
