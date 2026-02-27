package ProjectNew;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class AorB_Test_Variation_1 {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver= new ChromeDriver();
		driver.get("https://the-internet.herokuapp.com/");
		driver.manage().window().maximize();
		
		driver.findElement(By.linkText("A/B Testing")).click();
		Thread.sleep(2000);
		driver.findElement(By.linkText("Elemental Selenium")).click();
		Thread.sleep(2000);
        String parent=driver.getWindowHandle();
		driver.switchTo().window(parent);
		driver.navigate().back();
		driver.quit();


		

		//Thread.sleep(2000);
	//	driver.findElement(by.i)
		//button[contains(text(), 'Take me to the tips')]
		//button[contains(text(), 'Take me to the tips')]
		//button[contains(@class, 'button--primary')]




		

	}

}
