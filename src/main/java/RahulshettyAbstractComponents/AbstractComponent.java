package RahulshettyAbstractComponents;

import java.time.Duration;
import java.util.NoSuchElementException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;

import rahulshettyacademy.PageObjects.CartPage;
import rahulshettyacademy.PageObjects.OrderPage;

public class AbstractComponent {

	WebDriver driver;
	
	public AbstractComponent(WebDriver driver) {
		this.driver=driver;
	}
	
	@FindBy(xpath="//li/button[@routerlink='/dashboard/cart']")
	WebElement cartButton;
	
	@FindBy(css="button[routerlink*='myorders']")
	WebElement orderButton;
	
	@FindBy(xpath="//p[text()='Automation Practice']")
	WebElement AutomationSymbol;
	
	By fwaitOrder = By.cssSelector("button[routerlink*='myorders']");
	
	public void waitforElementtoAppear(By locator) {
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(10));
		wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
	}
	
	public void waitforElementtoAppearforWebElement(WebElement xpath) {
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(10));
		wait.until(ExpectedConditions.visibilityOf(xpath));
	}
	
	
	public void fluentwait(By locator) {
		Wait<WebDriver> fwait = new FluentWait<WebDriver>(driver)
				.withTimeout(Duration.ofSeconds(40))
				.pollingEvery(Duration.ofSeconds(5))
				.ignoring(NoSuchElementException.class);
		fwait.until(ExpectedConditions.visibilityOfElementLocated(locator));
				
	}
	public void invisibleWait(WebElement element) {
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(10));
		wait.until(ExpectedConditions.invisibilityOf(element));
	}
	
	public CartPage goToCartPage(){
		waitforElementtoAppearforWebElement(cartButton);
		cartButton.click();
		CartPage cartpage = new CartPage(driver); 
		return cartpage;
	}
	
	public OrderPage goToOrderPage() {
		fluentwait(fwaitOrder);
		waitforElementtoAppear(fwaitOrder);
		orderButton.click();
		OrderPage orderpage = new OrderPage(driver);
		return orderpage;
	}
}
