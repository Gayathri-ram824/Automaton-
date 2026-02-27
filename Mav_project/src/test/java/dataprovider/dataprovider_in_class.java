package dataprovider;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class dataprovider_in_class {
	@Test(dataProvider="credentials")
	public void loginfun(String emailpicker,String pwdpicker) {
		WebDriver driver= new ChromeDriver();
		driver.get("https://www.facebook.com/");
		driver.findElement(By.id("email")).sendKeys(emailpicker);
		driver.findElement(By.id("pass")).sendKeys(pwdpicker);
		driver.findElement(By.name("login")).click();

	}
	@DataProvider(name="credentials")
	public Object[][] testdata(){
		Object[][] input = new Object[3][2];
		input[0][0]="test1mail.com";
		input[0][1]="test1";
		input[1][0]="test2mail.com";
		input[1][1]="test2";
		input[2][0]="test3mail.com";
		input[2][1]="test3";
		return input;


	}

}
