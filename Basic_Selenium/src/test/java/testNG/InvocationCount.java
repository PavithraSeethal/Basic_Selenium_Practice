package testNG;

import org.testng.annotations.Test;

public class InvocationCount {
@Test(invocationCount=5)//execute multiple times
public void createAccount()
{
	System.out.println("Create Account");
}
}
