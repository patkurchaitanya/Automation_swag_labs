package Testng;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class ExecutingTest {

	@Test(priority = 1)
	public void LogIn()
	{
		
		Reporter.log("Login Sucess",true);
	}
	
	@Test(priority = 2)
	public void FriendRequest()
	{
		
		Reporter.log("FriendRequest is sent sucessfully",true);
	}
	
	@Test(priority = 3)
	public void Notifaction()
	{
		
		Reporter.log("Notifaction page is opend",true);
	}
	
	
}
