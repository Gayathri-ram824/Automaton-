package demo;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class testautomationpractice_blogspot_work {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method 
		WebDriver driver= new ChromeDriver();
		driver.get("http://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();
		String title=driver.getTitle();
		System.out.println("Title is:"+title);
		
		
		String header=driver.findElement(By.xpath("//*[@id=\"Blog1\"]/div[1]/div/div/div/div/h3")).getText();
		System.out.println("Header is:"+header);
		
		driver.findElement(By.xpath("//*[@id=\"name\"]")).sendKeys("abc");
		driver.findElement(By.xpath("//*[@id=\"email\"]")).sendKeys("abc@gmail.com");
		driver.findElement(By.xpath("//*[@id=\"phone\"]")).sendKeys("9037208167");
		driver.findElement(By.xpath("//*[@id=\"textarea\"]")).sendKeys("TVM");
		
		driver.findElement(By.xpath("//*[@id=\"female\"]")).click();
		
		driver.findElement(By.xpath("//*[@id=\"alertBtn\"]")).click();
		Thread.sleep(2000);
		Alert simplealrt=driver.switchTo().alert();
		System.out.println(simplealrt.getText());
		simplealrt.accept();
		
		driver.findElement(By.xpath("//*[@id=\"confirmBtn\"]")).click();
		Thread.sleep(2000);
		Alert cnfmalt= driver.switchTo().alert();
		System.out.println(cnfmalt.getText());
		//cnfmalt.accept();
		cnfmalt.dismiss();
		
		WebElement ele = driver.findElement(By.id("demo"));
		System.out.println(ele.getText());
		
		driver.findElement(By.id("promptBtn")).click();
		Thread.sleep(2000);
		Alert prmt=driver.switchTo().alert();
		System.out.println(prmt.getText());
		Thread.sleep(2000);
		prmt.sendKeys("yyy");
		prmt.accept();
		
		WebElement ele1 = driver.findElement(By.id("demo"));
		System.out.println(ele1.getText());
		
		//driver.findElement(By.xpath("//*[@id=\"HTML4\"]/div[1]/button")).click();
	   // driver.switchTo().window("http://testautomationpractice.blogspot.com/");
		Thread.sleep(2000);
		
		driver.findElement(By.xpath("//*[@id=\"tuesday\"]")).click();
		driver.findElement(By.id("wednesday")).click();
		
		WebElement dp=driver.findElement(By.id("country"));
		Select select=new Select(dp);
		select.selectByValue("canada");
		
		//driver.findElement(By.xpath("//*[@id=\"post-body-1307673142697428135\"]/div[6]")).click();
		
		WebElement dp1= driver.findElement(By.id("colors"));
		Select select1=new Select(dp1);
		select1.selectByValue("yellow");
		
		
		WebElement dp2= driver.findElement(By.id("animals"));
		Select select2=new Select(dp2);
		select2.selectByValue("dog");
		
		WebElement upload=driver.findElement(By.id("singleFileInput"));
		upload.sendKeys("C:\\Users\\gayathri.r\\Pictures\\Screenshots\\Confirmation popup 2023-09-28 131238.png");
		
		WebElement mul=driver.findElement(By.id("multipleFilesInput"));
		mul.sendKeys("C:\\\\Users\\\\gayathri.r\\\\Pictures\\\\Screenshots\\\\Confirmation popup 2023-09-28 131238.png");
		mul.sendKeys("C:\\Users\\gayathri.r\\Pictures\\Screenshots\\Screenshot (1).png");
		
		driver.findElement(By.xpath("//*[@id=\"productTable\"]/tbody/tr[1]/td[4]/input")).click();
		driver.findElement(By.xpath("//*[@id=\"pagination\"]/li[2]")).click();
		driver.findElement(By.xpath("//*[@id=\"productTable\"]/tbody/tr[2]/td[4]/input")).click();
		
		driver.findElement(By.xpath("//*[@id=\"input1\"]")).sendKeys("abc");
		driver.findElement(By.id("btn1")).click();
		
		
		driver.findElement(By.linkText("Blog")).click();
		Thread.sleep(2000);
		driver.navigate().back();
		
		

		

		






	}

}
