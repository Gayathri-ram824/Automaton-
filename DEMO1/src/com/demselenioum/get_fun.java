package com.demselenioum;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class get_fun {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriverManager.chromedriver().setup();//setuping browser
		WebDriver driver=new ChromeDriver();//object creation
		driver.get("https://www.facebook.com/r.php?entry_point=login");

	}

}
