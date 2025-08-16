package BaseTest;

import java.time.Duration;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import BasePage.BasicPage;

public class BasicTest extends BasicPage {

	public void type(WebElement element, String text) {

		WaitForElement(element);

		element.sendKeys(text);
	}

	private void WaitForElement(WebElement element) {

		WebDriverWait Mywaits = new WebDriverWait(driver,
				Duration.ofSeconds(Long.parseLong(prop.getProperty("explicit"))));
		Mywaits.until(ExpectedConditions.visibilityOf(element));

	}

	public void clicking(WebElement element) {

		WaitForElement(element);

		element.click();
	}

	public void clearing(WebElement element) {

		WaitForElement(element);

		element.clear();
	}

	public String getTitle() {
		return driver.getTitle();

	}

	public void expTitle(String ExpTitle) {
		Assert.assertEquals(getTitle(), ExpTitle);
	}

	public void verifyTitle(WebElement element, String text) {

		Assert.assertTrue(element.getDomAttribute("value").contains(text));

	}

}
