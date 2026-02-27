package practice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class exm {
	WebDriver driver;
	@BeforeClass
	public void setup() {
		driver=new ChromeDriver();
		driver.get("https://demo.automationtesting.in/Frames.html");
	}
	@Test(priority=1)
	public void simple() {
		driver.switchTo().frame(0);
		driver.findElement(By.xpath("/html/body/section/div/div/div/input")).sendKeys("abc");
		driver.switchTo().defaultContent();
	}
		
		@Test(priority=2)
		public void nested() {
		driver.findElement(By.xpath("/html/body/section/div[1]/div/div/div/div[1]/div/ul/li[2]/a")).click();
		driver.switchTo().frame(1);
		driver.switchTo().frame(0);
		driver.findElement(By.xpath("/html/body/section/div/div/div/input")).sendKeys("efg");
		driver.switchTo().defaultContent();
		driver.switchTo().defaultContent();


	}
	@AfterClass
	public void tearDown() {
		driver.quit();
	}


}
