package pages;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class DisappearingElementsPage extends PageBase{

	public DisappearingElementsPage(WebDriver driver) {
		super(driver);
		// TODO Auto-generated constructor stub
	}
	
	@FindBy(linkText = "Portfolio")
	public WebElement PortfolioBtn;
	@FindBy(linkText = "Contact Us")
	public WebElement ContactUsBtn;
	@FindBy(linkText = "About")
	public WebElement AboutBtn;	
	@FindBy(linkText = "Home")
	public WebElement HomeBtn;	
 
	public void ClickButt(String ele) {
		switch(ele){
			case "Home":
				clickWhenClickable(HomeBtn);	
				break;
			case "About":
				clickWhenClickable(AboutBtn);	
				break;	
			case "ContactUs":
				 clickWhenClickable(ContactUsBtn);	
					break;	

			case "Portfolio":
				 clickWhenClickable(PortfolioBtn);	
				break;
				
		}
	}
	public void HomeClick() {
		 clickWhenClickable(HomeBtn);	
		}
	public void AboutClick() {
		 clickWhenClickable(AboutBtn);	
		}
	public void ContactUsClick() {
		 clickWhenClickable(ContactUsBtn);	
		}
	public void PortfolioClick() {
		 clickWhenClickable(PortfolioBtn);	
		}	
	
	public void navigateToPage() {
		driver.navigate().to("https://the-internet.herokuapp.com/disappearing_elements");

	}
	}


