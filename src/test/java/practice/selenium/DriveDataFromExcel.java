package practice.selenium;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;


import org.apache.poi.ss.util.WorkbookUtil;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class DriveDataFromExcel {

	public static void main(String[] args) throws IOException {
		
		FileInputStream fs = new FileInputStream("C:\\Users\\visha\\Downloads\\book.xlsx");
		XSSFWorkbook wb = new XSSFWorkbook(fs);
		XSSFSheet sheet = wb.getSheetAt(0);
		
		for(Row row : sheet)
		{
			for(Cell cell : row)
			{
				switch(cell.getCellType()) {
				case STRING : 
					System.out.println(cell.getStringCellValue());
					break;
					
				case NUMERIC : 
					System.out.println(cell.getNumericCellValue());
					break;
				}
				
			}
		}
		
		
		wb.close();
		fs.close();

	}

}
