package com_ShoppersStack;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Signup {

WebDriver driver;
	
	public Signup(WebDriver driver){
		PageFactory.initElements(driver, this);
		this.driver=driver;
	}
	@FindBy(xpath="//button[@id=\"loginBtn\"]") 
	private WebElement loginbtn;
	
	@FindBy(xpath="//button[@id=\"Create Account\"]") 
	private WebElement Reg;
	
	
	@FindBy(xpath="//input[@id=\"First Name\"]")
	private WebElement First_Name;
	
	
	@FindBy(xpath="//input[@id=\"Last Name\"]")
	private WebElement Last_Name;
	
	@FindBy(xpath="//input[@id=\"Female\"]")
	private WebElement Female;
	
	@FindBy(xpath="//input[@id=\"Phone Number\"]")
	private WebElement Ph_num;
	
	@FindBy(xpath="//input[@id=\"Email Address\"]")
	private WebElement txtemail;
	
	@FindBy(xpath="//input[@id=\"Password\"]")
	private WebElement Pwd;
	
	@FindBy(xpath="//input[@id=\"Confirm Password\"]") 
	WebElement Con_pwd;
	
	@FindBy(xpath="//input[@id=\"Terms and Conditions\"]") 
	private WebElement tick;

	@FindBy(xpath="//button[@id=\"btnDisabled\"]")
	private WebElement submit;
	
	public void setvalue(String fst_Name, String Lst_Name, String phone, String Email, String Password, String ConfirmP ) {
		
		First_Name.sendKeys(fst_Name);
		 Last_Name.sendKeys(Lst_Name);
		 Female.click();
		 Ph_num.sendKeys(phone);
		 txtemail.sendKeys(Email);
		 Pwd.sendKeys(Password);
		 Con_pwd.sendKeys(ConfirmP);
		 tick.click(); 
	
}
	public void submitButton() {
		submit.click();
		
	}
	
	/* public void home() {
		loginbtn.click();
		Reg.click();
	} 
	*/
}
