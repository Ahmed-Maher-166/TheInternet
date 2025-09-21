package tests;

import org.testng.annotations.Test;
import org.testng.annotations.BeforeTest;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;

public class TestBase {
	WebDriver driver ;
	String baseUrl = "https://the-internet.herokuapp.com/";

  @BeforeTest
  public void beforeTest() {
	  driver = new ChromeDriver();
	  driver.manage().window().maximize();
	  driver.navigate().to(baseUrl);
  }

  @AfterTest
  public void afterTest() {
	  driver.quit();
  }
//LambdaTest.txt
}
