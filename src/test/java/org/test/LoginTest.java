package org.test;

import org.base.BaseClasss;
import org.junit.BeforeClass;
import org.junit.Test;
import org.pom.LoginPom;

public class LoginTest extends BaseClasss{
	
	@BeforeClass
	public static void Before() {
		edgeBrowser();
		urlLaunch("https://adactinhotelapp.com/");
		maximize();
		implicitlywait(10);
	}
	@Test
	public void test1() {
		LoginPom b=new LoginPom(driver);
		sendkeys(b.getTxtusername(),"sangeetha0911");
		sendkeys(b.getTxtpassword(),"Test@123");
		click(b.getbtnlogin());
		
		

	}

}
