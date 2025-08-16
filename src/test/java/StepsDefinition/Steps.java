package StepsDefinition;

import java.time.Duration;
import java.util.List;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import InvalidBrowserException.BrowserException;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.After;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class Steps {

	WebDriver driver;

	@After
	public void ending() {
		try {
			Thread.sleep(3000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		driver.quit();
	}

	@Given("user starts with {string}  browser")
	public void user_starts_with_browser(String browser) {
		switch (browser) {
		case "chrome":
			driver = new ChromeDriver();

			break;

		case "firefox":
			driver = new FirefoxDriver();

			break;

		case "edge":
			driver = new EdgeDriver();

			break;

		default:

			try {

				throw new BrowserException();

			} catch (Exception e) {

				System.out.println(e.getMessage());

			}

		}

	}

	@Given("user Launch app with url  is {string}")
	public void user_launch_app_with_url_is(String url) {

		driver.get(url);
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));

	}

	@When("user  into xpath is {string} and text enters into {string}")
	public void user_into_xpath_is_and_text_enters_into(String xpath, String text) {

		driver.findElement(By.xpath(xpath)).sendKeys(text);

	}

	@Then("user enters into click of Loginbutton is {string}")
	public void user_enters_into_click_of_loginbutton_is(String click) {

		driver.findElement(By.xpath(click)).click();

	}

	@Then("user that verify Title is {string}")
	public void user_that_verify_title_is(String expTitle) {

		driver.getTitle();

	}

	@When("user click of New Registration is {string}")
	public void user_click_of_new_registration_is(String Register) {

		driver.findElement(By.xpath(Register)).click();
	}

	@When("user enters into a New Registration of details")
	public void user_enters_into_a_new_registration_of_details(io.cucumber.datatable.DataTable RegisterTable) {
		// Write code here that turns the phrase above into concrete actions
		// For automatic transformation, change DataTable to one of
		// E, List<E>, List<List<E>>, List<Map<K,V>>, Map<K,V> or
		// Map<K, List<V>>. E,K,V must be a String, Integer, Float,
		// Double, Byte, Short, Long, BigInteger or BigDecimal.
		//
		// For other transformations you can register a DataTableType.

		List<List<String>> LData = RegisterTable.asLists();

		driver.findElement(By.xpath("//input[@name='username']")).sendKeys(LData.get(0).get(0));
		driver.findElement(By.xpath("//input[@name='password']")).sendKeys(LData.get(0).get(1));
		driver.findElement(By.xpath("//input[@name='re_password']")).sendKeys(LData.get(0).get(2));
		driver.findElement(By.xpath("//input[@name='full_name']")).sendKeys(LData.get(0).get(3));
		driver.findElement(By.xpath("//input[@name='email_add']")).sendKeys(LData.get(0).get(4));
		driver.findElement(By.xpath("//input[@name='captcha']")).sendKeys(LData.get(0).get(5));

	}

	@When("user enters into a New Registration of details using key value")
	public void user_enters_into_a_new_registration_of_details_using_key_value(
		 DataTable dataTable) {
		// Write code here that turns the phrase above into concrete actions
		// For automatic transformation, change DataTable to one of
		// E, List<E>, List<List<E>>, List<Map<K,V>>, Map<K,V> or
		// Map<K, List<V>>. E,K,V must be a String, Integer, Float,
		// Double, Byte, Short, Long, BigInteger or BigDecimal.
		//
		// For other transformations you can register a DataTableType.
		
		List<Map<String, String>> hMap = dataTable.asMaps();
		 
		driver.findElement(By.xpath("//input[@name='username']")).sendKeys(hMap.get(0).get("username"));
		driver.findElement(By.xpath("//input[@name='password']")).sendKeys(hMap.get(0).get("password"));
		driver.findElement(By.xpath("//input[@name='re_password']")).sendKeys(hMap.get(0).get("Re-password"));
		driver.findElement(By.xpath("//input[@name='full_name']")).sendKeys(hMap.get(0).get("Full-name"));
		driver.findElement(By.xpath("//input[@name='email_add']")).sendKeys(hMap.get(0).get("Email"));
		driver.findElement(By.xpath("//input[@name='captcha']")).sendKeys(hMap.get(0).get("captcha"));
		
		

	}

}
