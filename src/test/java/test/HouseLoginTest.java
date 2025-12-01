package test;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.HouseofemBase;
import pagepkg.HouseLoginPage;

public class HouseLoginTest extends HouseofemBase {
	
		@Test
		public void login()		
		{
	HouseLoginPage l=new HouseLoginPage(driver);
	String actualtitle=l.title();
	String exp="Best Body Perfume Brand for Men and Women Online in India – House of EM5";
	Assert.assertEquals(actualtitle, exp);

	l.clickLogin();
	l.passValues("Demouserbot@gmail.com", "123123");	
	l.signUp();

	}
		

		
}
