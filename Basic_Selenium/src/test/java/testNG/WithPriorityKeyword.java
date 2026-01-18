package testNG;

import org.testng.annotations.Test;

public class WithPriorityKeyword {
	@Test(priority=0)
	public void createAccount()
	{
		System.out.println("Create Account");
	}
	@Test(priority=1)
	public void editAccount()
	{
		System.out.println("Edit Account");
	}
	@Test(priority=2)
	public void deleteAccount()
	{
		System.out.println("Delete Account");
	}
}//execution order in sequence
