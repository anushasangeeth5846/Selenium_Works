package Pagepkg;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Basepkg.Baseclass;

public class Cartpage {

	WebDriver driver;
		@FindBy(xpath="//*[@id=\"first-name\"]")WebElement Firstname;
		@FindBy(xpath="//*[@id=\"last-name\"]")WebElement Lastname;
		@FindBy(xpath="//*[@id=\"postal-code\"]")WebElement Zipcode;
		@FindBy(xpath="//*[@id=\"continue\"]")WebElement cont;
		@FindBy(xpath="//*[@id=\"finish\"]")WebElement Finish;
		
		public Cartpage(WebDriver driver) {
			this.driver=driver;
			PageFactory.initElements(driver,this);
			
		}
		public void setvalue(String Fname,String Lname,String code) {
			Firstname.sendKeys("Fname");
			Lastname.sendKeys("Lname");
			Zipcode.sendKeys(code);
			cont.click();
			Finish.click();
			
			
		}
		public void screenshot() throws IOException{
			
			File s=((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
			FileHandler.copy(s,new File("C:\\Users\\ASUS\\OneDrive\\Desktop\\Selenium Works\\Screenshot\\thankyou.png"));
			System.out.println("Successfully saved");
		}
		
		// TODO Auto-generated constructor stub
	
	//locate and click check out button
		// form submission and click on continue button
	    // locate and clock on finish button
		//create a method for screenshot

}
