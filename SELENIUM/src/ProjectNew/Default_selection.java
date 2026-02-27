package ProjectNew;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Default_selection {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver= new ChromeDriver();
		driver.get("https://the-internet.herokuapp.com/checkboxes");
		driver.manage().window().maximize();
		
		//Default checked or notr?
		boolean val1= driver.findElement(By.xpath("//*[@id=\\\"checkboxes\\\"]/input[1]")).isSelected();
	    System.out.println("The check box is selected bye default?"+val1);
				
		boolean val2= driver.findElement(By.xpath("//*[@id=\\\"checkboxes\\\"]/input[2]")).isSelected();
		System.out.println("The check box is selected bye default?"+val2);

	}

}
