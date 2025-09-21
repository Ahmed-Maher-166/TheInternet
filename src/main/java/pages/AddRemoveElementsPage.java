package pages;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class AddRemoveElementsPage extends PageBase{

	public AddRemoveElementsPage(WebDriver driver) {
		super(driver);
	}
	@FindBy(tagName = "Button")
	WebElement addBtn;
	
	@FindBy(className = "added-manually")
	public List<WebElement> DeleteBtn;
     @FindBy(tagName = "h3")
     public WebElement titleTxt;
     
	public void addElement() {
        clickWhenClickable(addBtn);
	}
	public void DeleteElement(int index) {
		DeleteBtn.get(index).click();
	}

}
