package pages;

import org.openqa.selenium.Alert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.testng.Assert;

public class ContextMenuPage extends PageBase{

	public ContextMenuPage(WebDriver driver) {
		super(driver);
	}
     @FindBy(id = "hot-spot")
     WebElement hotSpot;
     public void ContextMenu() {
    	Actions actions = new Actions(driver);
        actions.contextClick(hotSpot).perform();
   		
     }
}
