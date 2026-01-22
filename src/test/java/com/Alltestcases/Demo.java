package com.Alltestcases;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class Demo {

	@Test
	public void Hello()
	{
		Reporter.log("Hello testng",true);
	}
}
