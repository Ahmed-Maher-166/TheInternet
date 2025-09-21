package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class DynamicContentPage extends PageBase{

	public DynamicContentPage(WebDriver driver) {
		super(driver);
	}
	@FindBy(linkText = "click here")
	WebElement dynamicContentBtn;
	@FindBy(xpath = "//*[@id=\"content\"]/div[3]/div[2]")
	public WebElement dynamicContent;

	public void dynamicContentClick() {
		clickWhenClickable(dynamicContentBtn);
	}
	

}
