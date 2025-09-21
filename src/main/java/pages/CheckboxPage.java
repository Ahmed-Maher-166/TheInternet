package pages;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;

public class CheckboxPage extends PageBase{

	public CheckboxPage(WebDriver driver) {
		super(driver);
		// TODO Auto-generated constructor stub
	}
	@FindBy(tagName = "input")
	 public List<WebElement> checkbox;
	public void checkbocClick(int index) {
		checkbox.get(index).click();
//		Actions bulide = new Actions(driver);
//		bulide.click(checkbox.get(index)).perform();
	}

}
