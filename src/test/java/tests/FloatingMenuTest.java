package tests;

import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import pages.FloatingMenuPage;
import pages.HomePage;

public class FloatingMenuTest extends TestBase{
	HomePage homePage;
	FloatingMenuPage floatingMenuPage;
	public void loopsection(WebElement webElement) {
		floatingMenuPage.scrollToElement(webElement);
		Assert.assertTrue(floatingMenuPage.menu.isDisplayed());
	}
  @Test
  public void testFloatingMenu() {
    homePage =new HomePage(driver);
    floatingMenuPage = new FloatingMenuPage(driver);
    homePage.clickFloatingMenu();
    for (int i = 1; i <floatingMenuPage.sections.size(); i++) 
    	loopsection(floatingMenuPage.sections.get(i));
    
    
  }
}
