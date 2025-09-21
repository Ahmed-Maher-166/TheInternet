package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import pages.DynamicControlsPage;
import pages.HomePage;

public class DynamicControlsTest  extends TestBase{
	HomePage homePage ;
	DynamicControlsPage dynamicControlsPage;
  @Test
  public void testDynamicControls() throws InterruptedException {
	  homePage = new HomePage(driver);
	  dynamicControlsPage = new DynamicControlsPage(driver);
	  homePage.clickDynamicControls();
	  Assert.assertEquals(dynamicControlsPage.Btns.get(0).getText(),"Remove");
	  Thread.sleep(3000);
	  dynamicControlsPage.clickAddorRemove();
	  Thread.sleep(5000);
	  Assert.assertEquals(dynamicControlsPage.Btns.get(0).getText(),"Add");
	  Thread.sleep(5000);
	  dynamicControlsPage.clickAddorRemove();
	  Assert.assertTrue(dynamicControlsPage.Btns.get(1).isDisplayed());
	  Assert.assertTrue(dynamicControlsPage.Btns.get(1).isEnabled());
	  dynamicControlsPage.clickEnableorDisEnable();
	  Thread.sleep(6000);
	  Assert.assertTrue(dynamicControlsPage.Btns.get(1).isDisplayed());
	  Assert.assertTrue(dynamicControlsPage.Btns.get(1).isEnabled());
	  dynamicControlsPage.inputTxt();
	  Thread.sleep(3000);
	  dynamicControlsPage.clickEnableorDisEnable();
	  Thread.sleep(6000);
	  Assert.assertTrue(dynamicControlsPage.Btns.get(1).isDisplayed());
	  Assert.assertTrue(dynamicControlsPage.Btns.get(1).isEnabled());
  }
}
