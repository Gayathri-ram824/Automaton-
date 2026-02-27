package exam;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class mouse_Actions {

	public static void main(String[] args) throws InterruptedException {
		//Perform hover, right-click, or drag-and-drop using Actions class.
		
		//mousehover
		WebDriver driver= new ChromeDriver();
		driver.get("https://www.ebay.com/");
		driver.manage().window().maximize();
		WebElement ele= driver.findElement(By.xpath("//*[@id=\"vl-flyout-nav\"]/ul/li[3]/a"));
		Actions action = new Actions(driver);
		action.moveToElement(ele).perform();
		Thread.sleep(3000);
		
		//drag-and-drop
		driver.navigate().to("https://jqueryui.com/droppable/");
		driver.switchTo().frame(driver.findElement(By.xpath("//*[@id=\"content\"]/iframe")));
		WebElement source = driver.findElement(By.id("draggable"));
		WebElement target = driver.findElement(By.id("droppable"));
				
		Actions action1 = new Actions(driver);
		action1.dragAndDrop(source, target).perform();
		Thread.sleep(3000);
		driver.switchTo().defaultContent();

//right click
		driver.navigate().to("https://demo.guru99.com/test/block.html");		
		Actions act = new Actions(driver);
		
		WebElement Rclick=driver.findElement(By.xpath("/html/body/a/div/span"));
		act.contextClick(Rclick).perform();
		Thread.sleep(3000);
		
		

	}

}
