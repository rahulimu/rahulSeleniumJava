package rahulshettyacademy.pageObjects;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;

import rahulshettyacademy.AbstractComponents.AbstractComponents;

public class CheckOutPage extends AbstractComponents{
	
	WebDriver driver;
	
	public CheckOutPage(WebDriver driver)
	{
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath="//input[@placeholder='Select Country']")
	WebElement country;
	
	@FindBy(xpath="//button[contains(@class,'ta-item')]")
	List<WebElement> countryList;
	
	@FindBy(xpath="//a[contains(@class,'action__submit')]")
	WebElement submitButton;
	
	By results=By.xpath("//button[contains(@class,'ta-item')]");
	
	public void selectCountry(String countryName)
	{

        Actions a = new Actions(driver);
        a.sendKeys(country,countryName).build().perform();
        waitForElementToAppear(results);
        for(WebElement country: countryList)
        {
        	if(country.getText().equals("India"))
        	{
        		country.click();
        		break;
        	}
        }
	}
	
	public void submitOrder()
	{
		submitButton.click();
	}
}
