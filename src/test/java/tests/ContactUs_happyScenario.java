package tests;

import java.awt.AWTException;

import org.testng.Assert;
import org.testng.annotations.Test;

import pages.ContactUsPageWithRobotWay;
import pages.HomePage;

public class ContactUs_happyScenario extends TestBase {
	HomePage homeObject = new HomePage(driver);
	ContactUsPageWithRobotWay contactUsObject = new ContactUsPageWithRobotWay(driver);
  @Test
  public void testContactUs_validData() throws InterruptedException, AWTException {
	  homeObject.openContactUsPage();
	  
	  Assert.assertEquals("GET IN TOUCH", contactUsObject.getInMessage.getText());
	  
	  contactUsObject.userCanContactUs("Ammar ashraf", "contact.user@example.com", "Complain", "my order deliverd damaged");
	  Thread.sleep(3000);
	  
	  Assert.assertEquals("Success! Your details have been submitted successfully.", contactUsObject.successMessage.getText());
  }
}
