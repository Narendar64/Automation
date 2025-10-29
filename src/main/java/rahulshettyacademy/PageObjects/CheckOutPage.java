package rahulshettyacademy.PageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import RahulshettyAbstractComponents.AbstractComponent;

public class CheckOutPage extends AbstractComponent{
	
	WebDriver driver;
	
	public CheckOutPage(WebDriver driver) {
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver,this);
	}
	@FindBy(xpath="//input[@placeholder='Select Country']")
	WebElement CountriesList;
	
	@FindBy(css=".ta-results button:nth-of-type(2)")
	WebElement clickCountry;
	
	@FindBy(xpath="//a[text()='Place Order ']")
	WebElement placeholder;
	
	By paymentWait = By.xpath("//div[text()=' Payment Method ']");
	By ListWait = By.xpath("//section[@class='ta-results list-group ng-star-inserted']");
	
	public void selectCountry(String name) {
		waitforElementtoAppear(paymentWait);
		Actions a = new Actions(driver);
		a.sendKeys(CountriesList,name).build().perform();
		waitforElementtoAppear(ListWait);
		clickCountry.click();
	}
	
	public FinalPage submitOrder() {
		placeholder.click();
		FinalPage finalpage = new FinalPage(driver);
		return finalpage;
	}
}
