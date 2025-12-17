package TestNGModule;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class Testngm{

	
	
	@DataProvider
	public Object[][] getData() {
		Object data[][]= new Object [3][2]; // first is row size and 2nd is column size
		data[0][0]= "firstusername";
		data[0][1]= "paswordone";
		data[1][0]= "secondtusername";
		data[1][1]= "paswordtwo";
		data[2][0]= "thirdusername";
		data[2][1]= "paswordthird";
		
		return data;
	}
	
	@Test (dataProvider= "getData")
	public void getDataTwo(String usrname, String pasword) {
		System.out.println("Testngm.testNG two: "+usrname+ " "+pasword);
		
	}
	
	 
	public void getDatathree() {
		System.out.println(" hi teng parent");
	}

}
