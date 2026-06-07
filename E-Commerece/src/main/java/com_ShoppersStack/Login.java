package com_ShoppersStack;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Login {

	
	 WebDriver driver;
	
	public Login(WebDriver driver){
		PageFactory.initElements(driver, this);
		this.driver=driver;
	}
	
	//Locators
	
	@FindBy(xpath="//input[@id=\"Email\"]")
	private WebElement txt_Email;
	
	@FindBy(xpath="//input[@id=\"Password\"]")
	private WebElement Pwd;
	
	@FindBy(xpath="//button[@id=\"Login\"]")
	private WebElement Btn;
	
	

//Actions
	
	public void setEmail(String Email, String Password) {
		
		txt_Email.sendKeys(Email);
		Pwd.sendKeys(Password);
		
	}
	public void submitlogin() {
		Btn.click();
	}

}
