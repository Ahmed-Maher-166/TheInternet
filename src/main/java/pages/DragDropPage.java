package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;

public class DragDropPage extends PageBase{

	public DragDropPage(WebDriver driver) {
		super(driver);
	}
	@FindBy(id = "column-a")
	WebElement firstElement;
	@FindBy(id = "column-b")
	WebElement secondElement;
	   Actions actions = new Actions(driver);   

    public void dragDropAToB()  {
           actions.dragAndDrop(firstElement, secondElement).perform();
    }
    public void dragDropBToA()  {
        actions.dragAndDrop(secondElement,firstElement).perform();
 }  
}
