package org.test;

import org.base.BaseClasss;
import org.junit.After;
import org.junit.AfterClass;
import org.junit.BeforeClass;
import org.junit.Test;
import org.openqa.selenium.WebElement;
import org.pom.BankPom;
import org.pom.LoginPom;
import org.pom.SearchHotel;
import org.pom.SelectHotel;

public class BankTest extends BaseClasss {
	@BeforeClass
	public static void setup()  {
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
	
	public void test2() throws InterruptedException {
		SearchHotel a=new SearchHotel(driver);
		selectByVisibleText(a.getlocation(),"New York");
		selectByVisibleText(a.gethotel(),"Hotel Sunshine");
		selectByVisibleText(a.getroomtype(),"Double");
		selectByIndex(a.getroomno(),1);
	    a.getcheckin().clear();
        sendkeys(a.getcheckin(),"10/10/2025");
        a.getchechout().clear();
        sendkeys(a.getchechout(),"12/10/2025");
        selectByIndex(a.getaldultroom(),1);
        selectByIndex(a.getchildroom(),1);
        Thread.sleep(3000);
        click(a.getsearch());
	    System.out.println("-----Done----");
	}
	@Test
	public void test3()  {
		SelectHotel s=new SelectHotel(driver);
		click(s.getselectedradio());		
		click(s.getcontinue());
		System.out.println("----------Success-----------");
		
		}
	    @Test
	public void test4()  {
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
        String orderNo = aa.getorderno().getAttribute("value");
        System.out.println("Order Number: " + orderNo);
        System.out.println("----------Complete-----------");
}
	
}
