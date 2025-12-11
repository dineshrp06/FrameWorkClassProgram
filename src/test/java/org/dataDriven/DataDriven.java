package org.dataDriven;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class DataDriven {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
		
		//to mention the file path
		
		File file = new File("C:\\Users\\Administrator\\eclipse-workspace\\FrameWorkClass\\src\\test\\resources\\dinesh.xlsx");

		//to read the value from file
		
		FileInputStream fileInputStream = new FileInputStream(file);
		
		// to create the work book
		
		Workbook workbook = new XSSFWorkbook(fileInputStream);
		
		// to get the sheet
		
		Sheet sheet = workbook.getSheet("Sheet1");
	
		//to get the  row
		
		Row row = sheet.getRow(2);
		
		//to get the specific cell
		
		
		  Cell cell = row.getCell(2); 
		  System.out.println(cell);
		 
		int physicalNumberOfRows = sheet.getPhysicalNumberOfRows();
		
		for (int i = 0; i <physicalNumberOfRows; i++) {
			
			Row row2 = sheet.getRow(i);
			
			int physicalNumberOfCells = row2.getPhysicalNumberOfCells();
			
			for (int j = 0; j <physicalNumberOfCells; j++) {
				
				Cell cell2 = row2.getCell(j);
				
				System.out.println(cell2.toString()+"");
				
			}
			
			System.out.println();
			
		}
				CellType cellType = cell.getCellType();
				System.out.println(cellType);
		
	}

}
