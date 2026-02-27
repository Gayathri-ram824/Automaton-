package FinalProject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class DragAndDrop {
	WebDriver driver;

    @BeforeClass
    public void setup() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://demo.automationtesting.in/Static.html");
    }

    @Test
    public void testDragAndDrop() throws InterruptedException {

        // Elements for Drag and Drop
        WebElement angular = driver.findElement(By.id("angular"));
        WebElement mongo = driver.findElement(By.id("mongo"));
        WebElement node = driver.findElement(By.id("node"));
        WebElement dropArea = driver.findElement(By.id("droparea"));

        // Use Actions class
        Actions actions = new Actions(driver);

        // Drag icons to drop area
        actions.dragAndDrop(angular, dropArea).perform();
        actions.dragAndDrop(mongo, dropArea).perform();
        actions.dragAndDrop(node, dropArea).perform();

        Thread.sleep(1000);

        // Verify dropArea is displayed
        Assert.assertTrue(dropArea.isDisplayed(), "Drop area not visible.");
    }

    @AfterClass
    public void tearDown() {
        driver.quit();
    }
}

