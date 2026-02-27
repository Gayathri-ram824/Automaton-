package com.selenium;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class Screenshotfullpage {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
		WebDriver driver= new FirefoxDriver();
		driver.get("https://www.facebook.com/");
		File source = ((FirefoxDriver)driver).getFullPageScreenshotAs(OutputType.FILE);
		File Desti=new File("./fullss/page.png");
		FileUtils.copyFile(source, Desti);
		driver.close();
	}

}
