package com.parabank.utilities;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.DateUtil;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class LoginNegativeExcel {
	
	public static List<String[]> getSheetData(String filePath, String sheetName) throws FileNotFoundException, IOException{
		List<String[]> Data= new ArrayList<>();
		try(FileInputStream fis=new FileInputStream(filePath);Workbook workbook=new XSSFWorkbook(fis)){
			Sheet sheet=workbook.getSheet(sheetName);
			if(sheet==null) {
				throw new IllegalArgumentException("Sheet"  + sheetName +  "doesn't exists");
			}
			for(Row row:sheet) {
				if(row.getRowNum()==0) {
					continue;
				}
				List<String> dataRow=new ArrayList<>();
				for(Cell cell:row) {
					
					dataRow.add(getcellvalue(cell));
				}
				
				Data.add(dataRow.toArray(new String[0]));
				
			}
		}
		catch(IOException e) {
			e.printStackTrace();
		}
		return Data;
		
	}
	
	private static String getcellvalue(Cell cell) {
		if (cell==null) {
			return "";
			
		}
		switch (cell.getCellType()) {
		case STRING:
			return cell.getStringCellValue();
		case NUMERIC:
			if(DateUtil.isCellDateFormatted(cell)) {
			return cell.getDateCellValue().toString();	
			}
			return String.valueOf((int)cell.getNumericCellValue());
		case BOOLEAN:
			return String.valueOf(cell.getBooleanCellValue());
		default:
            return "Unsupported Cell Type";
		}
		
	}

}
