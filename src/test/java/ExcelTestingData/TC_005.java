package ExcelTestingData;

import java.util.HashMap;

import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import BaseTest.BasicTest;
import Pages.RegistrationPage;
import Utilities.Utilkey;

public class TC_005 extends BasicTest {

	@Test(description = "To valid data", dataProvider = "HotelRegistration")
	public void Adactin(HashMap<String, String> excelMap) {

		RegistrationPage Rpage = PageFactory.initElements(driver, RegistrationPage.class);

		Rpage.CustomerClick();

		Rpage.UserNameRegister(excelMap.get("username"));

		Rpage.PasswordRegister(excelMap.get("Password"));

		Rpage.ConfrmPasswordRegister(excelMap.get("Confirm Password"));

		Rpage.NameRegister(excelMap.get("Full Name"));

		Rpage.EmailRegister(excelMap.get("Email"));

		Rpage.CaptchaRegister(excelMap.get("Captcha"));
		
		 Rpage.expTitle(excelMap.get("ExpTitle"));

		Rpage.CheckBoxRegister();

		Rpage.FinalRegister();

	}

	@DataProvider
	public Object[][] HotelRegistration() {

		Object[][] obj = new Object[1][1];
		obj[0][0] = Utilkey.getDataExcel("TC-005");

		return obj;

	}

}
