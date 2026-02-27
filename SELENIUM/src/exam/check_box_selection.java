package exam;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class check_box_selection {

	public static void main(String[] args) {
		// Write a script to select a checkbox and verify if it is selected or not.
		WebDriver driver= new ChromeDriver();
		driver.get("https://letcode.in/radio");
		
		driver.findElement(By.xpath("/html/body/app-root/app-radio/section/div/div/div[1]/div/div/div[7]/label[2]/input")).click();//selecting check box
		
		boolean val1= driver.findElement(By.xpath("/html/body/app-root/app-radio/section/div/div/div[1]/div/div/div[7]/label[2]/input")).isSelected();
		System.out.println("The check box is selected bye default?"+val1);//printing the check box is selected or not

	}

}
