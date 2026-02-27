package demo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class demowork {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.get("https://books.qa.geekywolf.com/");
		
	driver.findElement(By.xpath("/html/body/gb-root/gb-login/div/div/form/div[1]/div/div[1]/input")).sendKeys("abc@gmai.com");

	}

}
