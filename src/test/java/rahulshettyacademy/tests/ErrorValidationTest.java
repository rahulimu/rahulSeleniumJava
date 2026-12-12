package rahulshettyacademy.tests;

import org.testng.annotations.Test;
import org.testng.AssertJUnit;
import java.io.IOException;
import java.time.Duration;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;
import rahulshettyacademy.TestComponents.BaseTest;
import rahulshettyacademy.pageObjects.CartPage;
import rahulshettyacademy.pageObjects.CheckOutPage;
import rahulshettyacademy.pageObjects.ConfirmationMessage;
import rahulshettyacademy.pageObjects.LandingPage;
import rahulshettyacademy.pageObjects.ProductCatalogue;

public class ErrorValidationTest extends BaseTest {

	@Test
	public void submitOrder() throws IOException {

    	String productName="ZARA COAT 3";
    	String countryName="India";
		LandingPage landingPage=new LandingPage(driver);
		landingPage .loginApplication("rahullsinhaimuv@gmail.com", "Rahul@1234");
		String errorMessage=landingPage.getErrorMessage();
		Assert.assertEquals("Incorrect email password.",errorMessage);
		
    }
	
    @Test
    public void ProductErrorValidation() throws InterruptedException, IOException {
		// TODO Auto-generated method stub

		
        String productName="ZARA COAT 3";
        String countryName="India";
		
		
    LandingPage landingPage=new LandingPage(driver);	
    landingPage.loginApplication("rahulnassimu@gmail.com","R@h@l9955");
	ProductCatalogue productCatalogue=new ProductCatalogue(driver);
	productCatalogue.addProductToCart(productName);
	productCatalogue.goToCartPage();
	CartPage cartPage=new CartPage(driver);
	Boolean match=cartPage.verifyProductDisplay(productName);
    Assert.assertFalse(match);
    
	
	
}
}