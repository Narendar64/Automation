package rahulshettyacademy.PageObjects;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import RahulshettyAbstractComponents.AbstractComponent;

public class OrderPage extends AbstractComponent{
	
	WebDriver driver;
	
	public OrderPage(WebDriver driver) {
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver,this);
	}
	

	
	@FindBy(css="tr td:nth-of-type(2)")
	List<WebElement> OrderList;
	
	@FindBy(xpath="//h1[text()='Your Orders']")
	WebElement OrderPageWait;
	
	
 
	public boolean OrderList(String name) {
		waitforElementtoAppearforWebElement(OrderPageWait);
		boolean value = OrderList.stream().anyMatch(n->n.getText().equalsIgnoreCase(name));
		return value;
	}
}
