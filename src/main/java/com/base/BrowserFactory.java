package com.base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class BrowserFactory {
	
	WebDriver driver;
	public static WebDriver BrowserOptions(WebDriver driver, String Browser, String AppUrl) {
		if(Browser.equalsIgnoreCase("GC") || Browser.equalsIgnoreCase("Google Chrome") || Browser.equalsIgnoreCase("Chrome")) {
			WebDriverManager.chromedriver().setup();
			driver = new ChromeDriver();
		}else if(Browser.equalsIgnoreCase("ED") || Browser.equalsIgnoreCase("Microsoft Edge") || Browser.equalsIgnoreCase("Edge")) {
			WebDriverManager.chromedriver().setup();
			driver = new EdgeDriver();
		}else if(Browser.equalsIgnoreCase("FD") || Browser.equalsIgnoreCase("Fire Fox") || Browser.equalsIgnoreCase("Firefox")) {
			WebDriverManager.chromedriver().setup();
			driver = new FirefoxDriver();
		}else {
			System.out.println("It is invalid");
		}
		
		driver.manage().window().maximize();
		driver.navigate().to(AppUrl);
		return driver;
	}
	
	public static void EndBrowser(WebDriver driver) throws Exception {
		Thread.sleep(5000);
		driver.quit();
	}

}