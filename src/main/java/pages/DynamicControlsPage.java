package pages;



import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;


public class DynamicControlsPage extends PageBase{

	public DynamicControlsPage(WebDriver driver) {
		super(driver);
	}
	@FindBy(tagName = "button")
    public List<WebElement> Btns;
	@FindBy(tagName = "input")
	List<WebElement> inputTxt;
	public void clickAddorRemove() {
		clickWhenClickable(Btns.get(0));
	}
	public void clickEnableorDisEnable() {
		clickWhenClickable(Btns.get(1));
	}
	public void inputTxt() {
		inputTxt.get(1).sendKeys("Ahmed Maher");
	}

}
