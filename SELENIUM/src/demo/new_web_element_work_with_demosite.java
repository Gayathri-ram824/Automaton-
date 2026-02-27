package demo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;


public class new_web_element_work_with_demosite {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver= new ChromeDriver();
		driver.get("https://qavbox.github.io/demo/signup/?uname=&datafile=&sgender=select&commit=Submit");
		
		driver.findElement(By.xpath("//*[@id=\"username\"]")).sendKeys("Gayathri");
		driver.findElement(By.xpath("//*[@id=\"email\"]")).sendKeys("abc@gmail.com");
		driver.findElement(By.xpath("//*[@id=\"tel\"]")).sendKeys("8281789572");


		
		WebElement drpdwn=driver.findElement(By.xpath("//*[@id=\"container\"]/div[7]/select"));
		Select select= new Select(drpdwn);
		select.selectByVisibleText("Female");
		
		WebElement dpdn=driver.findElement(By.xpath("//*[@id=\"tools\"]"));
		Select select1=new Select(dpdn);
		select1.selectByValue("Webdriverio");
		
		driver.findElement(By.xpath("//*[@id=\"container\"]/div[8]/input[2]")).click();
		driver.findElement(By.xpath("//*[@id=\"ip\"]")).click();
		driver.findElement(By.xpath("/html/body/form/fieldset/div/div/div[9]/input[1]")).click();
		driver.findElement(By.xpath("/html/body/form/fieldset/div/div/div[9]/input[6]")).click();

		
		//driver.findElement(By.id("ip")).click();

		//driver.findElement(By.xpath("//*[@id=\"submit\"]")).click();



	}

}
