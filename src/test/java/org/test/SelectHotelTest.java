package org.test;

import org.base.BaseClasss;
import org.junit.BeforeClass;
import org.junit.Test;
import org.openqa.selenium.WebElement;
import org.pom.LoginPom;
import org.pom.SearchHotel;
import org.pom.SelectHotel;

public class SelectHotelTest extends BaseClasss {
	@BeforeClass
	public static void setup() {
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
	public void test2() {
	
        SearchHotel a=new SearchHotel(driver);
		selectByVisibleText(a.getlocation(),"New York");
		selectByVisibleText(a.gethotel(),"Hotel Sunshine");
		selectByVisibleText(a.getroomtype(),"Double");
		selectByValue(a.getroomno(),"1");
	    a.getcheckin().clear();
        sendkeys(a.getcheckin(),"10/10/2025");
        a.getchechout().clear();
        sendkeys(a.getchechout(),"12/10/2025");
        selectByValue(a.getaldultroom(),"1");
        selectByValue(a.getchildroom(),"1");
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
}
