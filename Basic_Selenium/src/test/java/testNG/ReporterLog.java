package testNG;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class ReporterLog {
@Test
public void test()
{
//	System.out.println("Test");//display output in console
//	Reporter.log("Test....");//display output in report
	
	Reporter.log("test",true);
}
}
