package exam;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class drop_down {

	public static void main(String[] args) throws InterruptedException {
		// Select values from a dropdown using:
		//• selectByIndex()
		//• selectByValue()
		//• selectByVisibleText()
		
		WebDriver driver= new ChromeDriver();
		driver.get("https://www.globalsqa.com/demo-site/select-dropdown-menu/");
		
		
		WebElement dpdwn=driver.findElement(By.xpath("//*[@id=\"post-2646\"]/div[2]/div/div/div/p/select"));
		Select select =new Select(dpdwn);
//		select.selectByIndex(5);//selecting by using index number
		//select.selectByContainsVisibleText("Belgium");//selecting using visible text
		select.selectByValue("ARM");//select by using the value
		 Thread.sleep(2000);
		driver.close();

	}

}
