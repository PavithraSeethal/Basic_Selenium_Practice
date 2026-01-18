package ddt;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Properties;

public class propertyFileWriteData {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
		 FileInputStream file= new FileInputStream("./src/test/resources/data.properties");
		 Properties p= new Properties();
		 p.setProperty("email", "password");
		 FileOutputStream file1= new FileOutputStream("./src/test/resources/data.properties");
		 p.store(file1, "logindetails");
	}

}
