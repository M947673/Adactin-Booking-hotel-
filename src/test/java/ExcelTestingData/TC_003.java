package ExcelTestingData;

import java.util.HashMap;

import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import BaseTest.BasicTest;
import Pages.LoginPage;

import Utilities.Utilkey;

public class TC_003 extends BasicTest {

	@Test(description = "To valid data", dataProvider = "GettingData")
	public void FinalTesting(HashMap<String, String> Data) {
		LoginPage Lpage = PageFactory.initElements(driver, LoginPage.class);
		Lpage.UsernamePage(Data.get("Username"));
		Lpage.PasswordPage(Data.get("password"));
		Lpage.Login();
		Lpage.expTitle(Data.get("ExpTitle"));
	}

	@DataProvider
	public Object[][] GettingData() {

		Object[][] obj = new Object[1][1];
		obj[0][0] = Utilkey.getDataExcel("TC-003");

		return obj;

	}

}
