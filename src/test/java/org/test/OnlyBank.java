package org.test;

import org.base.BaseClasss;
import org.junit.BeforeClass;
import org.junit.Test;
import org.pom.BankPom;
import org.pom.LoginPom;

public class OnlyBank extends BaseClasss {
	@BeforeClass
	public static void setup() throws InterruptedException {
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

	
	@Test
	public void test4() {
	  BankPom aa=new BankPom(driver);
	    sendkeys(aa.getfirstname(), "Sangeetha");
        sendkeys(aa.getlastname(), "B");
        sendkeys(aa.getaddress(), "Q4-2 Selaiyur Agaram Main Road East Tambaram");
        sendkeys(aa.getcardno(), "5555555555554444");
        selectByVisibleText(aa.getcardtype(), "Master Card");
        selectByVisibleText(aa.getmonth(), "December");
        selectByValue(aa.getyear(), "2026");
        sendkeys(aa.getccvno(), "456");
        click(aa.getbook());
        System.out.println("----------Complete-----------");

		
		
}
	
}