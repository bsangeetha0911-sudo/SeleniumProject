package org.base;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

import io.github.bonigarcia.wdm.WebDriverManager;

public class BaseClasss {
	public static WebDriver driver;
	public static  void edgeBrowser() {
		WebDriverManager.firefoxdriver();
		driver=new EdgeDriver();

	}
	public static void urlLaunch(String url) {
		driver.get(url);

	}
	public static void maximize() {
		driver.manage().window().maximize();

	}
	public static void implicitlywait(long sec) {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(sec));

	}
	public static String getCurrenturl() {
		String currenturl=driver.getCurrentUrl();
		return currenturl;

	}
	public static void sendkeys(WebElement e,String value) {
		e.sendKeys(value);

	}
	public static void click(WebElement e) {
		e.click();

	}
	public static String getText(WebElement e) {
		String text=e.getText();
		return text;

	}
	public static String getAttribute(WebElement e) {
		String text1=e.getAttribute("value");
		return text1;

	}
	public static void moveToElement(WebElement src) {
		Actions a=new Actions(driver);
		a.moveToElement(src).perform();

	}
	
	public static void selectByVisibleText(WebElement element, String text) {
	    Select select = new Select(element);
	    select.selectByVisibleText(text);
	}
	public static void selectByValue(WebElement element, String value) {
	    Select s = new Select(element);
	    s.selectByValue(value);
	}
	
    public static void selectByIndex(WebElement element, int index) {
        Select ss = new Select(element);
        ss.selectByIndex(index);
    }
	
	    
	public static void quit() {
		driver.quit();

	}

	


	

}