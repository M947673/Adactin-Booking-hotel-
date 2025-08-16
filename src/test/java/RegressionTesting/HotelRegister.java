package RegressionTesting;

import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.Test;

import BaseTest.BasicTest;
import Pages.RegistrationPage;

public class HotelRegister extends BasicTest {

	@Test
	public void Adactin() {

		RegistrationPage Rpage = PageFactory.initElements(driver, RegistrationPage.class);

		Rpage.CustomerClick();
		
		Rpage.UserNameRegister("Mahesh0806");
		
		Rpage.PasswordRegister("Mahe@123");
		
		Rpage.ConfrmPasswordRegister("Mahe@123");
		
		Rpage.NameRegister("Prince Mahesh");
		
		Rpage.EmailRegister("KolluboinaMahesh.006@gmail.com");
		
		Rpage.CaptchaRegister("Mahe");
		
		Rpage.CheckBoxRegister();
		
		Rpage.FinalRegister();

	}

}
