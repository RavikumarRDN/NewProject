package Flipkart;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.*;

public class Base {
	protected WebDriver driver;

	@BeforeMethod
	public void driversetup() {
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.flipkart.com/");
	}

	@AfterMethod
	public void tearDown() {
		driver.quit();
	}

}
