package pages;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

public class PageBase {
	protected WebDriver driver;
  public PageBase(WebDriver driver) {
	  this.driver =driver;
	  PageFactory.initElements(driver,this);
  }
  
  public void alertFunc(String alertTitle) {
	  Alert alert = driver.switchTo().alert();
 	  String alertText = alert.getText();
      Assert.assertEquals(alertText, alertTitle);
      alert.accept();
  } 
  
  public void clickWhenClickable(WebElement element) {
      WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
      wait.until(ExpectedConditions.elementToBeClickable(element)).click();
  }
	public void Scroll(int x , int y) {
		  JavascriptExecutor js = (JavascriptExecutor) driver;
		  js.executeScript("window.scrollBy("+x+","+y+");");
	}
	 
	public void scrollToElement(WebElement element) {
	    ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({behavior: 'smooth', block: 'center'});", element);
	}
}
