package rahulshettyacademy.PageObjects;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import RahulshettyAbstractComponents.AbstractComponent;

public class ProductCatalogue extends AbstractComponent{
	
	WebDriver driver;
	
	public ProductCatalogue(WebDriver driver) {
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver,this);
		
	}
	
	@FindBy(css=".mb-3")
	List<WebElement> cartItems;
	
	@FindBy(css=".ng-animating")
	WebElement invisibleWait;
	
	By pageWait = By.xpath("//button[@routerlink='/dashboard/cart']");
	By cartWait = By.cssSelector(".mb-3");
	By AddingItem = By.cssSelector(".card-body button:nth-of-type(2)");
	By toastWait = By.cssSelector(".toast-container");
	
	public List<WebElement> getProductsList(){
		waitforElementtoAppear(pageWait);
		waitforElementtoAppear(cartWait);
		return cartItems;
	}
	
	public WebElement getItemName(String name) {
		WebElement item = cartItems.stream().filter(n->n.findElement(By.cssSelector(".card-body b")).getText().equalsIgnoreCase(name)).findFirst().orElse(null);
		return item;
	}
	
	public void AddedtoCart(String name){
		WebElement item = getItemName(name);
		item.findElement(AddingItem).click();
		waitforElementtoAppear(toastWait);
		invisibleWait(invisibleWait);
		goToCartPage();
	}
	

}
