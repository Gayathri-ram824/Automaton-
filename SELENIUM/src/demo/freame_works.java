package demo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class freame_works {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.get("https://ui.vision/demo/webtest/frames/");
		driver.manage().window().maximize();
		
		//Frame1
		driver.switchTo().frame(0);
        driver.findElement(By.xpath("//*[@id=\"id1\"]/div/input")).sendKeys("abc");
		driver.switchTo().defaultContent();
		//Frame2
		driver.switchTo().frame(1);
        driver.findElement(By.xpath("//*[@id=\"id2\"]/div/input")).sendKeys("def");
		driver.switchTo().defaultContent();
		//Frame4
		driver.switchTo().frame(3);
        driver.findElement(By.xpath("//*[@id=\"id4\"]/div/input")).sendKeys("ghi");
		driver.switchTo().defaultContent();
		
		//Frame3
		driver.switchTo().frame(2);
        driver.findElement(By.xpath("//*[@id=\"id3\"]/div/input")).sendKeys("jklmop");		
		driver.switchTo().frame(driver.findElement(By.xpath("/html/body/center/iframe")));
		driver.findElement(By.xpath("//*[@id=\"i6\"]/div[3]/div")).click();
		driver.findElement(By.xpath("//*[@id=\"mG61Hd\"]/div[2]/div[1]/div[3]/div[1]/div[1]/div/span")).click();
		driver.switchTo().defaultContent();



		//driver.switchTo().frame("name3");
		//driver.switchTo().frame(driver.findElement(By.xpath("driver.switchTo().frame(driver.findElement(By.xpath(\"//*[@id=\\\"content\\\"]/iframe\")));")));
		//Thread.sleep(2000);
        

	}

}
