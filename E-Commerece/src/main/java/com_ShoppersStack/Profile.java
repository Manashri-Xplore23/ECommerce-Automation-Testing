package com_ShoppersStack;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Profile {
	WebDriver driver;
	
	public Profile(WebDriver driver){
		PageFactory.initElements(driver, this);
		this.driver=driver;
	}
	
	//Locators
	
	@FindBy(xpath="//div[@class=\"MuiAvatar-root MuiAvatar-circular MuiAvatar-colorDefault css-bjoz8z\"]")
	private WebElement setting;
	

	@FindBy(xpath="//ul[@class='MuiList-root MuiList-padding MuiMenu-list css-r8u8y9']/li[1]")
	private WebElement ProfileApp;
   @FindBy(xpath="//div[@class=\"r1\"]//button[1]")
     private WebElement EditProfile;
     
     @FindBy(xpath="//input[@id=\"First Name\"]")
     private WebElement NameF;
     
     @FindBy(xpath="//button[@id=\"submit\"]")
     private WebElement submitB;
     
	@FindBy(xpath="//ul[@class='MuiList-root MuiList-padding MuiMenu-list css-r8u8y9']/li[last()]")
	private WebElement logApp;
	
	 public void settingA(String newName) {
		 
		 WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
			
		 wait.until(ExpectedConditions.elementToBeClickable(setting));
	     
		setting.click();
		 wait.until(ExpectedConditions.elementToBeClickable(ProfileApp));
		ProfileApp.click();
		 wait.until(ExpectedConditions.elementToBeClickable(EditProfile));
		 EditProfile.click();
		 	 wait.until(ExpectedConditions.elementToBeClickable(NameF));
		     
		 	NameF.sendKeys(Keys.CONTROL + "a");  // select all text
		 	NameF.sendKeys(Keys.DELETE); 
		   NameF.sendKeys(newName);


		 }
		 public void saveProfile() {
		 WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		 	
		 wait.until(ExpectedConditions.elementToBeClickable(submitB));

		    submitB.click();
		 }


		 public String handleAlert() {
		    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		    Alert alert = wait.until(ExpectedConditions.alertIsPresent()); // wait for popup
		    String message = alert.getText();
		    alert.accept(); // click OK button
		    return message;
			
	 }

	public void logout_app() {
		 WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
			
		 wait.until(ExpectedConditions.elementToBeClickable(setting));
	
		setting.click();
		logApp.click();
	}

}




