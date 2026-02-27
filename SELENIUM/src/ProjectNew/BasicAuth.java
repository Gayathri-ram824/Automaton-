package ProjectNew;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class BasicAuth {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver= new ChromeDriver();
		driver.get("https://the-internet.herokuapp.com/");
		driver.manage().window().maximize();
		
		driver.findElement(By.linkText("Basic Auth")).click();
		
		Alert prompt=driver.switchTo().alert();
		//System.out.println(prompt.getText());
		
		prompt.sendKeys("admin");
		prompt.accept();

		//String x=driver.findElement(By.id("result")).getText();
	//	System.out.println(x);

	}

}
