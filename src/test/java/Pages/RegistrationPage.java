package Pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import BaseTest.BasicTest;

public class RegistrationPage extends BasicTest {

	@FindBy(xpath = "//a[text()='New User Register Here']")
	WebElement RegisterClick;

	@FindBy(xpath = "//input[@name='username']")
	WebElement RegisterName;

	@FindBy(xpath = "//input[@name='password']")
	WebElement RegisterPassword;

	@FindBy(xpath = "//input[@name='re_password']")
	WebElement RegisterConfirmPassword;

	@FindBy(xpath = "//input[@name='full_name']")
	WebElement RegisterFullName;

	@FindBy(xpath = "//input[@name='email_add']")
	WebElement RegisterEmail;

	@FindBy(xpath = "//input[@name='captcha']")
	WebElement RegisterCaptcha;

	@FindBy(xpath = "//input[@type='checkbox']")
	WebElement CheckBox;

	@FindBy(xpath = "//input[@type='submit']")
	WebElement ClickRegister;

	public void CustomerClick() {
		clicking(RegisterClick);

	}

	public void UserNameRegister(String text) {
		type(RegisterName, text);
	}

	public void PasswordRegister(String text) {
		type(RegisterPassword, text);
	}

	public void ConfrmPasswordRegister(String text) {
		type(RegisterConfirmPassword, text);
	}

	public void NameRegister(String text) {
		type(RegisterFullName, text);
	}

	public void EmailRegister(String text) {
		type(RegisterEmail, text);
	}

	public void CaptchaRegister(String text) {
		type(RegisterCaptcha, text);
	}

	public void CheckBoxRegister() {

		clicking(CheckBox);

	}

	public void FinalRegister() {
		clicking(ClickRegister);
	}

}
