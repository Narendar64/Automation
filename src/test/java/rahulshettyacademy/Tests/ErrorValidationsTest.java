package rahulshettyacademy.Tests;

import java.io.IOException;

import org.testng.Assert;
import org.testng.AssertJUnit;
import org.testng.annotations.Test;

import com.sun.net.httpserver.Authenticator.Retry;

import rahulshettyacademy.PageObjects.CartPage;
import rahulshettyacademy.PageObjects.CheckOutPage;
import rahulshettyacademy.PageObjects.FinalPage;
import rahulshettyacademy.PageObjects.ProductCatalogue;
import rahulshettyacademy.TestComponents.BaseTest;

public class ErrorValidationsTest extends BaseTest{
	 
	@Test(retryAnalyzer=rahulshettyacademy.TestComponents.Retry.class)
	 public void LoginErrorValidation() throws IOException{
		String name = "ZARA COAT 3";
		String countryName="India";
		ProductCatalogue productcatalogue = landingpage.LoginInfo("narendaruppala002@gmail.com","Rahulshettyacademy@25");  //changes user name 
		Assert.assertEquals("Incorrect email or password.",landingpage.errorMessage());
		//AssertJUnit.assertEquals("Incorrect email or password.",landingpage.errorMessage());
		System.out.println("got error message when tried to login because credintials was wrong");
	}
	
	@Test(groups= {"productValidating"},retryAnalyzer=rahulshettyacademy.TestComponents.Retry.class)
	public void ProductErrorValidation() {
		String name = "ZARA COAT 3";
		String countryName="India";
		
		
		ProductCatalogue productcatalogue = landingpage.LoginInfo("18h61a12a8@cvsr.ac.in","Rahulshettyacademy@24");
		productcatalogue.getProductsList();
		productcatalogue.getItemName(name);
		productcatalogue.AddedtoCart(name); 
		
		CartPage cartpage = productcatalogue.goToCartPage();
		boolean value = cartpage.CartList("Zara");
		Assert.assertFalse(value);
		System.out.println("productErrorValidation success");
	}
	
}