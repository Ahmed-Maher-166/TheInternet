package pages;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class DynamicallyLoadingPage extends PageBase{

	public DynamicallyLoadingPage(WebDriver driver) {
		super(driver);
	}
	@FindBy(linkText = "Example 1: Element on page that is hidden")
	WebElement firstElement;
	@FindBy(tagName = "Button")
	WebElement startButton;
	@FindBy(xpath = "//*[@id=\"finish\"]/h4")
	public WebElement loadingMessage;
	public void DynamicallyLoading() {
		clickWhenClickable(firstElement);
		clickWhenClickable(startButton);
	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
	    wait.until(ExpectedConditions.visibilityOf(loadingMessage));
	}

}
