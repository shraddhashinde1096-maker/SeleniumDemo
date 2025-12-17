package maven.practice.demo;

import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Testng {

	@Test (priority = 4)

	public void getDataThree() {
		System.out.println("testNGthree");
	}
	
	@AfterTest
	public void getDatafor() {
		System.out.println("After test");
	}
@BeforeTest
	
	public void datap() {
		System.out.println("Beforetest annotation");
	}
@BeforeSuite

public void getDataforb() {
	System.out.println("Before suite test");
}
@AfterSuite

public void getDataforab() {
	System.out.println("Afvter suite test");
}



}
