package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class DropdownListPage extends PageBase{

	public DropdownListPage(WebDriver driver) {
		super(driver);
	}
	
	@FindBy(id = "dropdown")
	public WebElement dropdown;
	

}
