package org.pom;

import org.base.BaseClasss;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class SelectHotel  {
	public SelectHotel (WebDriver driver) {
		PageFactory.initElements(driver,this);
	}
	@FindBy(id="radiobutton_0")
	private WebElement select; 
	
	@FindBy(name="continue")
	private WebElement clk; 
	
	
	
	
	
	public WebElement getselectedradio() {
		return select;
		
	}
	public WebElement getcontinue() {
		return clk;
	}
	
	
	
	
	


}
