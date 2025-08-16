package RegressionTesting;

import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.Test;

import BaseTest.BasicTest;
import Pages.LoginPage;

public class ValidateLoginPage extends BasicTest {

	@Test
	public void FinalTesting() {
		LoginPage Lpage = PageFactory.initElements(driver, LoginPage.class);
		Lpage.UsernamePage("Mahesh0806");
		Lpage.PasswordPage("Mahe@123");
		Lpage.Login();
		Lpage.expTitle("Adactin.com - Search Hotel");

	}

}
