package tests;

import org.testng.annotations.Test;
import org.testng.annotations.BeforeTest;

import java.util.concurrent.TimeoutException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterTest;

public class NewTest {
	WebDriver driver =  new ChromeDriver();
	String baseURL = "https://the-internet.herokuapp.com/nested_frames";
	
	@BeforeTest
	public void openBrowser() {
		driver.navigate().to(baseURL);
		driver.manage().window().maximize();
	}
 
	
	@Test
	public void testFrames() throws InterruptedException, TimeoutException {
		Thread.sleep(5000);
		driver.switchTo().frame("frame-top");
		Thread.sleep(5000);

		driver.switchTo().frame("frame-left");
		
		WebElement left = driver.findElement(By.tagName("body"));
		Assert.assertEquals("LEFT", left.getText());
		Thread.sleep(5000);
		
		driver.switchTo().parentFrame();
		Thread.sleep(5000);

		driver.switchTo().frame(2);
		
		WebElement right = driver.findElement(By.tagName("body"));
		Assert.assertEquals("RIGHT", right.getText());
		Thread.sleep(5000);
	
		driver.switchTo().defaultContent();
		
		driver.switchTo().frame("frame-bottom");
		WebElement bottom = driver.findElement(By.tagName("body"));
		
		Assert.assertEquals("BOTTOM", bottom.getText());
	}
	
	@AfterTest
	public void closeBrowser() {
		driver.quit();
	}

}
