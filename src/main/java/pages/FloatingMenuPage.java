package pages;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class FloatingMenuPage extends PageBase{

	public FloatingMenuPage(WebDriver driver) {
		super(driver);
	}
	@FindBy(id = "menu")
	public WebElement menu;
	@FindBy(tagName = "p")
	public List<WebElement> sections;
	
	

}
