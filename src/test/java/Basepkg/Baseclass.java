package Basepkg;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.Wait;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;

import Pagepkg.Cartpage;
import Pagepkg.Homepage;
import Pagepkg.Swaglogin;

public class Baseclass {
	public static WebDriver  driver;

	public Swaglogin obj;
	public Homepage Homeobj;
	public Cartpage Cartobj;
	@BeforeClass
	public void setup() {
		ChromeOptions options=new ChromeOptions();
		options.addArguments("--incognito");
		
		driver=new ChromeDriver(options);
		driver.get("https://www.saucedemo.com/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		

}
	
	@BeforeMethod
	public void objmethod() {
		obj=new Swaglogin(driver);   // can be used in every method in the test class(swaglogintest)
		Homeobj=new Homepage(driver);
		Cartobj=new Cartpage(driver);
	}
}
