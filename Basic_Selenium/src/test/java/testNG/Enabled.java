package testNG;

import org.testng.annotations.Test;

public class Enabled {
@Test(enabled=false)//skip the execution
public void createAccount()
{
	System.out.println("Create Account");
}
}
