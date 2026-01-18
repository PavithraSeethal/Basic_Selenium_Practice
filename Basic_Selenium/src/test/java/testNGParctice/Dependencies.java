package testNGParctice;

import org.testng.annotations.Test;

public class Dependencies {
	String trackingNum=null;
	@Test(priority=1)
	public void createShipment() {
       System.out.println("Create Shipment");
       trackingNum="123GH132";
	}
	@Test(priority=2)
	public void trackShipment() throws Exception {
		 if(trackingNum!=null)
		 {
			 System.out.println("Track Shipment");
		 }
		 else
		 {
			 throw new Exception("traching num not generated");
		 }
	       
		}
	@Test(priority=3)
	public void cancelShipment() throws Exception {
		if(trackingNum!=null)
		 {
			 System.out.println("Cancel Shipment");
		 }
		 else
		 {
			 throw new Exception("traching num not generated");
		 }
	       
		}
}
