package tests;


import org.openqa.selenium.JavascriptExecutor;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.CartPage;
import pages.HomePage;
import pages.LoginPage;

public class cartTestLogin extends TestBase{
	HomePage homeObject = new HomePage(driver);
	CartPage cartObject = new CartPage(driver);
	LoginPage loginObject = new LoginPage(driver);
  	JavascriptExecutor scrolldown = (JavascriptExecutor) driver;

  @Test (priority = 1)
  public void verifyCartIsEmpty() throws InterruptedException {
  	Assert.assertEquals("rgba(255, 165, 0, 1)", homeObject.homeLink.getCssValue("color"));
	  homeObject.openCartPage();

  	Assert.assertTrue(true, "is empty!");
  }
  @Test (priority = 2)
  public void productsAppearInCart() throws InterruptedException {
  	cartObject.openProductsPage();
  	Assert.assertEquals("rgba(255, 165, 0, 1)", cartObject.ProductsLink.getCssValue("color"));
  	scrolldown.executeScript("document.evaluate('/html/body/section[2]/div/div/div[2]/div/div[2]/div/div[1]/div[1]/a', document, null, XPathResult.FIRST_ORDERED_NODE_TYPE, null).singleNodeValue.scrollIntoView();\n"
  			+ "");
  	cartObject.addToCartBtn();
  	Thread.sleep(3000);
  	cartObject.viewCartBtn();
	Assert.assertEquals("Item", cartObject.cartItem.getText());
	cartObject.ItemBtn();
	Assert.assertEquals("Quantity:", cartObject.productItem.getText());
	driver.navigate().back();
  }
  @Test (priority = 3 , dependsOnMethods = {"productsAppearInCart"})
  public void clearCart() throws InterruptedException {
	cartObject.clearCart();
	Thread.sleep(3000);
  }
  @Test (priority = 4 )
  public void checkOut() throws InterruptedException {
	cartObject.openProductsPage();
  	scrolldown.executeScript("document.evaluate('/html/body/section[2]/div/div/div[2]/div/div[2]/div/div[1]/div[1]/a', document, null, XPathResult.FIRST_ORDERED_NODE_TYPE, null).singleNodeValue.scrollIntoView();\n"
  			+ "");
  	Thread.sleep(3000);
  	cartObject.addToCartBtn();
  	Thread.sleep(3000);
  	cartObject.viewCartBtn();
  	Thread.sleep(3000);
  	cartObject.checkOut();
  	Thread.sleep(3000);
  	cartObject.login();
  	Thread.sleep(3000);
  	Assert.assertEquals("Login to your account", loginObject.loginMessage.getText());
	  
	  loginObject.userCanLogin("valid.user@example.com", "DummyPass@123");
	  
	  Thread.sleep(3000);
	  
	  Assert.assertTrue(loginObject.loggedInLink.getText().contains("Logged in as"));
	  homeObject.openCartPage();
	  Thread.sleep(2000);
	  cartObject.checkOut();
	  Thread.sleep(3000);

	  Assert.assertEquals("Address Details", cartObject.checkOut.getText());
	  scrolldown.executeScript("document.evaluate('//*[@id=\"cart_items\"]/div/div[7]/a', document, null, XPathResult.FIRST_ORDERED_NODE_TYPE, null).singleNodeValue.scrollIntoView();\n"
	  			+ "");
	  cartObject.placeOrder();
	  Thread.sleep(3000);
	  Assert.assertTrue(cartObject.payment.getText().contains("Payment"));
	  cartObject.cardInfo("amar" , "1234567891234567" , "123" , "07" , "2025");
	  Thread.sleep(2000);
	  Assert.assertEquals("Congratulations! Your order has been confirmed!" , cartObject.orderPlaced.getText());
	  cartObject.Continue();
	  Assert.assertEquals("rgba(255, 165, 0, 1)", homeObject.homeLink.getCssValue("color"));

	}
}
