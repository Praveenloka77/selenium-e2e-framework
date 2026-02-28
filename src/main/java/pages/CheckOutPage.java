package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class CheckOutPage {

	WebDriver driver;
	
	By checkOut=By.xpath("//button[text()='Checkout']");
	By firstname=By.xpath("//input[@name='firstName']");
	By lastName=By.xpath("//input[@name='lastName']");
	By postalCode = By.xpath("//input[@id='postal-code']");
	By continueButton = By.xpath("//input[@id='continue']");
	By finishButton = By.xpath("//button[@id='finish']");
	By successMessage= By.xpath("//h2[text()='Thank you for your order!']");
	
public CheckOutPage(WebDriver driver) {
	this.driver=driver;
	}
	
  public void checkOutPage() {
	  driver.findElement(checkOut).click();
  }
  
  public void completeCheckOut(String fn, String ln, String pin) throws InterruptedException {
	  
	  driver.findElement(firstname).sendKeys(fn);
	  driver.findElement(lastName).sendKeys(ln);
	  driver.findElement(postalCode).sendKeys(pin);
	  driver.findElement(continueButton).click();
	  Thread.sleep(2000);
      driver.findElement(finishButton).click();
  
  }
  
  public String successMessageValidation() {
	 return driver.findElement(successMessage).getText();
  }
}
