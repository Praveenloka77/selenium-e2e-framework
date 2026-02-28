package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {

	WebDriver driver;
	
	By userName= By.id("user-name");
	By password= By.name("password");
	By login = By.id("login-button");
	
	
	public LoginPage(WebDriver driver) {
		this.driver=driver;
	}
	
	public void login(String user, String pass) {
		driver.findElement(userName).sendKeys(user);
		driver.findElement(password).sendKeys(pass);
		driver.findElement(login).click();
	}

}
