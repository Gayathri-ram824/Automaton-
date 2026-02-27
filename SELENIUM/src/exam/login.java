package exam;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class login {

	public static void main(String[] args) {
		// Open a login page, enter username & password, click login, and verify success message
		WebDriver driver =new ChromeDriver();
		driver.get("https://www.facebook.com/");
		driver.manage().window().maximize();
		
		 driver.findElement(By.xpath("//*[@id=\"email\"]")).sendKeys("abc@gmail.com");
		 driver.findElement(By.xpath("//*[@id=\"pass\"]")).sendKeys("abc@123");
		 driver.findElement(By.id("u_0_5_i4")).click();

	}

}
