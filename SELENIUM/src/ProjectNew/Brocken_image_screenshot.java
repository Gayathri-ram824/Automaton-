package ProjectNew;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Brocken_image_screenshot {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
		WebDriver driver= new ChromeDriver();
		driver.get("https://the-internet.herokuapp.com/");
		driver.manage().window().maximize();
		
		driver.findElement(By.linkText("Broken Images")).click();
		
		WebElement img = driver.findElement(By.xpath("//*[@id=\"content\"]/div"));
		File source = img.getScreenshotAs(OutputType.FILE);
		File destination=new File("./Demo/project.png");
		FileUtils.copyFile(source, destination);
		
		driver.close();


	}

}
