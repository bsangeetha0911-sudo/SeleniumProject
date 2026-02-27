package org.pom;

import org.base.BaseClasss;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class SearchHotel  {
	public SearchHotel (WebDriver driver) {
		PageFactory.initElements(driver,this);
	}

	@FindBy(name="location")
	private WebElement location;
	
	@FindBy(name="hotels")
	private WebElement hotel;
	
	@FindBy(name="room_type")
	private WebElement roomtype;
	
	@FindBy(id="room_nos")
	private WebElement roomno;
	
	@FindBy(id="datepick_in")
	private WebElement checkin;
	
	@FindBy(id="datepick_out")
	private WebElement checkout;
	
	@FindBy(id="adult_room")
	private WebElement adultroom;
	
	@FindBy(id="child_room")
	private WebElement childroom;
	
	@FindBy(name="Submit")
	private WebElement search;
	
	public WebElement getlocation() {
		return location;
	}
	public WebElement gethotel() {
		return hotel;
	}public WebElement getroomtype() {
		return roomtype;
	}public WebElement getroomno() {
		return roomno;
	}public WebElement getcheckin() {
		return checkin;
	}public WebElement getchechout() {
		return checkout;
	}public WebElement getaldultroom() {
		return adultroom;
	}public WebElement getchildroom() {
		return childroom;
	}
	public WebElement getsearch() {
		return search;
	}
	
	
}
