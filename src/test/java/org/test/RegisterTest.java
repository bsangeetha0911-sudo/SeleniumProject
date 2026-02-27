package org.test;

import org.base.BaseClasss;
import org.pom.RegisterPom;
import org.junit.BeforeClass;
import org.junit.Test;


public class RegisterTest extends BaseClasss {
	@BeforeClass
	public static void setup() {
		edgeBrowser();
		urlLaunch("https://adactinhotelapp.com/Register.php");
		maximize();
		implicitlywait(10);
	}
		
		@Test
		public void test() throws InterruptedException {
		   RegisterPom a=new RegisterPom(driver);
		
	       sendkeys(a.getTxtusername(),"sangeetha0911");
	       sendkeys(a.getTxtpassword(),"Test@123");
	   	   sendkeys(a.getconfirmpassword(),"Test@123");
	       sendkeys(a.getfullname(),"sangeetha");
	       sendkeys(a.getemail(),"b.sangeetha0911+test@gmail.com");
	       Thread.sleep(10000);
	       click(a.gettermsbox());
	       click(a.getregister());
	      
		

	}

}
