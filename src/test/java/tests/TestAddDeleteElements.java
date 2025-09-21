package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import pages.AddRemoveElementsPage;
import pages.HomePage;

public class TestAddDeleteElements extends TestBase{
	HomePage homePage ;
	AddRemoveElementsPage addRemoveElements ;
  @Test
  public void testAddDeleteEelemnts() throws InterruptedException {
	  homePage = new HomePage(driver);
      addRemoveElements = new AddRemoveElementsPage(driver);
	  Thread.sleep(3000);
	  homePage.clickAdd_Remove_Elements();
	  Thread.sleep(3000);
	  Assert.assertTrue(addRemoveElements.titleTxt.isDisplayed());
	  addRemoveElements.addElement();
	  Thread.sleep(3000);
	  addRemoveElements.addElement();
	  Thread.sleep(3000);
	  addRemoveElements.addElement();
	  Thread.sleep(3000);
	  addRemoveElements.DeleteElement(2);
	  addRemoveElements.DeleteElement(1);
	  addRemoveElements.DeleteElement(0);

  }
}
