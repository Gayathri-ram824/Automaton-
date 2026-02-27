package exam;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class handilingFrame {

	public static void main(String[] args) {
		// Switch into a frame, perform some actions, then switch back to the main page.
		WebDriver driver=new ChromeDriver();
		driver.get("https://ui.vision/demo/webtest/frames/");
		driver.manage().window().maximize();
		
		//Frame1
		driver.switchTo().frame(0);
        driver.findElement(By.xpath("//*[@id=\"id1\"]/div/input")).sendKeys("abc");
		driver.switchTo().defaultContent();
		
		//Frame3--Nested frame
		driver.switchTo().frame(2);
		driver.findElement(By.xpath("//*[@id=\"id3\"]/div/input")).sendKeys("jklmop");		
		driver.switchTo().frame(driver.findElement(By.xpath("/html/body/center/iframe")));
		driver.findElement(By.xpath("//*[@id=\"i6\"]/div[3]/div")).click();
		driver.findElement(By.xpath("//*[@id=\"mG61Hd\"]/div[2]/div[1]/div[3]/div[1]/div[1]/div/span")).click();
		driver.switchTo().defaultContent();

	}

}
