package com.works;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class Default_selected_button_find {
	WebDriver driver;
	
	@BeforeMethod
	public void setup() {
		driver=new ChromeDriver();
		driver.manage().window().maximize();
	}
	
	@Test
	public void defaultSelection() throws InterruptedException{
driver.get("https://letcode.in/radio");
		
		boolean val=driver.findElement(By.xpath("//*[@id=\"notfoo\"]")).isSelected();
		System.out.println("radio button is selected by default?"+val);
		
		boolean val1= driver.findElement(By.xpath("/html/body/app-root/app-radio/section/div/div/div[1]/div/div/div[6]/label[2]/input")).isSelected();
		System.out.println("The check box is selected bye default?"+val1);
	}
	@AfterMethod
	public void Quit() {
		driver.quit();
	}

}
