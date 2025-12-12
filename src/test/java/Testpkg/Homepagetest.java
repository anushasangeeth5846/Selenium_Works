package Testpkg;

import org.testng.annotations.Test;

import Basepkg.Baseclass;

public class Homepagetest extends Baseclass {
	
	@Test(priority=1)
	public void dropdowntest() {
		obj.login("standard_user","secret_sauce");
		Homeobj.drop();
	}
	@Test(priority=2)
	public void carttest() {
		Homeobj.addtocart();
	}
	
	@Test(priority=3)
	public void checktest() {
		Homeobj.check();
	}
	//@Test(priority=1)-method for title verification
	//@Test(priority=2)-method for drop down handling
	//@Test(priority=3)-method for add to cart
	
	@Test(priority=4)
	public void validation() {
		String exp="Swaglab";
		String act=Homeobj.tittle();
		if(exp.equals(act))
		{
			System.out.println("pass");
		}
		else
		{
			System.out.println("fail");
		}
	}

}
