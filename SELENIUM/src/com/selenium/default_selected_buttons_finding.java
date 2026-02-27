package com.selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class default_selected_buttons_finding {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver= new ChromeDriver();
		driver.get("https://letcode.in/radio");
		
		boolean val=driver.findElement(By.xpath("//*[@id=\"notfoo\"]")).isSelected();
		System.out.println("radio button is selected by default?"+val);
		
		boolean val1= driver.findElement(By.xpath("/html/body/app-root/app-radio/section/div/div/div[1]/div/div/div[6]/label[2]/input")).isSelected();
		System.out.println("The check box is selected bye default?"+val1);

	}

}
