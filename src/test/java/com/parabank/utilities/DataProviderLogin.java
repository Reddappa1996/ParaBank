package com.parabank.utilities;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.List;

import org.testng.annotations.DataProvider;

public class DataProviderLogin {
	private static final String FILE_PATH = System.getProperty("user.dir") + "\\TestData\\TestData.xlsx";
	@DataProvider(name="ValidLoginData")
	public static Object[][] validLoginData() throws FileNotFoundException, IOException{
		return getSheetData("ValidLoginData");
		
	}
	@DataProvider(name="InvalidLoginData")
	public static Object[][] inValidLoginData() throws FileNotFoundException, IOException{
		return getSheetData("InvalidLoginData");
	}
	
	private static Object[][] getSheetData(String sheetName) throws FileNotFoundException, IOException {
		List<String[]> sheetData=LoginNegativeExcel.getSheetData(FILE_PATH, sheetName);
		Object[][] data=new Object[sheetData.size()][sheetData.get(0).length];
		
		for(int i=0 ;i<sheetData.size();i++) {
			data[i]=sheetData.get(i);
		}
		return data;
	}
	

}
