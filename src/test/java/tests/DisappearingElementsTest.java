package tests;

import org.testng.annotations.Test;

import pages.DisappearingElementsPage;
import pages.HomePage;

public class DisappearingElementsTest extends TestBase{
  
	HomePage homePage ;
    DisappearingElementsPage disappearingElementsPage;
    
    public void NavigatePages(String Name) throws InterruptedException {
    	Thread.sleep(1500);
    	disappearingElementsPage.ClickButt(Name);
    	Thread.sleep(1200); 
    	disappearingElementsPage.navigateToPage();
    }
	@Test
  public void testDisappearingElements() throws InterruptedException {
		
	homePage = new HomePage(driver);
    disappearingElementsPage = new DisappearingElementsPage(driver);
	homePage.clickDisappearingElements();
	 String currentWindowId = driver.getWindowHandle();
	NavigatePages("Portfolio");
	NavigatePages("Contact Us");
	NavigatePages("About");
	NavigatePages("Home");
	
	
	
  }
}
