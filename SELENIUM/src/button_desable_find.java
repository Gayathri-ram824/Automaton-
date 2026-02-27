import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class button_desable_find {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver= new ChromeDriver();
		driver.get("https://letcode.in/button");
		Thread.sleep(2000);
		driver.manage().window().maximize();
		
		boolean val= driver.findElement(By.id("home")).isDisplayed();
		System.out.println("go home:"+val);
		
		boolean val1= driver.findElement(By.id("position")).isDisplayed();
		System.out.println("find the colour of button:"+val);
		driver.quit();

	}

}
