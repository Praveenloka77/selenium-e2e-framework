package utils;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class DriverFactory {
	/*

	private static ThreadLocal<WebDriver>driver= new ThreadLocal<>();  //Stores a separate WebDriver instance for each thread and This allows safe parallel test execution.
	
	public static void initDriver() {    //Uses WebDriverManager to set up the Chrome driver automatically , Creates a new ChromeDriver instance., Stores the driver in ThreadLocal.
		WebDriverManager.chromedriver().setup();
		driver.set(new ChromeDriver());
		driver.get().manage().window().maximize();
	}
	
	public static WebDriver getDriver() {    //Returns the WebDriver instance for the current thread.
		return driver.get();
	}
	
	public static void quitDriver() {  // Closed and Removes the driver instance from ThreadLocal to prevent memory leaks.
		driver.get().quit();
		driver.remove();
	}
	
	*/
}
