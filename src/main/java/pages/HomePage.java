package pages;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class HomePage extends PageBase{

	public HomePage(WebDriver driver) {
		super(driver);
	}
	
	@FindBy(linkText = "Add/Remove Elements")
	WebElement addRemoveElementsBtn ;
	@FindBy(linkText = "Checkboxes")
	WebElement CheckboxesBtn ;
	@FindBy(linkText = "Basic Auth")
	WebElement basicAuthBtn ;	
	@FindBy(linkText = "Context Menu")
	WebElement contextMenuBtn ;
	@FindBy(linkText = "Disappearing Elements")
	WebElement DisappearingElementsBtn ;
    @FindBy(linkText = "Dropdown")
	WebElement DropdownBtn ;
    @FindBy(linkText = "Drag and Drop")
 	WebElement dragAndDropBtn ;
   @FindBy(linkText = "Dynamic Content")
    WebElement DynamicContentBtn;
   @FindBy(linkText = "Dynamic Controls")
   WebElement DynamicControlsBtn;
   @FindBy(linkText = "Dynamic Loading")
   WebElement DynamicLoadingBtn;
   @FindBy(linkText = "Entry Ad")
   WebElement  EntryAdBtn;
   @FindBy(linkText = "Exit Intent")
   WebElement exitIntentBtn;
   @FindBy(linkText = "File Upload")
   WebElement FileUploadBtn;
   @FindBy(linkText = "File Download")
   WebElement FileDownloadBtn;
    @FindBy(linkText = "Floating Menu")
    WebElement FloatingMenuBtn;
    @FindBy(linkText = "Form Authentication")
    WebElement LoginBtn;
    
	public void clickAdd_Remove_Elements() {
	        clickWhenClickable(addRemoveElementsBtn);
	}

	public void clickCheckboxes() {
	        clickWhenClickable(CheckboxesBtn);
	}
	public void clickBasicAuth() {
	        clickWhenClickable(basicAuthBtn);
	}	
	public void clickContextMenu() {
	        clickWhenClickable(contextMenuBtn);
	}
	public void clickDisappearingElements() {
	        clickWhenClickable(DisappearingElementsBtn);
	}
    public void clickDropdown() {
	   clickWhenClickable(DropdownBtn);
   }
    public void clickdragAndDrop() {
	   clickWhenClickable(dragAndDropBtn);
   }
    public void clickDynamicContent() {
        clickWhenClickable(DynamicContentBtn);
   }
    public void clickDynamicControls() {
        clickWhenClickable(DynamicControlsBtn);
   }
    public void clickDynamicLoading() {
        clickWhenClickable(DynamicLoadingBtn);
   }
    public void clickEntryAd() {
        clickWhenClickable(EntryAdBtn);
   }
    public void clickExitIntent() {
        clickWhenClickable(exitIntentBtn);
   }
    public void clickFileUpload() {
        clickWhenClickable(FileUploadBtn);
   }
    public void clickFileDownload() {
        clickWhenClickable(FileDownloadBtn);
   }
    public void clickFloatingMenu() {
        clickWhenClickable(FloatingMenuBtn);
   }
    public void clickLogin() {
        clickWhenClickable(LoginBtn);
   }
}
