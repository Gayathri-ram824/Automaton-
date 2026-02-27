package com.selenium;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class loader_time_skip_Implicit {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver= new ChromeDriver();
		driver.get("https://the-internet.herokuapp.com/dynamic_loading/2");
		driver.manage().window().maximize();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20)); //given the timeduration using implicite
		driver.findElement(By.xpath("//*[@id=\"start\"]/button")).click();
		//way 1-- printing the text
	//	String text= driver.findElement(By.xpath("//*[@id=\"finish\"]/h4")).getText();
	//	System.out.println("The text is:"+text);
		
		//way 2
		
		WebElement txt =driver.findElement(By.xpath("//*[@id=\"finish\"]/h4"));
		String x=txt.getText();
		System.out.println(x);
		
		//way3
		WebElement txtval= driver.findElement(By.xpath("//*[@id=\"finish\"]/h4"));
		System.out.println(txtval.getText());
		
		Thread.sleep(2000);
		driver.close();

	}

}
