package org.dataDriven;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class DataDrivenClass {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
		
		//Mention the file Path
		
		File file = new File("C:\\Users\\Administrator\\eclipse-workspace\\FrameWorkClass\\src\\test\\resources\\dinesh.xlsx");
        
		//To Read the Value From The File
		
		FileInputStream fileInputStream = new FileInputStream(file);
		
		//To Create The WorkBook
		
		Workbook wb = new XSSFWorkbook(fileInputStream);
		
		// To Get The Sheet
		
		Sheet sheet = wb.getSheet("DataDriven");
		
		// to get the specific row
		
		Row row = sheet.getRow(2);
		
		// to get the specific cell
		
		Cell cell = row.getCell(3);
		
		System.out.println(cell);
		
		int physicalNumberOfRows = sheet.getPhysicalNumberOfRows();
		System.out.println(physicalNumberOfRows);
		
		CellType cellType = cell.getCellType();
		System.out.println( cellType );
		
		Cell cell2 = row.createCell(3);
		cell2.setCellValue("chennai");
		
		FileOutputStream fileout = new FileOutputStream(file);
		
		wb.write(fileout);
		
		wb.close();
		
	}

}
