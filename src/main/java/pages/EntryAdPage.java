package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class EntryAdPage extends PageBase{

	public EntryAdPage(WebDriver driver) {
		super(driver);
	}
    @FindBy(className = "modal")
    public WebElement model;
    @FindBy(css = ".modal-footer > p")
    WebElement CloseBtn;
    public void closeModel() {
    	clickWhenClickable(CloseBtn);
    }
}
