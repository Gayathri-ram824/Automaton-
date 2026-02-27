package com.selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Date_picker {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
				WebDriver driver= new ChromeDriver();
				driver.get("http://testautomationpractice.blogspot.com/");
				driver.manage().window().maximize();
				
				driver.findElement(By.xpath("//*[@id=\"datepicker\"]")).click();
				driver.findElement(By.xpath("//*[@id=\"ui-datepicker-div\"]/table/tbody/tr[3]/td[6]/a")).click();

	}

}
