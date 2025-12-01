package testproject;

import org.testng.Assert;
import org.testng.annotations.Test;

import baseproject.QaBrainsBase;

public class QaBrainsCartTest extends QaBrainsBase {
@Test
public void cartpage1()
{
	ca.cartclick1();
	ca.quantity();
	ca.continueshopping();
	ca.productadd();
}
@Test
public void cartpage2()
{
	ca.cartclick1();
	ca.removebut();
	Assert.assertTrue(ca.popups());
	System.out.println("new popup is displayed");
	ca.removeoption();
}

}
