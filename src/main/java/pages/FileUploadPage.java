package pages;

import java.awt.Robot;
import java.awt.Toolkit;
import java.awt.AWTException;
import java.awt.Desktop.Action;
import java.awt.datatransfer.StringSelection;
import java.awt.event.KeyEvent;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;

public class FileUploadPage extends PageBase{

	public FileUploadPage(WebDriver driver) {
		super(driver);
	}
    @FindBy(id = "file-upload")
    WebElement fileUploadBtn;
    @FindBy(id = "drag-drop-upload")
    WebElement dragDropUploadDiv;
    
    public void fileUpload() {

       	Actions builder = new  Actions(driver);
    	builder.click(fileUploadBtn);
    }
    public void dragDropUploadD() {
    	Actions builder = new  Actions(driver);
    	builder.click(dragDropUploadDiv);
    }
    public void printPath() throws AWTException {
		String filePath = System.getProperty("user.dir")+"\\src\\main\\java\\images\\Cr7.webp";
    	StringSelection selection = new StringSelection(filePath);
		Toolkit.getDefaultToolkit().getSystemClipboard().setContents(selection, null);
        Robot robot = new Robot();		
		robot.delay(2000);
		robot.keyPress(KeyEvent.VK_CONTROL);
		robot.keyPress(KeyEvent.VK_V);
		
		robot.keyRelease(KeyEvent.VK_CONTROL);
		robot.keyRelease(KeyEvent.VK_V);
		
		robot.delay(2000);
		robot.keyPress(KeyEvent.VK_ENTER);
		robot.keyRelease(KeyEvent.VK_ENTER);
		
    }
}
