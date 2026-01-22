package com.Alltestcases;

import java.io.IOException;

import com.Utility.ReadingdataFrompropertyFile;

public class LoginUsingpropertyfile {

	public static void main(String[] args) throws IOException {

		String	url;
		String	browser;
		String username;
		String 	Password;


		ReadingdataFrompropertyFile pfile = new ReadingdataFrompropertyFile();

//		System.out.println((pfile.givenpropertydata("browse")));
//		System.out.println((pfile.givenpropertydata("url")));
//		System.out.println((pfile.givenpropertydata("username")));
//		System.out.println((pfile.givenpropertydata("Password")));

		browser = pfile.givenpropertydata("browser");
		url = pfile.givenpropertydata("url");
		username = pfile.givenpropertydata("username");
		Password = pfile.givenpropertydata("Password");

		System.out.println(browser+"\n "+url+"\n "+username+"\n "+Password);





	}

}
