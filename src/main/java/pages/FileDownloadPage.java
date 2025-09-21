package pages;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class FileDownloadPage extends PageBase{

	public FileDownloadPage(WebDriver driver) {
		super(driver);
	}
    @FindBy(xpath = "//a[contains(@href, '.txt') or contains(@href, '.pdf')]")
     List<WebElement> links;
     public void clicklinks() {
    	 for (int i = 1; i < links.size(); i++) 
			clickWhenClickable(links.get(i));	
     }
}
