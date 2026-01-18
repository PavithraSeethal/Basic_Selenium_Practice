package testNG;

import org.testng.Assert;
import org.testng.annotations.Test;

public class AlwaysRun {
@Test
public void signUp()
{
	Assert.fail();
	System.out.println("sign up");
}
@Test(dependsOnMethods="signUp",alwaysRun=true)
public void login()
{
	System.out.println("login");
}
}
