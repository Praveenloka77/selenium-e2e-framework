package test;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.CheckOutPage;
import pages.LoginPage;
import pages.ProductsPage;

public class E2ETest extends BaseTest {

	@Test
	public void completeOrderTest() throws InterruptedException {
		LoginPage login=new LoginPage(driver);
		login.login("standard_user"	, "secret_sauce");
		
		ProductsPage productspage =new ProductsPage(driver);
		productspage.productCart();
		productspage.goToCart();
		
		CheckOutPage checkoutpage=new CheckOutPage(driver);
		checkoutpage.checkOutPage();
		checkoutpage.completeCheckOut("Praveen", "Kum", "500047");
		
		Assert.assertEquals(checkoutpage.successMessageValidation(), "Thank you for Your oder!");
	}
	

}
