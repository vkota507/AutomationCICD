package rahulshettyacademy;

import java.io.IOException;
import java.util.List;

import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import rahulshettyacademy.TestComponents.BaseTest;
import rahulshettyacademy.TestComponents.Retry;
import rahulshettyacademy.pageobjects.CartPage;
import rahulshettyacademy.pageobjects.ProductCatalog;

public class ErrorValidationsTest extends BaseTest {
	
	@Test(groups = {"ErrorHandling"}, retryAnalyzer = Retry.class)

	public void loginErrorValidation() throws IOException {
		
		landingPage.loginApplication("kvkreddy507@gmail.com", "Admin143");
		landingPage.getErrorMessage();
		Assert.assertEquals("Incorrect email or password.", landingPage.getErrorMessage());
	
	}
	
	@Test

	public void ProductErrorValidation() throws IOException, InterruptedException {
		// TODO Auto-generated method stub

		String productName = "ZARA COAT 3";
		ProductCatalog productCatalog = landingPage.loginApplication("varunkota11@gmail.com", "Admin123");

		List<WebElement> products = productCatalog.getProductsList();
		productCatalog.addProductToCart(productName);
		
		CartPage cartPage = productCatalog.goToCartPage();	
		Boolean match = cartPage.VerifyProductDisplay("Zara coat 33");
		
		Assert.assertFalse(match);
	}

}
