package org.pom;

import org.base.BaseClasss;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class BankPom {
	public BankPom(WebDriver driver) {
		PageFactory.initElements(driver,this);
	}
	
	@FindBy(id="first_name")
	private WebElement fname;
	
	@FindBy(name="last_name")
	private WebElement lname;
	
	@FindBy(name="address")
	private WebElement address;
	
	@FindBy(name="cc_num")
	private WebElement crdno;
	
	@FindBy(id = "cc_type")
    private WebElement creditCardType;

    @FindBy(id = "cc_exp_month")
    private WebElement expiryMonth;

    @FindBy(id = "cc_exp_year")
    private WebElement expiryYear;
	@FindBy(name="cc_cvv")
	private WebElement ccvno;
	
	@FindBy(name="book_now")
	private WebElement book;
	
	@FindBy(name="order_no")
	private WebElement orderno;
	
	
	

	
	public WebElement getfirstname() {
		return fname;
	}
	public WebElement getlastname() {
		return lname;
	}
	public WebElement getaddress() {
		return address;
	}
	public WebElement getcardno() {
		return crdno;
	}
	public WebElement getcardtype() {
		return creditCardType;
	}
	public WebElement getmonth() {
		return expiryMonth;
	}
	public WebElement getyear() {
		return expiryYear;
	}
	public WebElement getccvno() {
		return ccvno;
	}
	public WebElement getbook() {
		return book;
	}
	public WebElement getorderno() {
		return orderno;
	}
		
	
}
