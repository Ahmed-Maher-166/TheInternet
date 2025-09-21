package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;

public class ExitIntentPage extends PageBase{

	public ExitIntentPage(WebDriver driver) {
		super(driver);
		// TODO Auto-generated constructor stub
	}
	 @FindBy(className = "modal")
	    public WebElement model;
	    @FindBy(css = ".modal-footer > p")
	    WebElement CloseBtn;
	    public void closeModel() {
	    	clickWhenClickable(CloseBtn);
	    }
	    public boolean isModalDisplayed() {
	        return model.isDisplayed() && model.getCssValue("display").equals("block");
	    }

	    public void mouseMove() {
	    	Actions    actions = new Actions(driver);
             actions.moveByOffset(200,200).perform();
             
	    }
}
