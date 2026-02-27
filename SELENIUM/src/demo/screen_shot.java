package demo;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class screen_shot {

	public static void main(String[] args) throws IOException {
		// Take a screenshot when a test fails.
		WebDriver driver= new FirefoxDriver();
		driver.get("https://www.facebook.com/");
		File source = ((FirefoxDriver)driver).getFullPageScreenshotAs(OutputType.FILE);
		File Desti=new File("./fullsis/page.png");
		FileUtils.copyFile(source, Desti);
		driver.close();
	}

}
