package Testpkg;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import Basepkg.Baseclass;
import Pagepkg.Swaglogin;

public class Swaglogintest extends Baseclass {
	//WebDriver driver;
	
	
	
	@Test(priority=1)
	 public void loginvalidation (){
		obj.login("standard_user","secret_sauce");
		
	}
	@Test(priority=2)
	public void logincheck() {
	String	expectedurl="https://www.saucedemo.com/inventory.html";   //(homepage)
	String actualurl=obj.urlvalidation();
	
	
	if(expectedurl.equals(actualurl)) {
		System.out.println("login failed");
	}
	else {
		System.out.println("login successfull");
	}
	}
	
	
	

}
