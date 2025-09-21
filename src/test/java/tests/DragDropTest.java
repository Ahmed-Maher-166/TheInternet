package tests;

import org.testng.annotations.Test;

import pages.DragDropPage;
import pages.HomePage;

public class DragDropTest extends TestBase{
	HomePage homePage ;
	DragDropPage dragDropPage;

	@Test
  public void TestDragDrop() throws InterruptedException {
		homePage = new HomePage(driver);
		dragDropPage = new DragDropPage(driver);
        homePage.clickdragAndDrop();
        Thread.sleep(2000);
        dragDropPage.dragDropAToB();
        Thread.sleep(2000);
        dragDropPage.dragDropBToA();

  }
}
