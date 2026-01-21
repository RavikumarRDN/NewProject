package Flipkart;

import org.openqa.selenium.interactions.Actions;
import java.time.Duration;
import java.util.Arrays;

import org.openqa.selenium.By;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.*;

public class BuyEarbuds {
		WebDriver driver;
		Actions a;
		static WebDriverWait wait;
		
		@FindBy(xpath="//img[@alt='Electronics']")
		WebElement electronics;
	@FindBy(xpath="//a[text()='All']")
	WebElement allType;
	@FindBy(xpath="//div[@class='ybaCDx']")
	WebElement rating;
	@FindBy(xpath="//img[@alt='Caidea TW103 Ray Upto 60H Playtime*, ENC, Fast Charging Dual Pairing Wireless Earbuds Bluetooth']")
	WebElement earBudds;
	
	public BuyEarbuds(WebDriver driver) {
        this.driver = driver;
        this.a=new Actions(driver);
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        PageFactory.initElements(driver, this);
    }
	
	public void BuyEarBudsinFlipkart() {
		waitUntillElementClickable(electronics);
		a.moveToElement(electronics).build().perform();
	}
	
	public void waitUntillElementClickable(WebElement elem) {
		wait.until(ExpectedConditions.elementToBeClickable(elem));
	}
}
