package tests;

import org.testng.annotations.Test;

import pages.FileDownloadPage;
import pages.FileUploadPage;
import pages.HomePage;

public class FileDownloadTest extends TestBase{
	HomePage homePage;
	FileDownloadPage fileDownloadPage;
  @Test
  public void testFileDownload() throws InterruptedException {
	  homePage = new HomePage(driver);
	  fileDownloadPage = new FileDownloadPage(driver);
	  homePage.clickFileDownload();
	  Thread.sleep(3000);
	  fileDownloadPage.clicklinks();
  }
}
