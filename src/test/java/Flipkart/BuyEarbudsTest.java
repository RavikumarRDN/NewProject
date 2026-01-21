package Flipkart;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

public class BuyEarbudsTest extends Base {
	
	@Test
	public void FirstTest() {
		
		BuyEarbuds bd=new BuyEarbuds(driver);
		bd.BuyEarBudsinFlipkart();
	}
	
	

}
