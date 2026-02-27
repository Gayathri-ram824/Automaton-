package exam;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Explicite_wait {

	public static void main(String[] args) {
		// Wait until an element becomes clickable, then perform an action.
		
		WebDriver driver= new ChromeDriver();
		driver.get("https://the-internet.herokuapp.com/dynamic_controls");
		driver.manage().window().maximize();
		WebElement ele=driver.findElement(By.xpath("//*[@id=\"input-example\"]/button"));
		ele.click();
		
		WebElement txtmsg= new WebDriverWait(driver, Duration.ofSeconds(10)).until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id=\"input-example\"]/button  ")));
		
		System.out.println("Text is:"+txtmsg.getText());
		
		WebElement msg=driver.findElement(By.xpath("//*[@id=\"message\"]"));
		String s = msg.getText();
		System.out.println(s);

	}

}
