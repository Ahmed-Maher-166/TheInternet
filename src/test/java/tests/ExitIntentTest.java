package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import pages.ExitIntentPage;
import pages.HomePage;

public class ExitIntentTest extends TestBase{
  HomePage homePage;
  ExitIntentPage  exitIntentPage;
	@Test
  public void f() throws InterruptedException {
		homePage = new HomePage(driver);
		exitIntentPage = new ExitIntentPage(driver);
		homePage.clickExitIntent();
	    Thread.sleep(2500);
	    exitIntentPage.mouseMove();
	    Thread.sleep(2500);
	    Assert.assertTrue(exitIntentPage.isModalDisplayed());
	    exitIntentPage.closeModel();  
  }
}
