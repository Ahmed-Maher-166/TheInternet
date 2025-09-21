package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import pages.DynamicallyLoadingPage;
import pages.HomePage;

public class DynamicallyLoadingTest extends TestBase{
	HomePage homePage ;
    DynamicallyLoadingPage dynamicallyLoadingPage;
	@Test
  public void testDynamicallyLoading() throws InterruptedException {
		homePage = new HomePage(driver);
		dynamicallyLoadingPage = new DynamicallyLoadingPage(driver);
		homePage.clickDynamicLoading();
		Thread.sleep(2000);
		dynamicallyLoadingPage.DynamicallyLoading();
		Assert.assertEquals(dynamicallyLoadingPage.loadingMessage.getText(),"Hello World!");
  }
}
