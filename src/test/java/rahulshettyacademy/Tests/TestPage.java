package rahulshettyacademy.Tests;

import java.io.IOException;
import java.util.HashMap;
import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;
import rahulshettyacademy.PageObjects.CartPage;
import rahulshettyacademy.PageObjects.CheckOutPage;
import rahulshettyacademy.PageObjects.FinalPage;
import rahulshettyacademy.PageObjects.LandingPage;
import rahulshettyacademy.PageObjects.OrderPage;
import rahulshettyacademy.PageObjects.ProductCatalogue;
import rahulshettyacademy.TestComponents.BaseTest;
import rahulshettyacademy.TestComponents.Retry;

public class TestPage extends BaseTest{ 
	
	 String name = "ZARA COAT 3";
	 @Test(dataProvider="getData",groups= {"PurchaseOrder"},retryAnalyzer=Retry.class)
	 public void Page(HashMap<String,String> input) throws IOException{
		String countryName="India";
		
		ProductCatalogue productcatalogue = landingpage.LoginInfo(input.get("email"),input.get("password"));
		productcatalogue.getProductsList();
		productcatalogue.getItemName(input.get("Productname"));
		productcatalogue.AddedtoCart(input.get("Productname")); 
		
		CartPage cartpage = productcatalogue.goToCartPage();
		boolean value = cartpage.CartList(input.get("Productname"));
		Assert.assertTrue(value);
		CheckOutPage checkoutpage = cartpage.goToCheckOut();
		checkoutpage.selectCountry(countryName);
		FinalPage finalpage = checkoutpage.submitOrder();
		String message = finalpage.messagePage();
		Assert.assertEquals(message,"THANKYOU FOR THE ORDER.");
		System.out.println("product ordered");
	}
	 
	 @Test(dependsOnMethods="Page",dataProvider="getData",retryAnalyzer=Retry.class)
	 public void OrderHistoryTest(HashMap<String,String> input) {
		 ProductCatalogue productcatalogue = landingpage.LoginInfo(input.get("email"),input.get("password"));
		 OrderPage orderpage = landingpage.goToOrderPage();
		 boolean value = orderpage.OrderList(input.get("Productname"));
		 Assert.assertTrue(value);
		 System.out.println("order validated");
	 }
	
	 
	 
	 @DataProvider
	 public Object[][] getData() throws IOException { 
		 List<HashMap<String,String>> data = getJasonDataToMap(System.getProperty("user.dir")+"\\src\\test\\java\\rahulshettyacademy\\data\\PurchaseOrder.json");
		 return new Object[][] {{data.get(0)},{data.get(1)}};
		 
	 }
	 
	// HashMap<String,String> map = new HashMap<String,String>();

			//	map.put("email","narendarpuppala002@gmail.com");
				// map.put("password","Rahulshettyacademy@25");
				 //map.put("Productname","ZARA COAT 3");
				 
				// HashMap<String,String> map1 = new HashMap<String,String>();
				 //map1.put("email","18h61a12a8@cvsr.ac.in");
				 //map1.put("password","Rahulshettyacademy@24");
				 //map1.put("Productname","ADIDAS ORIGINAL");
	 
}
