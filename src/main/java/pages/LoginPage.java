package pages;

import org.openqa.selenium.Alert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoginPage extends PageBase{

	public LoginPage(WebDriver driver) {
		super(driver);
	}
	@FindBy(id = "username")
	WebElement usernameTxt;
	@FindBy(id = "password")
	WebElement passwordTxt;
	@FindBy(tagName = "Button")
	WebElement submitBtn;
      public void EnterDataForLogin(String Name,String password) {
  		usernameTxt.sendKeys(Name);
  		passwordTxt.sendKeys(password);
      }   
      public void submit() {
    	   clickWhenClickable(submitBtn);
      }
}
