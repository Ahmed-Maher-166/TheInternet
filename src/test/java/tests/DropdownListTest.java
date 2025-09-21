package tests;

import java.util.List;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import org.testng.annotations.Test;

import pages.DropdownListPage;
import pages.HomePage;

public class DropdownListTest extends TestBase{
	HomePage homePage ;
    DropdownListPage dropdownListPage;
  @Test
  public void testDropdownList() throws InterruptedException {
	    homePage = new HomePage(driver);
	    dropdownListPage = new DropdownListPage(driver);
        homePage.clickDropdown();
        Select makeDropDown = new Select(dropdownListPage.dropdown);
		Assert.assertFalse(makeDropDown.getFirstSelectedOption().isEnabled());
		Assert.assertTrue(makeDropDown.getFirstSelectedOption().isDisplayed());
		List<WebElement> options = makeDropDown.getOptions();
		Assert.assertFalse(options.get(0).isEnabled());
		Assert.assertTrue(options.get(0).isDisplayed());
		makeDropDown.selectByIndex(1);
		Thread.sleep(2000);
		Assert.assertTrue(options.get(1).isEnabled());
		Assert.assertTrue(options.get(1).isDisplayed());
		Assert.assertTrue(options.get(1).isSelected());
		makeDropDown.selectByValue("2");
		Thread.sleep(2000);
  }
}
