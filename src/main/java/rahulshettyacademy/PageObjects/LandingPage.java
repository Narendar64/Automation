package rahulshettyacademy.PageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import RahulshettyAbstractComponents.AbstractComponent;

public class LandingPage extends AbstractComponent{
	
	WebDriver driver;
	
	public LandingPage(WebDriver driver){
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver,this);
	}
	
	@FindBy(id="userEmail")
	WebElement usermail;
	
	@FindBy(id="userPassword")
	WebElement userpass;
	
	@FindBy(xpath="//input[@name='login']")
	WebElement submit;
	
	@FindBy(css=".ng-trigger")
	WebElement error;
	
	
	public ProductCatalogue LoginInfo(String username, String userpassword) {
		usermail.sendKeys(username);
		userpass.sendKeys(userpassword);
		submit.click();
		ProductCatalogue productcatalogue = new ProductCatalogue(driver);
		return productcatalogue;
	}
	
	public String errorMessage() {
		waitforElementtoAppearforWebElement(error);
		 return error.getText();
	}
	
	public void goTo() {
		driver.manage().window().maximize();
		driver.get("https://rahulshettyacademy.com/client/#/dashboard/dash");
	}
}
