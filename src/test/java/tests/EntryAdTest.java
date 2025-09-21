package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import pages.HomePage;
import pages.EntryAdPage;
public class EntryAdTest extends TestBase{
	HomePage homePage ;
	EntryAdPage entryAdPage;

  @Test
  public void f() throws InterruptedException {
	  homePage = new HomePage(driver);
      entryAdPage = new EntryAdPage(driver);
      homePage.clickEntryAd();
      Thread.sleep(2500);
      Assert.assertTrue(entryAdPage.model.isDisplayed());
       entryAdPage.closeModel();  
  }
}
