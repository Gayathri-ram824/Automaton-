package exam;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class Screenshot_testfail {

	public static void main(String[] args) throws IOException {
		// Take a screenshot when a test fails.
				WebDriver driver= new FirefoxDriver();
				driver.get("https://www.facebook.com/");
				
				driver.findElement(By.xpath("//*[@id=\"email\"]")).sendKeys("abc@gmail.com");
				driver.findElement(By.xpath("//*[@id=\"pass\"]")).sendKeys("abc@123");
				driver.findElement(By.id("u_0_5_i4")).click();
				
				File source = ((FirefoxDriver)driver).getFullPageScreenshotAs(OutputType.FILE);
				File Desti=new File("./fullysis/page.png");
				FileUtils.copyFile(source, Desti);
				driver.close();

	}

}
