package Testpkg;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.io.FileHandler;
import org.testng.annotations.Test;

import Basepkg.Baseclass;

public class Cartpagetest extends Baseclass {
	@Test(priority=1)
	public void setvalue() {
		obj.login("standard_user","secret_sauce");
		Homeobj.addtocart();
		Homeobj.check();
		
		Cartobj.setvalue("Anusha","Jayakumatr","9874");
		
	}

@Test(priority=2)
public void screenshots() throws IOException {
	Cartobj.screenshot();
}
	
	
	}
	

