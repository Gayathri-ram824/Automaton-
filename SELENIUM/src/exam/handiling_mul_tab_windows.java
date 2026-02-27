package exam;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;

public class handiling_mul_tab_windows {

	public static void main(String[] args) throws InterruptedException {
		// Click on a link that opens in a new window, switch to it, get the title, and close it.
		WebDriver driver= new ChromeDriver();
		driver.get("https://www.flipkart.com/");
		driver.manage().window().maximize();
		Thread.sleep(2000);
		driver.switchTo().newWindow(WindowType.TAB);
		driver.get("https://www.saucedemo.com/v1/");//open a new tab 
		Thread.sleep(2000);
		String val=driver.getTitle();//title printing
		System.out.println(val);

		driver.close(); //for closing the recent tab
		Thread.sleep(2000);

		driver.quit();//for closing all tabs
		
		
		
		
				
		

	}

}
