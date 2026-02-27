package exam;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class title {

	public static void main(String[] args) {
		// Write a script to open Google and verify that the title contains "Google".
		
		WebDriver driver =new ChromeDriver();
		driver.get("https://www.google.com/");
		
		String val=driver.getTitle();
		System.out.println(val);

	}

}
