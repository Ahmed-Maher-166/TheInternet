package tests;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import pages.ContextMenuPage;
import pages.HomePage;

public class ContextMenuTest extends TestBase{
	HomePage homePage ;
    ContextMenuPage contextMenuPage;
  @Test
  public void f() throws InterruptedException {
	  homePage = new HomePage(driver);
	  contextMenuPage = new ContextMenuPage(driver);
	  homePage.clickContextMenu();
	  Thread.sleep(3000);
	  contextMenuPage.ContextMenu();
	  Thread.sleep(3000);
	  contextMenuPage.alertFunc("You selected a context menu");

  }
}
