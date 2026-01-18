package testNG;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class TestNGAnnotationWithoutPriority {
	public class TestNGAnnotation {
		@BeforeMethod
			public void login()
			{
				System.out.println("Login to app");
			}
		@Test
		public void AddUser()
		{
			System.out.println("User Added");
		}
		@Test
		public void modifyUser()
		{
			System.out.println("User details modified");
		}
		@Test
		public void DeleteUser()
		{
			System.out.println("User deleted");
		}

		@AfterMethod
		public void logout()
		{
			System.out.println("logout from app");
		}
}
}
