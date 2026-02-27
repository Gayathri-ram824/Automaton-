package com.selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Action_Double_click_and_right_click {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.get("https://demo.guru99.com/test/block.html");
		
		Actions act = new Actions(driver);
		
		WebElement DClick=driver.findElement(By.xpath("/html/body/p[1]/a"));
		act.doubleClick(DClick).perform();
		Thread.sleep(2000);

		driver.navigate().back();
		Thread.sleep(2000);
		WebElement Rclick=driver.findElement(By.xpath("/html/body/a/div/span"));
		act.contextClick(Rclick).perform();
		
		

	}

}
