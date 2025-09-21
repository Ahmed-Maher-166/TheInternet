package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import pages.DynamicContentPage;
import pages.HomePage;

public class DynamicContentTest extends  TestBase{
	HomePage homePage ;
	DynamicContentPage dynamicContentPage;
  @Test
  public void testDynamicContent() {
	  homePage = new HomePage(driver);
	  dynamicContentPage = new DynamicContentPage(driver);
      homePage.clickDynamicContent();
      String firstContent = dynamicContentPage.dynamicContent.getText();
      dynamicContentPage.dynamicContentClick();
      String secondContent = dynamicContentPage.dynamicContent.getText();
      Assert.assertNotEquals(firstContent, secondContent);

  }
}
