package demo;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class work_automationtesting {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver= new ChromeDriver();
		driver.get("https://demo.automationtesting.in/Register.html");
		driver.findElement(By.xpath("//*[@id=\"basicBootstrapForm\"]/div[1]/div[2]/input")).sendKeys("adcdefg");
		driver.findElement(By.xpath("//*[@id=\"basicBootstrapForm\"]/div[2]/div/textarea")).sendKeys("jsjiadcdefg");
		driver.findElement(By.xpath("//*[@id=\"eid\"]/input")).sendKeys("abc@gmail.com");
		driver.findElement(By.xpath("//*[@id=\"basicBootstrapForm\"]/div[4]/div/input")).sendKeys("458555885");
		//Thread.sleep(2000);
		driver.findElement(By.xpath("//*[@id=\"basicBootstrapForm\"]/div[5]/div/label[2]/input")).click();
		driver.findElement(By.xpath("//*[@id=\"checkbox1\"]")).click();
		
		WebElement dpdn=driver.findElement(By.xpath("//*[@id=\"yearbox\"]"));
		Select select1=new Select(dpdn);
		select1.selectByValue("1918");
		
		
		WebElement dpdn1=driver.findElement(By.xpath("//*[@id=\"basicBootstrapForm\"]/div[11]/div[2]/select"));
		Select select11=new Select(dpdn1);
		select11.selectByValue("March");
		
		Thread.sleep(2000);


		
		driver.navigate().to("https://demo.automationtesting.in/Windows.html");
		driver.findElement(By.xpath("//*[@id=\"Tabbed\"]/a/button")).click();
		String parent=driver.getWindowHandle();
		driver.switchTo().window(parent);
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(26));
		driver.navigate().to("https://demo.automationtesting.in/Datepicker.html");
		
		driver.findElement(By.id("datepicker1")).click();
		driver.findElement(By.xpath("//*[@id=\"ui-datepicker-div\"]/table/tbody/tr[3]/td[6]/a")).click();
		
		
		
		
		
		
		
		WebElement datepi = driver.findElement(By.xpath("//*[@id=\"datepicker2\"]"));
		datepi.click();
		WebElement mon = driver.findElement(By.xpath("/html/body/div[2]/div/div[2]/div/div/select[1]"));
		Select x1= new Select(mon);
		x1.selectByVisibleText("March");
		
		WebElement yr = driver.findElement(By.xpath("/html/body/div[2]/div/div[2]/div/div/select[2]"));
		Select x2= new Select(yr);
		x2.selectByVisibleText("2022");
		
		driver.findElement(By.xpath("/html/body/div[2]/div/div[2]/div/table/tbody/tr[2]/td[5]/a")).click();


		
		
		
		
		

	}

}
