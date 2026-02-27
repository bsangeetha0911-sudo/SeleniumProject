package org.pom;

import org.base.BaseClasss;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class RegisterPom {
	public  RegisterPom(WebDriver driver) {
		PageFactory.initElements(driver,this);
	}
	@FindBy(name="username")
	private WebElement txtusername;
	
	@FindBy(name="password")
	private WebElement txtpassword;
	
	
	@FindBy(name="re_password")
	private WebElement confirmpassword;
	
	@FindBy(name="full_name")
	private WebElement fullname;
	
	@FindBy(id="email_add")
	private WebElement email;
	
	@FindBy(id="captcha-form")
	private WebElement captcha;
	
	@FindBy(name="tnc_box")
	private WebElement termsbox;
	
	@FindBy(name="Submit")
	private WebElement register;
	
	public WebElement getTxtusername() {
		return txtusername;
	}
	public WebElement getTxtpassword() {
		return txtpassword;
		
	}
	
	public WebElement getconfirmpassword() {
		return confirmpassword;
	}
	public WebElement getfullname() {
		return fullname;
	}
	public WebElement getemail() {
		return email;
	}
	
	public WebElement getcaptcha() {
		return captcha;
	}
	public WebElement gettermsbox() {
		return termsbox;
	}
	public WebElement getregister() {
		return register;
		
	}


	
}
