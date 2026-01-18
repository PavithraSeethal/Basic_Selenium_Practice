package testNG;

import org.testng.annotations.Test;

public class WithoutPriorityKeyword {
@Test
public void createAccount()
{
	System.out.println("Create Account");
}
@Test
public void editAccount()
{
	System.out.println("Edit Account");
}
@Test
public void deleteAccount()
{
	System.out.println("Delete Account");
}
}//execution order not in sequence 
