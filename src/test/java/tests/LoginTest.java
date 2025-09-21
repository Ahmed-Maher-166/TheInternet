package tests;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import data.LoginData;
import pages.AddRemoveElementsPage;
import pages.HomePage;
import pages.LoginPage;

public class LoginTest extends TestBase{
	@DataProvider(name = "DataAdmin")
		public Object[][] getExcelData(){
		LoginData loginData = new LoginData();
		return  loginData.getLoginData();	
	}
	
	HomePage homePage ;
	LoginPage loginPage;
  @Test(dataProvider = "DataAdmin")
  public void testLogin(String Name,String password) throws InterruptedException {
	  homePage = new HomePage(driver);
	  loginPage = new LoginPage(driver);
	  homePage.clickLogin();
	  Thread.sleep(500);
	  loginPage.EnterDataForLogin(Name, password);
	  Thread.sleep(5000);
	  loginPage.submit();
	  Thread.sleep(1500);
  }
}
