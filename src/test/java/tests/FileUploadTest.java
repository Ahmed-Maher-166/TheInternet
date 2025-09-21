package tests;

import java.awt.AWTException;

import org.testng.annotations.Test;

import pages.FileUploadPage;
import pages.HomePage;

public class FileUploadTest extends TestBase{
	  HomePage homePage;
     FileUploadPage fileUploadPage;
  @Test
  public void testFileUpload() throws InterruptedException, AWTException   {
	  homePage = new HomePage(driver);
	  fileUploadPage = new FileUploadPage(driver);
	  homePage.clickFileUpload();
	  Thread.sleep(3000);
	  fileUploadPage.fileUpload();
	  Thread.sleep(3000);
	  fileUploadPage.printPath();
	  Thread.sleep(3000);
	  fileUploadPage.dragDropUploadD();
	  Thread.sleep(3000);
	  fileUploadPage.printPath();
  }
}
