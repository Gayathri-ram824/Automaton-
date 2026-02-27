package exam;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class handling_alert {

	public static void main(String[] args) {
		// Trigger an alert, accept/dismiss it, and print the alert text.
		WebDriver driver = new ChromeDriver();
		driver.get("https://the-internet.herokuapp.com/javascript_alerts");
		driver.findElement(By.xpath("//*[@id=\"content\"]/div/ul/li[2]/button")).click();
		
		Alert confirm = driver.switchTo().alert();
		System.out.println(confirm.getText());
		
		confirm.accept(); //accep alert
		//confirm.dismiss();//dismiss alert
		
		String x=driver.findElement(By.id("result")).getText();
		System.out.println(x);//print the text

	}

}
