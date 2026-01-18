package testNG;

import org.testng.annotations.Test;

public class DependsOnMethods {
 @Test
 public void contact()
 {
	 System.out.println("Contact created");
 }
 @Test(dependsOnMethods="contact")//chat method depend on contact
 public void chat()
 {
	 System.out.println("Chat");
 }
}
