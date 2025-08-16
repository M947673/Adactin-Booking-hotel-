package Pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import BaseTest.BasicTest;

public class LoginPage extends BasicTest {

	@FindBy(xpath = "//input[@name='username']")
	WebElement HotelUsername;

	@FindBy(xpath = "//input[@name='password']")
	WebElement HotelPassword;

	@FindBy(xpath = "//input[@type='Submit']")
	WebElement Submit;

	public void UsernamePage(String text) {
		type(HotelUsername, text);
	}

	public void PasswordPage(String text) {
		type(HotelPassword, text);
	}

	public void Login() {
		clicking(Submit);
	}
	
	

}
