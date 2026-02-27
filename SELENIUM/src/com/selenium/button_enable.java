package com.selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class button_enable {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver= new ChromeDriver();
		driver.get("https://letcode.in/button");
		Thread.sleep(2000);
		driver.manage().window().maximize();
		
		boolean val=driver.findElement(By.id("home")).isEnabled();
		System.out.println("Goto Hom and come back here using diver commanda:"+val);
		
		boolean val1= driver.findElement(By.id("isDisabled")).isEnabled();  //id of the disabled button
		System.out.println("confirm button is disbled:"+val1);
		
		Thread.sleep(2000);
		driver.close();


	}

}
