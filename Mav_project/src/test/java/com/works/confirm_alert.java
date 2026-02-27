package com.works;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class confirm_alert {
	WebDriver driver;
	@BeforeMethod
	public void setup() {
		driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://the-internet.herokuapp.com/javascript_alerts");
	}
	@Test
	public void ConfirmAlert()throws InterruptedException{
		driver.findElement(By.xpath("//*[@id=\"content\"]/div/ul/li[2]/button")).click();
		
		Alert confirm = driver.switchTo().alert();
		System.out.println(confirm.getText());
		
		confirm.accept();
		//confirm.dismiss();
		
		String x=driver.findElement(By.id("result")).getText();
		System.out.println(x);

		
	}
	@AfterMethod
	public void quiy() {
		driver.quit();
	}

}
