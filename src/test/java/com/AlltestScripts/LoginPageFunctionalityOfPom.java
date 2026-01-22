package com.AlltestScripts;

import org.openqa.selenium.WebDriver;
import com.utilitypackage.ReadingDataFromPropertyFile;
import com.utilitypackage.WebDriverUtility;

import POM.LoginPagePom;

public class LoginPageFunctionalityOfPom {

	public static String browser;
	public static String url;
	public static String username;
	public static String password;

	public static WebDriver driver;
	public static void main(String[] args) throws InterruptedException
	{
		ReadingDataFromPropertyFile property = new ReadingDataFromPropertyFile();

		WebDriverUtility driverUtility = new WebDriverUtility();

		browser = property.giveProperty("browser");
		url = property.giveProperty("url");
		username = property.giveProperty("username");
		password = property.giveProperty("password");

		//		System.out.println(browser);
		//        System.out.println(url);
		//        System.out.println(username);
		//        System.out.println(password); 
		//        

		driverUtility.openBrowser(browser);
		driver = driverUtility.getDriver();
		driverUtility.setWaitTime(15);
		driverUtility.maximizeWindow();
		driverUtility.openUrl(url);


		LoginPagePom login = new LoginPagePom(driver);

		login.getUserNameField().sendKeys(username);
		login.getPasswordField().sendKeys(password);
		login.getLogInButton().click();

		driver.navigate().back();
		Thread.sleep(2000);
		driver.navigate().refresh();
		Thread.sleep(2000);
		driver.navigate().forward();
		Thread.sleep(3000);
		driver.close();


	}
}