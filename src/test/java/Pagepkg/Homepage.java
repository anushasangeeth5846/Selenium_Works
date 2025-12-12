package Pagepkg;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Homepage {
	WebDriver driver;
	@FindBy(xpath="//*[@id=\"header_container\"]/div[2]/div/span/select")WebElement Dropdown;
    @FindBy(xpath="//*[@id=\"header_container\"]/div[2]/div/span/select/option[1]")WebElement a;
    @FindBy(xpath="//*[@id=\"add-to-cart-sauce-labs-backpack\"]")WebElement add;
   @FindBy(xpath="//*[@id=\"shopping_cart_container\"]/a/span")WebElement icon;
   @FindBy(xpath="//*[@id=\"checkout\"]")WebElement checkout;
  
	public Homepage(WebDriver driver) {
		
		this.driver=driver;
		PageFactory.initElements(driver,this);
		
		}
	public void drop() {
		Dropdown.click();
		a.click();}
	
	public void addtocart() {
		add.click();
		icon.click();
	}
		public void check() {	
		checkout.click();
	
	}
		public String tittle() {
			return driver.getTitle();
		}
	
	
	//Title verification
   //handle dropdown using page factory
   //locate add to cart button
	//click cart icon
}
