package demo;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class http_letcode_in_test {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver= new ChromeDriver();
		driver.get("https://letcode.in/test");
		driver.navigate().to("https://letcode.in/radio");
		
		driver.findElement(By.xpath("/html/body/app-root/app-radio/section/div/div/div[1]/div/div/div[1]/div/label[1]")).click();
		
		driver.navigate().back();
		
		driver.navigate().to("https://letcode.in/alert");
		driver.findElement(By.id("accept")).click();
		Alert simplealert =driver.switchTo().alert();
		System.out.println(simplealert.getText());
		simplealert.accept();
		 Thread.sleep(2000);
		driver.findElement(By.id("confirm")).click();
		Alert cfmalrt = driver.switchTo().alert();
		System.out.println(cfmalrt.getText());
		cfmalrt.accept();
		
		driver.findElement(By.id("prompt")).click();
		Alert pmtalt= driver.switchTo().alert();
		pmtalt.sendKeys("Mom");
		pmtalt.accept();
		
		String x=driver.findElement(By.id("myName")).getText();
		System.out.println(x);
		

		
		//driver.findElement(By.xpath("/html/body/app-root/app-test-site/section[2]/div/div/div/div[7]/app-menu/div/footer/a")).click();
		
		//boolean val=driver.findElement(By.xpath("//*[@id=\"notfoo\"]")).isSelected();
		//System.out.println("radio button is selected by default?"+val);
		
	//	boolean val1= driver.findElement(By.xpath("/html/body/app-root/app-radio/section/div/div/div[1]/div/div/div[6]/label[2]/input")).isSelected();
		//System.out.println("The check box is selected bye default?"+val1);


	}

}
