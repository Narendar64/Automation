package rahulshettyacademy.PageObjects;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import RahulshettyAbstractComponents.AbstractComponent;

public class CartPage extends AbstractComponent{
	
	WebDriver driver;
	
	public CartPage(WebDriver driver) {
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver,this);
	}
	
	@FindBy(xpath="//h1[text()='My Cart']")
	WebElement CartWait;
	
	@FindBy(css=".infoWrap div h3")
	List<WebElement> cartList;
	
	@FindBy(css=".totalRow button")
	WebElement checkout;
	
	By checkoutWait = By.cssSelector(".totalRow button");
	
	
	
	public boolean CartList(String name) {
		waitforElementtoAppearforWebElement(CartWait);
		boolean value = cartList.stream().anyMatch(n->n.getText().equalsIgnoreCase(name));
		return value;
	}
	
	public CheckOutPage goToCheckOut() {
		waitforElementtoAppear(checkoutWait);
		checkout.click();
		CheckOutPage checkoutpage = new CheckOutPage(driver);
		return checkoutpage;
	}
}
