package testNG;

import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

public class TestNGInheritance {

	@BeforeClass
	public void preConditions()
	{
		System.out.println("Open browser");
	}
	@AfterClass
	public void PostConditions()
	{
		System.out.println("close browser");
	}
}
