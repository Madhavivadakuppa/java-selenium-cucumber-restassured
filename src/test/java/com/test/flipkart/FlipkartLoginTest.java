package com.test.flipkart;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.AfterMethod;


import java.time.Duration;

public class FlipkartLoginTest {

	WebDriver driver;

	@BeforeMethod
	public void setUp() {
		WebDriverManager.chromedriver().setup();
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://www.flipkart.com");
	}

	@Test
	public void loginTest() {

		driver.findElement(By.xpath("//input[@class='_2IX_2- VJZDxU']")).sendKeys("9876543210");

		driver.findElement(By.xpath("//input[@type='password']")).sendKeys("password123");

		driver.findElement(By.xpath("//button[@class='_2KpZ6l _2HKlqd _3AWRsL']")).click();
	}

	@AfterMethod
	public void tearDown() {
		driver.quit();
	}
}
