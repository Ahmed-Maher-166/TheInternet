package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import pages.CheckboxPage;
import pages.HomePage;

public class checkboxTest extends TestBase{
	HomePage homePage ;
	CheckboxPage checkboxPage;

	@Test
  public void testcheckbox() throws InterruptedException {
		  homePage = new HomePage(driver);
		  checkboxPage = new CheckboxPage(driver);
		  Thread.sleep(3000);
		  homePage.clickCheckboxes();
		  Thread.sleep(3000);
		  checkboxPage.checkbocClick(0);
		  Thread.sleep(3000);
		  Assert.assertTrue(checkboxPage.checkbox.get(1).isSelected());
  }
}
