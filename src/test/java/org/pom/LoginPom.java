package org.pom;

import org.base.BaseClasss;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPom  {
		public LoginPom(WebDriver driver) {
		PageFactory.initElements(driver,this);
	}
	@FindBy(name="username")
	private WebElement txtusername;
	
	@FindBy(name="password")
	private WebElement txtpassword;
	
	@FindBy(name="login")
	private WebElement btnlogin;
	
	public WebElement getTxtusername() {
		return txtusername;
	}
	public WebElement getTxtpassword() {
		return txtpassword;
		
	}
	
	public WebElement getbtnlogin() {
		return btnlogin;
	}

}
