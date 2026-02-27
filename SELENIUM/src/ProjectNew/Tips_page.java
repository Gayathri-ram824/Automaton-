package ProjectNew;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Tips_page {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver= new ChromeDriver();
		driver.get("https://elementalselenium.com/");
		driver.manage().window().maximize();
		
		driver.findElement(By.xpath("/html/body/div/div[2]/main/div/div/div/div/div/a/button")).click();
		driver.findElement(By.linkText("72 - How To Run Your Tests Headlessly with Chrome")).click();
		Thread.sleep(2000);
		driver.navigate().back();
		driver.findElement(By.linkText("72 - How To Run Your Tests Headlessly with Chrome")).click();
		Thread.sleep(2000);
		driver.navigate().back();
		driver.quit();

	}

}
