package com.works;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class freme_work {
    WebDriver driver;
	 @BeforeMethod
	    public void setUp() {
	        // Initialize ChromeDriver
	        driver = new ChromeDriver();
	        driver.manage().window().maximize();
	        driver.get("https://ui.vision/demo/webtest/frames/");

	    }
	  @Test(priority=1)
	    public void handleFramesTest1() throws InterruptedException {
	     // Frame 1
	        driver.switchTo().frame(0);
	        driver.findElement(By.xpath("//*[@id=\"id1\"]/div/input")).sendKeys("abc");
	        driver.switchTo().defaultContent();

	        
	  }
	  @Test(priority=2)
	    public void handleFramesTest2() throws InterruptedException {
		// Frame 2
	        driver.switchTo().frame(1);
	        driver.findElement(By.xpath("//*[@id=\"id2\"]/div/input")).sendKeys("def");
	        driver.switchTo().defaultContent();
	  }
	  @Test(priority = 3)
	    public void frame4Test() {
	        driver.switchTo().frame(3);
	        driver.findElement(By.xpath("//*[@id='id4']/div/input")).sendKeys("ghi");
	        driver.switchTo().defaultContent();
	  }
	  @Test(priority = 4)
	    public void frame3WithNestedFrameTest() {
	        driver.switchTo().frame(2);
	        driver.findElement(By.xpath("//*[@id='id3']/div/input")).sendKeys("jklmop");

	        // Switch to nested iframe
	        driver.switchTo().frame(driver.findElement(By.xpath("/html/body/center/iframe")));
	        driver.findElement(By.xpath("//*[@id='i6']/div[3]/div")).click();
	        driver.findElement(By.xpath("//*[@id='mG61Hd']/div[2]/div[1]/div[3]/div[1]/div[1]/div/span")).click();
	        driver.switchTo().defaultContent();
	  }
	  @AfterClass
	    public void tearDown() {
	        driver.quit();
	    }


}
