package rahulshettyacademy.PageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import RahulshettyAbstractComponents.AbstractComponent;

public class FinalPage extends AbstractComponent{
	
	WebDriver driver;
	
	public FinalPage(WebDriver driver) {
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver,this);
	}
	
	@FindBy(xpath="//h1[@class='hero-primary']")
	WebElement path;
	
	By waitformessage = By.xpath("//h1[@class='hero-primary']");
	
	public String messagePage() {
		waitforElementtoAppear(waitformessage);
		String display = path.getText();
		return display;
	}
}
