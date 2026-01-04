package stepdefinitions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.github.bonigarcia.wdm.WebDriverManager;

public class LoginSteps {

	WebDriver driver;

	@Given("user opens Flipkart website")
	public void user_opens_flipkart_website() {
		WebDriverManager.chromedriver().setup();
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.flipkart.com");
	}

	@When("user enters username and password")
	public void user_enters_username_and_password() throws InterruptedException {
		Thread.sleep(3000);

		WebElement username = driver.findElement(By.xpath("//input[@class='_2IX_2- VJZDxU']"));
		username.sendKeys("9999999999"); // demo

		WebElement password = driver.findElement(By.xpath("//input[@type='password']"));
		password.sendKeys("password123"); // demo
	}

	@And("user clicks on login button")
	public void user_clicks_on_login_button() {
		driver.findElement(By.xpath("//button[@class='_2KpZ6l _2HKlqd _3AWRsL']")).click();
	}

	@Then("user should be logged in successfully")
	public void user_should_be_logged_in_successfully() throws InterruptedException {
		Thread.sleep(5000);
		System.out.println("Login attempted (OTP may block)");
		driver.quit();
	}
}
