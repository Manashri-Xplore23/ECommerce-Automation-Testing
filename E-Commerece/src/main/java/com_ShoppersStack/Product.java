package com_ShoppersStack;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Product {

	WebDriver driver;
	
	public Product(WebDriver driver){
		PageFactory.initElements(driver, this);
		this.driver=driver;
	}
	
	@FindBy(xpath="//div[@class='menu_menuBlock__ZZYMo']//a[@id='men'][1]") 
	private WebElement  menCategory;
	
	
	@FindBy(xpath="//a[@href=\"/sub-category/men-tshirt\"]")
	private WebElement  firstAddToCartBtn ;
	@FindBy(xpath="(//div[@class='cat_box__jl5G7']//div[contains(@class,'featuredProducts_productCard')])[1]") 
	private WebElement first;
	
	@FindBy(xpath="//div[@class=\"menu_menuBlock__ZZYMo\"]//a[@id=\"beautyProducts\"]") 
	private WebElement beauty;
	
//	@FindBy(xpath="(//div[@class='cat_box__jl5G7']//div[contains(@class,'featuredProducts_productCard')])[1]//img") WebElement productbeauty;
	
	//@FindBy(xpath="//button[@id=\"Add To Cart\"]") WebElement lipstick;
	//div[@class=\"ProductDisplay_productActions__gSGES\"]//button[@id=\"Add To Cart\"]"
	
	  public void openMenCategory() {
		  
		  WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		    wait.until(ExpectedConditions.elementToBeClickable(menCategory)).click();
	        menCategory.click();
	        
	        
	    }
	  
	  public void addFirstProductToCart() {
		  WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		    wait.until(ExpectedConditions.elementToBeClickable(firstAddToCartBtn)).click();
	        firstAddToCartBtn.click();
		
	}
	 public void FirstProduct() {
		  
		/*  WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		  wait.until(ExpectedConditions.invisibilityOfElementLocated(By.xpath("(//div[@class='menu_dropDown__nH+UF' and contains(@style,'opacity: 1') and contains(@style,'transform: none')])[1]")));
*/
		 first.click();
	  } 
	 
	 public void beautyP() {
		  WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		    wait.until(ExpectedConditions.elementToBeClickable(beauty)).click();
		 beauty.click();
	 }
		 
		/* public void addbeauty() { 	
	
	 WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.elementToBeClickable(productbeauty)).click();
		productbeauty.click();
	 wait.until(ExpectedConditions.elementToBeClickable(lipstick)).click();
		lipstick.click();   */
	 
}
