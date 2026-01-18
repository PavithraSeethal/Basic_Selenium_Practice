package testNG;

import org.testng.annotations.Test;

public class DependsOnGroups {
@Test(dependsOnGroups="sample")
public void test1()
{
	System.out.println("test1");
}
@Test(groups="sample")
public void test2()
{
	System.out.println("test2");
}
@Test(groups="sample")
public void test3()
{
	System.out.println("test3");
}
@Test(groups="sample")
public void test4()
{
	System.out.println("test4");
}
@Test(groups="sample")
public void test5()
{
	System.out.println("test5");
}
}
