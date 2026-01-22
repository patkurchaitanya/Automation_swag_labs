package com.utilitypackage;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class WebDriverUtility 
{
	
	public static WebDriver driver;

	public WebDriver openBrowser(String browser) 
	{
		
		if (browser.equalsIgnoreCase("chrome"))
		{
			driver= new ChromeDriver();
		}
		if (browser.equalsIgnoreCase("firefox"))
		{
			driver = new FirefoxDriver();					
		}
		if (browser.equalsIgnoreCase("edge"))
		{
			driver= new EdgeDriver(); 
		}
		return driver;
		
	}
	
	public void maximizeWindow()
	{
		driver.manage().window().maximize();
	}
	public void minimizeWindow()
	{
		driver.manage().window().minimize();
	}
	public void openUrl(String url)
	{
		driver.get(url);
	}
	public void setWaitTime(long num)
	{
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(num));
	}
	public void closeWindow()
	{
		driver.close();
	}
	public WebDriver getDriver()
	{
		return driver;
	}


}
