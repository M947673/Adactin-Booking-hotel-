package ExcelTestingData;

import java.util.HashMap;

import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import BaseTest.BasicTest;
import Pages.LoginPage;
import Utilities.Utilkey;
 

public class TC_004 extends BasicTest {

	@Test(description = "To valid data", dataProvider = "GettingData")
	public void FinalTesting(HashMap<String, String> Data) {
		LoginPage Lpage = PageFactory.initElements(driver, LoginPage.class);
		Lpage.UsernamePage(Data.get("username"));
		Lpage.PasswordPage(Data.get("Password"));
		Lpage.Login();
		Lpage.expTitle(Data.get("ExpTitle"));
	}

	@DataProvider
	public Object[][] GettingData() {

		Object[][] obj = new Object[1][1];
		 obj[0][0] = Utilkey.getDataExcel("TC-004");

		return obj;

	}

}
