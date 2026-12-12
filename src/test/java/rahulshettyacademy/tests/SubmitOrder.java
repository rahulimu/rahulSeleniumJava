package rahulshettyacademy.tests;

import org.testng.annotations.DataProvider;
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

public class SubmitOrder extends BaseTest {

	@Test(dataProvider= "getData")
	public void submitOrder(HashMap<String,String> input) throws IOException {

    	String productName="ZARA COAT 3";
    	String countryName="India";
		LandingPage landingPage=new LandingPage(driver);
		landingPage .loginApplication(input.get("email"), input.get("password"));
		ProductCatalogue productCatalogue=new ProductCatalogue(driver);
		productCatalogue.addProductToCart(productName);
		productCatalogue.goToCartPage();
        CartPage cartPage=new CartPage(driver);
        boolean match=cartPage.verifyProductDisplay(productName);
        AssertJUnit.assertTrue(match);
        cartPage.goToCheckOutPage();
        CheckOutPage checkOutPage=new CheckOutPage(driver);
        checkOutPage.selectCountry(countryName);
		checkOutPage.submitOrder();
		ConfirmationMessage confirmationMessage=new ConfirmationMessage(driver);
		String confirmMessage=confirmationMessage.verifyConfirmationMessage();
		Assert.assertTrue(confirmMessage.equalsIgnoreCase("Thankyou for the order."));
		
    }
	
	@DataProvider
	public Object[][] getData() throws IOException
	{
		List<HashMap<String,String>> data= getJsonDataToMap(System.getProperty("user.dir")
				+"//src//test//java//rahulshettyacademy//data//PurchaseOrder.json");
		return new Object[][] {{data.get(0)},{data.get(1)}};
	}
}